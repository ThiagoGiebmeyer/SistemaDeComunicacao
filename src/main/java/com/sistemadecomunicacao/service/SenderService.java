package com.sistemadecomunicacao.service;

import com.sistemadecomunicacao.crypto.AESUtil;
import com.sistemadecomunicacao.crypto.HashUtil;
import com.sistemadecomunicacao.crypto.RSAUtil;
import com.sistemadecomunicacao.crypto.SignatureUtil;
import com.sistemadecomunicacao.model.MessagePackage;
import com.sistemadecomunicacao.model.User;

import javax.crypto.SecretKey;
import java.util.Base64;

public class SenderService {

    public MessagePackage createPackage(String message, User sender, User recipient) {
        System.out.println("[Alice] Iniciando preparo da mensagem segura...");

        String hashHex = HashUtil.sha256Hex(message);
        System.out.println("[Alice] SHA-256: " + hashHex);

        String signatureBase64 = SignatureUtil.signHash(hashHex, sender.getKeyPair().getPrivate());
        System.out.println("[Alice] Assinatura digital criada.");

        SecretKey aesKey = AESUtil.generateKey();
        System.out.println("[Alice] Chave AES gerada.");

        AESUtil.EncryptedData encryptedMessage = AESUtil.encrypt(message, aesKey);
        System.out.println("[Alice] Mensagem criptografada com AES.");

        byte[] encryptedAesKey = RSAUtil.encrypt(aesKey.getEncoded(), recipient.getKeyPair().getPublic());
        System.out.println("[Alice] Chave AES criptografada com a chave publica de Bob.");

        String certificateJson = sender.getCertificate().toJson();
        System.out.println("[Alice] Certificado anexado ao pacote.");

        return new MessagePackage(
                Base64.getEncoder().encodeToString(encryptedMessage.cipherText()),
                Base64.getEncoder().encodeToString(encryptedAesKey),
                Base64.getEncoder().encodeToString(encryptedMessage.iv()),
                signatureBase64,
                certificateJson,
                hashHex
        );
    }
}