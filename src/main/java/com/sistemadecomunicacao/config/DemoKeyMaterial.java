package com.sistemadecomunicacao.config;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;

public final class DemoKeyMaterial {

    private static final KeyPair ALICE = generate("Alice-secure-communication-demo");
    private static final KeyPair BOB = generate("Bob-secure-communication-demo");

    private DemoKeyMaterial() {
    }

    public static KeyPair aliceKeyPair() {
        return ALICE;
    }

    public static KeyPair bobKeyPair() {
        return BOB;
    }

    private static KeyPair generate(String seed) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
            secureRandom.setSeed(seed.getBytes(StandardCharsets.UTF_8));
            keyPairGenerator.initialize(2048, secureRandom);
            return keyPairGenerator.generateKeyPair();
        } catch (Exception exception) {
            throw new IllegalStateException("Falha ao gerar chaves RSA de demonstração", exception);
        }
    }
}