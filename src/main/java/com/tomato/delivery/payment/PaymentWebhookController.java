package com.tomato.delivery.payment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Map;

@RestController @RequestMapping("/api/payments")
public class PaymentWebhookController {
 @Value("${app.payment.webhook-secret}") private String secret;
 @PostMapping("/webhook")
 public ResponseEntity<?> webhook(@RequestHeader(value="X-Signature",required=false) String signature,
                                  @RequestBody String rawBody) {
  if(signature==null) return ResponseEntity.status(401).body(Map.of("error","MISSING_SIGNATURE"));
  try {
   String[] parts=signature.split(",");
   String ts=parts[0].substring(2), supplied=parts[1].substring(3);
   long timestamp=Long.parseLong(ts);
   if(Math.abs(Instant.now().getEpochSecond()-timestamp)>300) return ResponseEntity.status(401).body(Map.of("error","STALE_SIGNATURE"));
   Mac mac=Mac.getInstance("HmacSHA256");
   mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256"));
   String expected=HexFormat.of().formatHex(mac.doFinal((ts+"."+rawBody).getBytes(StandardCharsets.UTF_8)));
   if(!MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8),supplied.getBytes(StandardCharsets.UTF_8)))
    return ResponseEntity.status(401).body(Map.of("error","INVALID_SIGNATURE"));
   return ResponseEntity.ok(Map.of("received",true,"note","Payment event signature verified; connect idempotent payment persistence before production use"));
  } catch(Exception e){return ResponseEntity.status(401).body(Map.of("error","INVALID_SIGNATURE"));}
 }
}
