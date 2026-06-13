package com.sistemadecomunicacao.service;

import com.sistemadecomunicacao.crypto.AESUtil;
import com.sistemadecomunicacao.crypto.HashUtil;
import com.sistemadecomunicacao.crypto.RSAUtil;
import com.sistemadecomunicacao.crypto.SignatureUtil;
import com.sistemadecomunicacao.model.Certificate;
import com.sistemadecomunicacao.model.MessagePackage;
import com.sistemadecomunicacao.model.ReceptionResult;
import com.sistemadecomunicacao.model.User;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class ReceiverService {

    private final CertificateService certificateService;

    public ReceiverService(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    public ReceptionResult receive(MessagePackage messagePackage, User recipient) {
        System.out.println("[Bob] Pacote recebido. Validando certificado...");

        Certificate receivedCertificate;
        try {
            receivedCertificate = Certificate.fromJson(messagePackage.getCertificateJson());
        } catch (Exception exception) {
            return new ReceptionResult(null, false, false, false, "Falha ao ler o certificado: " + exception.getMessage());
        }

        CertificateService.ValidationResult validationResult = certificateService.validate(receivedCertificate);
        System.out.println("[Bob] Certificado: " + validationResult.details());

        if (!validationResult.valid()) {
            return new ReceptionResult(null, false, false, false, validationResult.details());
        }

        try {
            byte[] encryptedAesKey = Base64.getDecoder().decode(messagePackage.getEncryptedAesKeyBase64());
            byte[] aesKeyBytes = RSAUtil.decrypt(encryptedAesKey, recipient.getKeyPair().getPrivate());
            SecretKey aesKey = new SecretKeySpec(aesKeyBytes, "AES");
            System.out.println("[Bob] Chave AES recuperada com sucesso.");

            AESUtil.EncryptedData encryptedData = new AESUtil.EncryptedData(
                    Base64.getDecoder().decode(messagePackage.getIvBase64()),
                    Base64.getDecoder().decode(messagePackage.getEncryptedMessageBase64())
            );

            String plaintext = AESUtil.decrypt(encryptedData, aesKey);
            System.out.println("[Bob] Mensagem descriptografada.");

            String receivedHashHex = HashUtil.sha256Hex(plaintext);
            boolean integrityValid = receivedHashHex.equalsIgnoreCase(messagePackage.getSenderHashHex());
            System.out.println("[Bob] Hash recebido : " + messagePackage.getSenderHashHex());
            System.out.println("[Bob] Hash calculado : " + receivedHashHex);
            System.out.println("[Bob] Integridade    : " + (integrityValid ? "VALIDA" : "INVALIDA"));

            boolean signatureValid = SignatureUtil.verifyHash(
                    receivedHashHex,
                    messagePackage.getSignatureBase64(),
                    receivedCertificate.toPublicKey()
            );
            System.out.println("[Bob] Assinatura     : " + (signatureValid ? "VALIDA" : "INVALIDA"));

            return new ReceptionResult(plaintext, integrityValid, signatureValid, true, "Processamento concluido com sucesso.");
        } catch (Exception exception) {
            return new ReceptionResult(null, false, false, true, "Falha ao processar a mensagem: " + exception.getMessage());
        }
    }
}