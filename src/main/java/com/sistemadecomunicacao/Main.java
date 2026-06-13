package com.sistemadecomunicacao;

import com.sistemadecomunicacao.config.DemoKeyMaterial;
import com.sistemadecomunicacao.model.Certificate;
import com.sistemadecomunicacao.model.MessagePackage;
import com.sistemadecomunicacao.model.ReceptionResult;
import com.sistemadecomunicacao.model.User;
import com.sistemadecomunicacao.service.CertificateService;
import com.sistemadecomunicacao.service.ReceiverService;
import com.sistemadecomunicacao.service.SenderService;

import java.security.KeyPair;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        KeyPair aliceKeys = DemoKeyMaterial.aliceKeyPair();
        KeyPair bobKeys = DemoKeyMaterial.bobKeyPair();

        Certificate trustedAliceCertificate = CertificateService.loadTrustedCertificate();
        User alice = new User("Alice", "alice@example.com", aliceKeys, trustedAliceCertificate);
        User bob = new User("Bob", "bob@example.com", bobKeys, null);

        SenderService senderService = new SenderService();
        ReceiverService receiverService = new ReceiverService(new CertificateService());

        String scenario = args.length == 0 ? "demo" : args[0].toLowerCase(Locale.ROOT);
        String message = "Oi Bob, esta mensagem foi protegida com hash, AES, RSA e assinatura digital.";

        switch (scenario) {
            case "demo" -> runDemo(senderService, receiverService, alice, bob, message);
            case "success" -> runScenario("Cenario de sucesso", senderService, receiverService, alice, bob, message, TamperMode.NONE);
            case "message" -> runScenario("Mensagem alterada", senderService, receiverService, alice, bob, message, TamperMode.MESSAGE);
            case "signature" -> runScenario("Assinatura alterada", senderService, receiverService, alice, bob, message, TamperMode.SIGNATURE);
            case "certificate" -> runScenario("Certificado alterado", senderService, receiverService, alice, bob, message, TamperMode.CERTIFICATE);
            default -> {
                System.out.println("Uso: mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main -Dexec.args=demo|success|message|signature|certificate");
                System.out.println("Executando demonstração completa por padrão.\n");
                runDemo(senderService, receiverService, alice, bob, message);
            }
        }
    }

    private static void runDemo(SenderService senderService, ReceiverService receiverService, User alice, User bob, String message) {
        runScenario("Cenario de sucesso", senderService, receiverService, alice, bob, message, TamperMode.NONE);
        runScenario("Mensagem alterada", senderService, receiverService, alice, bob, message, TamperMode.MESSAGE);
        runScenario("Assinatura alterada", senderService, receiverService, alice, bob, message, TamperMode.SIGNATURE);
        runScenario("Certificado alterado", senderService, receiverService, alice, bob, message, TamperMode.CERTIFICATE);
    }

    private static void runScenario(String title,
                                    SenderService senderService,
                                    ReceiverService receiverService,
                                    User alice,
                                    User bob,
                                    String message,
                                    TamperMode tamperMode) {
        System.out.println("\n============================================================");
        System.out.println(title);
        System.out.println("============================================================");

        MessagePackage messagePackage = senderService.createPackage(message, alice, bob);
        MessagePackage tamperedPackage = tamper(messagePackage, tamperMode);
        ReceptionResult result = receiverService.receive(tamperedPackage, bob);

        System.out.println("\nResumo final");
        System.out.println("Mensagem original: " + result.getPlaintextMessage());
        System.out.println("Integridade: " + status(result.isIntegrityValid()));
        System.out.println("Assinatura: " + status(result.isSignatureValid()));
        System.out.println("Certificado: " + status(result.isCertificateValid()));
        if (!result.getDetails().isBlank()) {
            System.out.println("Detalhes: " + result.getDetails());
        }
    }

    private static MessagePackage tamper(MessagePackage original, TamperMode tamperMode) {
        return switch (tamperMode) {
            case NONE -> original;
            case MESSAGE -> new MessagePackage(
                    flipBase64(original.getEncryptedMessageBase64()),
                    original.getEncryptedAesKeyBase64(),
                    original.getIvBase64(),
                    original.getSignatureBase64(),
                    original.getCertificateJson(),
                    original.getSenderHashHex()
            );
            case SIGNATURE -> new MessagePackage(
                    original.getEncryptedMessageBase64(),
                    original.getEncryptedAesKeyBase64(),
                    original.getIvBase64(),
                    flipBase64(original.getSignatureBase64()),
                    original.getCertificateJson(),
                    original.getSenderHashHex()
            );
            case CERTIFICATE -> new MessagePackage(
                    original.getEncryptedMessageBase64(),
                    original.getEncryptedAesKeyBase64(),
                    original.getIvBase64(),
                    original.getSignatureBase64(),
                    original.getCertificateJson().replace("UTFPR Certification Authority", "Fake Certification Authority"),
                    original.getSenderHashHex()
            );
        };
    }

    private static String flipBase64(String value) {
        if (value == null || value.isBlank()) {
            return value;
        }
        char[] chars = value.toCharArray();
        int index = Math.max(0, chars.length / 2);
        chars[index] = chars[index] == 'A' ? 'B' : 'A';
        return new String(chars);
    }

    private static String status(boolean valid) {
        return valid ? "VALIDO" : "INVALIDO";
    }

    private enum TamperMode {
        NONE,
        MESSAGE,
        SIGNATURE,
        CERTIFICATE
    }
}