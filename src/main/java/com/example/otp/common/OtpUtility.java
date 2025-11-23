package com.example.otp.common;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import java.security.SecureRandom;
import java.time.Duration;

import static com.example.otp.common.ErrorCodes.CACHE_ERROR;

@Component
public class OtpUtility {
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * @param reddisTemplate
     */
    public OtpUtility(@Qualifier("redisTemplate") RedisTemplate reddisTemplate){
        this.redisTemplate = reddisTemplate;
    }

    /**
     * @param key
     * @param val
     * @param ttl
     */
    public void setOtpInCache(String key, String val, long ttl){
        try{
            redisTemplate.opsForValue().set(key, val, Duration.ofSeconds(ttl));
        }catch (Exception ex){
            throw new TechnicalException(CACHE_ERROR);
        }
    }

    /**
     * @param key
     * @return
     */
    public String getOtpFromCache(String key){
        try{
            return (String) redisTemplate.opsForValue().get(key);
        }catch (Exception ex){
            throw new TechnicalException(CACHE_ERROR);
        }
    }

    /**
     * @return
     */
    public String generateRandomOtp() {
        SecureRandom sr = new SecureRandom();
        int otp = 1000+sr.nextInt(9000);
        return String.valueOf(otp);
    }
}
