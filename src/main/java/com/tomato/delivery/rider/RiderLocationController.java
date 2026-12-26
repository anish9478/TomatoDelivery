package com.tomato.delivery.rider;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.UUID;

@RestController @RequestMapping("/api/riders")
public class RiderLocationController {
 private final StringRedisTemplate redis;
 public RiderLocationController(StringRedisTemplate redis){this.redis=redis;}
 public record LocationRequest(@DecimalMin("-90") @DecimalMax("90") double lat,
                               @DecimalMin("-180") @DecimalMax("180") double lng){}
 @PostMapping("/{id}/location")
 public Object location(@PathVariable UUID id,@Valid @RequestBody LocationRequest r){
  redis.opsForGeo().add("riders:geo",new Point(r.lng(),r.lat()),id.toString());
  redis.opsForValue().set("rider:last_seen:"+id,Instant.now().toString());
  return java.util.Map.of("success",true);
 }
}
