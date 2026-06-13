package com.sistemadecomunicacao.service;

import com.sistemadecomunicacao.model.Certificate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CertificateService {

    public static final String TRUSTED_ALICE_CERTIFICATE = "certificates/alice_certificate.json";

    public static Certificate loadTrustedCertificate() {
        return Certificate.fromResource(TRUSTED_ALICE_CERTIFICATE);
    }

    public ValidationResult validate(Certificate receivedCertificate) {
        Certificate trustedCertificate = loadTrustedCertificate();
        List<String> issues = new ArrayList<>();

        if (!trustedCertificate.getOwner().equals(receivedCertificate.getOwner())) {
            issues.add("owner diferente do certificado confiavel");
        }
        if (!trustedCertificate.getEmail().equals(receivedCertificate.getEmail())) {
            issues.add("email diferente do certificado confiavel");
        }
        if (!trustedCertificate.getIssuer().equals(receivedCertificate.getIssuer())) {
            issues.add("emissor diferente do certificado confiavel");
        }
        if (!trustedCertificate.getPublicKeyBase64().equals(receivedCertificate.getPublicKeyBase64())) {
            issues.add("chave publica nao corresponde ao certificado confiavel");
        }
        if (receivedCertificate.getValidUntil().isBefore(LocalDate.now())) {
            issues.add("certificado expirado");
        }

        boolean valid = issues.isEmpty();
        String details = valid ? "Certificado validado com sucesso." : String.join("; ", issues);
        return new ValidationResult(valid, details, receivedCertificate);
    }

    public record ValidationResult(boolean valid, String details, Certificate certificate) {
    }
}