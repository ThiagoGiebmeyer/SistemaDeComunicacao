package com.sistemadecomunicacao.crypto;

import java.security.SecureRandom;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public final class AESUtil {

    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int IV_LENGTH = 16;

    private AESUtil() {
    }

    public static SecretKey generateKey() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128);
            return keyGenerator.generateKey();
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao gerar chave AES", exception);
        }
    }

    public static EncryptedData encrypt(String plaintext, SecretKey key) {
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            byte[] iv = new byte[IV_LENGTH];
            new SecureRandom().nextBytes(iv);
            cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
            byte[] cipherText = cipher.doFinal(plaintext.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return new EncryptedData(iv, cipherText);
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao criptografar com AES", exception);
        }
    }

    public static String decrypt(EncryptedData encryptedData, SecretKey key) {
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(encryptedData.iv()));
            byte[] plaintext = cipher.doFinal(encryptedData.cipherText());
            return new String(plaintext, java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao descriptografar com AES", exception);
        }
    }

    public record EncryptedData(byte[] iv, byte[] cipherText) {
    }
}