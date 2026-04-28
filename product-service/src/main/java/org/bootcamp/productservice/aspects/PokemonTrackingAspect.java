package org.bootcamp.productservice.aspects;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.bootcamp.productservice.dto.message.ProductViewMessage;
import org.bootcamp.productservice.dto.response.ResPokemonCardDto;
import org.bootcamp.productservice.producers.KafkaProducer;
import org.bootcamp.productservice.utils.DateHelper;
import org.bootcamp.productservice.utils.RedisKeyHelper;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Objects;

@Slf4j
@Aspect
@RequiredArgsConstructor
@Component
@Order(1)
public class PokemonTrackingAspect {
//    private final RedisKeyHelper redisKeyHelper;
//    private final StringRedisTemplate stringRedisTemplate;
//    private final RedisTemplate<String ,Object> redisTemplate;
    private final KafkaProducer<ProductViewMessage> kafkaProducer;

    @AfterReturning(
            pointcut = "execution(* org.bootcamp.productservice.services.impl.ProductServiceImpl.getPokemonById(..))",
            returning = "result"
    )
    public void trackTrending(JoinPoint joinPoint, Object result) {
        if (result instanceof ResPokemonCardDto) {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            Integer userId = null;

            if (Objects.isNull(attributes)) {
                HttpServletRequest request = attributes.getRequest();
                String userIdHeader = request.getHeader("X-User-Id");

                if (Objects.nonNull(userIdHeader)) {
                    userId = Integer.parseInt(userIdHeader);
                }
            }

            ProductViewMessage message = new ProductViewMessage(
                    userId,
                    ((ResPokemonCardDto) result).getId(),
                    DateHelper.now()
            );

            kafkaProducer.sendMessage("PRODUCT_VIEW", message);

//            String trendingKey = redisKeyHelper.generateKey("pokemon:trending", "global");
//            stringRedisTemplate.opsForZSet().incrementScore(trendingKey, ((ResPokemonCardDto) result).getId(), 1);
        }
    }

}
