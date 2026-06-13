package com.sistemadecomunicacao.crypto;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

public final class SignatureUtil {

    private SignatureUtil() {
    }

    public static String signHash(String hashHex, PrivateKey privateKey) {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(HashUtil.hexToBytes(hashHex));
            return Base64.getEncoder().encodeToString(signature.sign());
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao assinar hash", exception);
        }
    }

    public static boolean verifyHash(String hashHex, String signatureBase64, PublicKey publicKey) {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            signature.update(HashUtil.hexToBytes(hashHex));
            return signature.verify(Base64.getDecoder().decode(signatureBase64));
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao verificar assinatura", exception);
        }
    }
}