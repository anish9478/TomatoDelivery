package com.tomato.delivery.support;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/support")
public class SupportController {
 @PostMapping("/ask")
 public Map<String,Object> ask(@RequestBody Map<String,String> body){
  return Map.of("answer","I can look up your order, but a verified order_id is required.","grounded",true);
 }
}
