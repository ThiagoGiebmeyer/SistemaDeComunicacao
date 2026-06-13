package com.sistemadecomunicacao.model;

public class MessagePackage {

    private final String encryptedMessageBase64;
    private final String encryptedAesKeyBase64;
    private final String ivBase64;
    private final String signatureBase64;
    private final String certificateJson;
    private final String senderHashHex;

    public MessagePackage(String encryptedMessageBase64,
                          String encryptedAesKeyBase64,
                          String ivBase64,
                          String signatureBase64,
                          String certificateJson,
                          String senderHashHex) {
        this.encryptedMessageBase64 = encryptedMessageBase64;
        this.encryptedAesKeyBase64 = encryptedAesKeyBase64;
        this.ivBase64 = ivBase64;
        this.signatureBase64 = signatureBase64;
        this.certificateJson = certificateJson;
        this.senderHashHex = senderHashHex;
    }

    public String getEncryptedMessageBase64() {
        return encryptedMessageBase64;
    }

    public String getEncryptedAesKeyBase64() {
        return encryptedAesKeyBase64;
    }

    public String getIvBase64() {
        return ivBase64;
    }

    public String getSignatureBase64() {
        return signatureBase64;
    }

    public String getCertificateJson() {
        return certificateJson;
    }

    public String getSenderHashHex() {
        return senderHashHex;
    }
}