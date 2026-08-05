package com.example.identityservice.config;

import com.example.identityservice.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Đọc giá trị từ file application.properties
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    // Chuyển chuỗi Secret thành SecretKey dạng HMAC-SHA
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Hàm tạo Token từ thông tin User
    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername())                   // Claim 'sub'
                .claim("role", user.getRole())                    // Custom claim 'role'
                .setIssuedAt(new Date(System.currentTimeMillis())) // Thời gian tạo
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // Thời gian hết hạn
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)              // Chữ ký (Signature)
                .compact();
    }
}