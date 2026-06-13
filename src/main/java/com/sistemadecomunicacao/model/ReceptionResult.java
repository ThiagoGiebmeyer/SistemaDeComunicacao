package com.sistemadecomunicacao.model;

public class ReceptionResult {

    private final String plaintextMessage;
    private final boolean integrityValid;
    private final boolean signatureValid;
    private final boolean certificateValid;
    private final String details;

    public ReceptionResult(String plaintextMessage,
                           boolean integrityValid,
                           boolean signatureValid,
                           boolean certificateValid,
                           String details) {
        this.plaintextMessage = plaintextMessage;
        this.integrityValid = integrityValid;
        this.signatureValid = signatureValid;
        this.certificateValid = certificateValid;
        this.details = details;
    }

    public String getPlaintextMessage() {
        return plaintextMessage;
    }

    public boolean isIntegrityValid() {
        return integrityValid;
    }

    public boolean isSignatureValid() {
        return signatureValid;
    }

    public boolean isCertificateValid() {
        return certificateValid;
    }

    public String getDetails() {
        return details;
    }
}