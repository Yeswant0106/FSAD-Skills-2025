package com.fsad.skill15.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Encoders;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {
    private JwtUtil freshSigner() {
        return new JwtUtil(Encoders.BASE64.encode(Jwts.SIG.HS256.key().build().getEncoded()));
    }

    @Test
    void onlyTrustedTokensAreAccepted() {
        var signer = freshSigner();
        var token = signer.generateToken("student");
        assertEquals("student", signer.extractUsername(token));
        var other = freshSigner();
        assertThrows(io.jsonwebtoken.JwtException.class, () -> other.extractUsername(token));
    }

    @Test
    void rejectsInsufficientKeyMaterial() {
        assertThrows(io.jsonwebtoken.security.WeakKeyException.class,
                () -> new JwtUtil(Encoders.BASE64.encode(new byte[8])));
    }
}
