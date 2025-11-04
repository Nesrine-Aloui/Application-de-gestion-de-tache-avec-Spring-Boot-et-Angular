package com.example.task_SpringBoot.utils;

import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.repositories.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class JwtUtil {
    private final UserDetailsService userDetailsService;
    private final UserRepository userRepository;
    public JwtUtil(UserDetailsService userDetailsService, UserRepository userRepository) {
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
    }

    //creer un JWT pour un utilisateur donné
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }
    private String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder().setClaims(extraClaims)// données supplémentaires à stocker dans le token
                .setSubject(userDetails.getUsername())//l’identifiant de l’utilisateur (email)
                .setIssuedAt(new Date(System.currentTimeMillis()))// date de création
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))// expiration = 24h
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)//signature avec clé secrète
                .compact();// construire le token
    }
    private Key getSigningKey() {
        // Minimum 32 caractères pour 256 bits
        String secret = "my-super-secure-secret-key-1234567890!";
        byte[] keyBytes = secret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public boolean isTokenValid(String token,UserDetails userDetails) {
        final String username = extractUserName(token);
        return username.equals(userDetails.getUsername())&& !isTokenExpired(token);
    }
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    private Date extractExpiration(String token) {
        return extractClaim(token,Claims::getExpiration);
    }
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims=extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();

    }
    public User getLogeedInUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();// Récupère l'utilisateur connecté
        if(authentication!=null && authentication.isAuthenticated()){
            User user= (User) authentication.getPrincipal();// Récupère les détails de l'utilisateur
            Optional<User> optionalUser = userRepository.findById(user.getId());// Vérifie dans la base Pour être sûr de récupérer la version complète et à jour
            return optionalUser.orElse(null);// Retourne l'utilisateur ou null s'il n'existe pas
        }
        return null;
    }
}
