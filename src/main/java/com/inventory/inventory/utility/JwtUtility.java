package com.inventory.inventory.utility;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;
import com.inventory.inventory.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtUtility{

    public String generateAccessToken(User user){

        Map<String,Object> claims  
                         =  new HashMap<>();
        return Jwts
            .builder()
            .claims()
            .add(claims)
            .subject(user.getUserName())
            .issuer("http://www.abcd.com/")
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis() + 10*60*1000))
            .and()
            .signWith(generateKey())
            .compact();
    }
    
    private SecretKey generateKey(){
        byte[] decode 
                = Decoders.BASE64.decode("861e6090afc2eb30cc3290ced8e4f8aaeebc8b9939b77f364b3089f65b9bcb37");
        return Keys.hmacShaKeyFor(decode)       ;
    }

}