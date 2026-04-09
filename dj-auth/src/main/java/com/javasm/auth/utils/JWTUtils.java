package com.javasm.auth.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JWTUtils {

    //    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(Decoders.BASE64.decode("vHy98N32i1ecJ9iIwi98odXP332prDOkDfYcygskmYg="));

    // 生成JWT
    public static String generateToken(String userId) {
        Date current = new Date();
        Date expDate = new Date(current.getTime() + 60 * 1000 * 60 * 24);//token过期时间，24小时
        return Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(current)
                .setExpiration(expDate)
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // 解析JWT并验证其有效性
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}

