package com.example.datamesh.deid.engine;

import org.springframework.stereotype.Component;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class PseudonymizationEngine {

    public String pseudonymize(String patientId) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(patientId.getBytes());
            String hex = HexFormat.of().formatHex(hash).substring(0, 12);
            return "pseudo-" + hex;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }
}
