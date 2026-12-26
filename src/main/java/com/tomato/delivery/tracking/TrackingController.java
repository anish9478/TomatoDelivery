package com.tomato.delivery.tracking;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import java.util.UUID;
import java.io.IOException;

@RestController @RequestMapping("/api/orders")
public class TrackingController {
 @GetMapping(value="/{id}/track", produces=MediaType.TEXT_EVENT_STREAM_VALUE)
 public SseEmitter track(@PathVariable UUID id) {
  SseEmitter emitter=new SseEmitter(0L);
  try { emitter.send(SseEmitter.event().name("connected").data(java.util.Map.of("order_id",id,"message","Tracking stream connected")));
        emitter.complete(); }
  catch(IOException e){emitter.completeWithError(e);}
  return emitter;
 }
}
