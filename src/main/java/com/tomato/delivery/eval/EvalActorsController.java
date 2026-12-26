package com.tomato.delivery.eval;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.security.SecureRandom;

@RestController @RequestMapping("/api/eval")
public class EvalActorsController {
 @Value("${app.eval.enabled:false}") private boolean enabled;
 public record CreateActors(int riders,int restaurants,int customers,Near near,int rider_capacity){}
 public record Near(double lat,double lng){}
 @PostMapping("/actors")
 public Object create(@RequestBody CreateActors request){
  if(!enabled) throw new IllegalStateException("Evaluation actors are disabled");
  if(request.riders()<0||request.restaurants()<0||request.customers()<0) throw new IllegalArgumentException("Counts cannot be negative");
  return Map.of("riders",actors(request.riders(),request.rider_capacity()),"restaurants",actors(request.restaurants(),1),"customers",actors(request.customers(),1));
 }
 private List<Map<String,Object>> actors(int n,int capacity){
  var list=new ArrayList<Map<String,Object>>(); var random=new SecureRandom();
  for(int i=0;i<n;i++){byte[] b=new byte[24];random.nextBytes(b);list.add(Map.of("id",UUID.randomUUID().toString(),"token",Base64.getUrlEncoder().withoutPadding().encodeToString(b),"capacity",capacity));}
  return list;
 }
}
