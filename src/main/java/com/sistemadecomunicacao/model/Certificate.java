package com.sistemadecomunicacao.model;

import com.sistemadecomunicacao.crypto.RSAUtil;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Certificate {

    private final String owner;
    private final String email;
    private final String publicKeyBase64;
    private final String issuer;
    private final LocalDate validUntil;

    public Certificate(String owner, String email, String publicKeyBase64, String issuer, LocalDate validUntil) {
        this.owner = owner;
        this.email = email;
        this.publicKeyBase64 = publicKeyBase64;
        this.issuer = issuer;
        this.validUntil = validUntil;
    }

    public String getOwner() {
        return owner;
    }

    public String getEmail() {
        return email;
    }

    public String getPublicKeyBase64() {
        return publicKeyBase64;
    }

    public String getIssuer() {
        return issuer;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public PublicKey toPublicKey() {
        return RSAUtil.publicKeyFromBase64(publicKeyBase64);
    }

    public String toJson() {
        return "{\n" +
                "  \"owner\": \"" + escape(owner) + "\",\n" +
                "  \"email\": \"" + escape(email) + "\",\n" +
                "  \"publicKey\": \"" + escape(publicKeyBase64) + "\",\n" +
                "  \"issuer\": \"" + escape(issuer) + "\",\n" +
                "  \"validUntil\": \"" + validUntil + "\"\n" +
                "}";
    }

    public static Certificate fromJson(String json) {
        String owner = extract(json, "owner");
        String email = extract(json, "email");
        String publicKey = extract(json, "publicKey");
        String issuer = extract(json, "issuer");
        String validUntil = extract(json, "validUntil");
        return new Certificate(owner, email, publicKey, issuer, LocalDate.parse(validUntil));
    }

    public static Certificate fromResource(String resourcePath) {
        try {
            InputStream inputStream = Certificate.class.getClassLoader().getResourceAsStream(resourcePath);
            if (inputStream == null) {
                throw new IllegalStateException("Certificado nao encontrado no recurso: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                StringBuilder builder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    builder.append(line).append('\n');
                }
                return fromJson(builder.toString());
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao carregar certificado do recurso", exception);
        }
    }

    private static String extract(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);
        if (!matcher.find()) {
            throw new IllegalStateException("Campo ausente no certificado: " + key);
        }
        return matcher.group(1);
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}