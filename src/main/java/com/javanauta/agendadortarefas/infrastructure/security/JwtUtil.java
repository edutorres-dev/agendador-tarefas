package com.javanauta.agendadortarefas.infrastructure.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

/*
Classe responsável por criar, ler e validar tokens JWT.
 JWT é utilizado para identificar o usuário nas requisições
 depois que ele realiza o login.
 */
@Service
public class JwtUtil {

    // Chave secreta utilizada para assinar e validar os tokens JWT.
    @Value("${jwt.secret}")
    private String secretKey;

    private SecretKey getSecretKey(){
        byte[] key = Base64.getDecoder().decode(secretKey);
        return Keys.hmacShaKeyFor(key);

    }
    //Claims são as informações/dados armazenados dentro de
    // um JWT sobre o usuário ou sobre o próprio token.

    // Extrai as claims do token JWT (informações adicionais do token)
    // Também verifica a assinatura do token usando a chave secreta.
    public Claims extractClaims(String token) {
        return Jwts.parser()

                // Define a chave secreta utilizada para verificar a assinatura do token.
                .verifyWith(getSecretKey())

                // Constrói o parser responsável por analisar o JWT.
                .build()

                // Analisa o token e verifica sua estrutura, assinatura e validade temporal.
                .parseSignedClaims(token)

                // Retorna o corpo do token, onde estão armazenadas as claims.
                .getPayload();
    }

    // Extrai o nome de usuário do token JWT
    // Extrai o username armazenado no campo "subject" (sub) do JWT.
    public String extrairEmailToken(String token) {
        // Obtém o assunto (nome de usuário) das claims do token
        return extractClaims(token).getSubject();
    }

    // Verifica se o token JWT está expirado
    public boolean isTokenExpired(String token) {
        // Compara a data de expiração do token com a data atual
        return extractClaims(token).getExpiration().before(new Date());
    }

    // Valida o token JWT verificando o nome de usuário e se o token não está expirado
    public boolean validateToken(String token, String username) {
        // Extrai o nome de usuário do token
        final String extractedUsername = extrairEmailToken(token);
        // Verifica se o nome de usuário do token corresponde ao fornecido e se o token não está expirado
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }
}
