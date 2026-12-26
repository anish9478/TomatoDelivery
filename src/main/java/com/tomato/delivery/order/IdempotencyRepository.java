package com.tomato.delivery.order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface IdempotencyRepository extends JpaRepository<IdempotencyEntity,Long>{
 Optional<IdempotencyEntity> findByKey(String key);
}
