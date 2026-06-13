# 📊 Apresentação - Sistema de Comunicação Segura entre Usuários

**Disciplina:** SA28S - Segurança e Auditoria em Sistemas  
**Professor:** Erinaldo Pereira  
**Trabalho Prático 1**

---

## 👥 Divisão de Apresentadores (5 integrantes)

| Apresentador | Tema | Duração | Slides |
|---|---|---|---|
| **Apresentador 1** | Introdução + Objetivo + Arquitetura | 4 min | 1-5 |
| **Apresentador 2** | Fundamentos Criptográficos (Hash, AES) | 4 min | 6-11 |
| **Apresentador 3** | Criptografia Assimétrica (RSA) + Assinatura Digital | 4 min | 12-17 |
| **Apresentador 4** | Certificados Digitais + Fluxo Completo | 4 min | 18-23 |
| **Apresentador 5** | Demonstração Prática + Conclusões | 4 min | 24-28 |

**Tempo Total:** ~20 minutos + Demonstração Prática

---

## 🎬 SCRIPT COMPLETO DA APRESENTAÇÃO

### ⏱️ **APRESENTADOR 1: Introdução, Objetivo e Arquitetura (4 minutos)**

**[SLIDE 1 - Capa]**
```
Bom dia/tarde! Sou [NOME], e estou aqui junto com [NOMES DOS COLEGAS] 
para apresentar nosso Sistema de Comunicação Segura entre Usuários.

Este é o Trabalho Prático 1 da disciplina SA28S - Segurança e Auditoria 
em Sistemas, sob a orientação do Professor Erinaldo Pereira.
```

**[SLIDE 2 - Problema]**
```
Imaginem: Alice quer enviar uma mensagem importante para Bob pela internet.

Os desafios são:
🔴 CONFIDENCIALIDADE: Alguém pode estar interceptando a mensagem?
🔴 INTEGRIDADE: A mensagem chegou sem ser alterada?
🔴 AUTENTICIDADE: Bob tem certeza de quem enviou a mensagem?
🔴 NÃO-REPÚDIO: Alice pode negar que enviou a mensagem?

Essas são as 4 pilares da segurança da informação.
```

**[SLIDE 3 - Objetivo]**
```
Nosso objetivo é:

✅ Simular uma troca SEGURA de mensagens entre Alice e Bob
✅ Implementar os 5 pilares de segurança criptográfica:
   • Hash (SHA-256) para integridade
   • Criptografia Simétrica (AES) para confidencialidade
   • Criptografia Assimétrica (RSA) para troca de chaves
   • Assinatura Digital para autenticidade
   • Certificado Digital para validação

✅ Demonstrar que sem esses mecanismos, a comunicação falha
```

**[SLIDE 4 - Arquitetura Geral]**
```
Nossa aplicação tem a seguinte estrutura:

┌─────────────────────────────────────────────────────────┐
│         SISTEMA DE COMUNICAÇÃO SEGURA (Java 17)         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌──────────────┐              ┌──────────────┐       │
│  │    ALICE     │              │     BOB      │       │
│  │ (Remetente)  │─────────────▶│ (Destinatário)│       │
│  └──────────────┘              └──────────────┘       │
│         │                              ▲               │
│         │                              │               │
│         ▼                              ▼               │
│  ┌──────────────────────────────────────────┐         │
│  │    CAMADA DE SEGURANÇA CRIPTOGRÁFICA    │         │
│  ├──────────────────────────────────────────┤         │
│  │ • Geração de Hash (SHA-256)              │         │
│  │ • Criptografia AES                       │         │
│  │ • Criptografia RSA                       │         │
│  │ • Assinatura Digital                     │         │
│  │ • Validação de Certificado               │         │
│  └──────────────────────────────────────────┘         │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

**[SLIDE 5 - Componentes do Sistema]**
```
Componentes da Aplicação:

📦 Pacotes Java:
├── com.sistemadecomunicacao.crypto
│   ├── AESUtil.java           → Criptografia Simétrica
│   ├── RSAUtil.java           → Criptografia Assimétrica
│   ├── HashUtil.java          → Hash SHA-256
│   └── SignatureUtil.java     → Assinatura Digital
│
├── com.sistemadecomunicacao.model
│   ├── User.java              → Modelo de Usuário (Alice, Bob)
│   ├── Certificate.java       → Certificado Digital
│   ├── MessagePackage.java    → Pacote de Mensagem Criptografada
│   └── ReceptionResult.java   → Resultado de Recepção
│
├── com.sistemadecomunicacao.service
│   ├── SenderService.java     → Serviço de Envio
│   ├── ReceiverService.java   → Serviço de Recepção
│   └── CertificateService.java→ Serviço de Certificado
│
└── com.sistemadecomunicacao.config
    └── DemoKeyMaterial.java   → Chaves de Demonstração

Próximo: Os fundamentos criptográficos por trás de tudo isso!
```

---

### ⏱️ **APRESENTADOR 2: Fundamentos Criptográficos - Hash e AES (4 minutos)**

**[SLIDE 6 - Hash SHA-256]**
```
HASH SHA-256: O Guardião da Integridade

O que é?
▶ Função que transforma qualquer texto em uma "impressão digital" única
▶ 256 bits = 64 caracteres hexadecimais
▶ DETERMINÍSTICO: mesma entrada = mesmo hash sempre
▶ IRREVERSÍVEL: não é possível reconstruir o original
▶ UMA SÓ MUDANÇA no texto = hash completamente diferente

Exemplo:
Entrada:  "Olá Bob, tudo bem?"
Hash:     5f4a7c2e8b9d1f3a6c4e2b8d7a9f1c3e

Entrada:  "Olá Bob, tudo bem?"  [mesmo texto]
Hash:     5f4a7c2e8b9d1f3a6c4e2b8d7a9f1c3e  [mesmo hash]

Entrada:  "Olá Bob, tudo bom?"  [UMA letra diferente]
Hash:     a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6  [COMPLETAMENTE diferente]

Por que funciona?
Se o receptor calcula o hash da mensagem recebida e bate com o hash 
recebido, a mensagem não foi alterada!
```

**[SLIDE 7 - Aplicação do Hash no Nosso Sistema]**
```
FLUXO: Garantindo Integridade com Hash

1. ALICE quer enviar "Oi Bob, compra café?"
   
   ┌─────────────────────────┐
   │ Mensagem Original       │
   │ "Oi Bob, compra café?"  │
   └────────────┬────────────┘
                │
                ▼
   ┌─────────────────────────┐
   │   SHA-256 Hash Generator│
   │   (HashUtil.java)       │
   └────────────┬────────────┘
                │
                ▼
   ┌──────────────────────────────┐
   │ Hash da Mensagem             │
   │ "a3f8d9c2e1b7..." (64 chars) │
   └──────────────────────────────┘

2. BOB recebe "Oi Bob, compra café?" + hash "a3f8d9c2e1b7..."
   
   Calcula o hash da mensagem recebida
   Compara: seu hash bate com o recebido?
   
   ✅ SIM  → Mensagem íntegra, não foi alterada!
   ❌ NÃO → Mensagem foi alterada no caminho!
```

**[SLIDE 8 - Criptografia Simétrica (AES)]**
```
CRIPTOGRAFIA SIMÉTRICA AES-256: O Segredo Compartilhado

O que é?
▶ Usa UMA ÚNICA CHAVE para cifrar E decifrar
▶ AES = Advanced Encryption Standard (padrão mundial)
▶ 256 bits = chave muito forte (2^256 possibilidades)
▶ Rápida e eficiente

Como funciona?
┌──────────────────┐
│ Mensagem Clara   │  "Olá Bob, tudo bem?"
│ ex: "Olá Bob..."  │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│ Chave Simétrica  │  ex: "minha_chave_super_secreta_256bits"
│ (compartilhada)  │
└────────┬─────────┘
         │
         ▼
┌──────────────────────────────┐
│ Criptografar (AES)           │
│ (AESUtil.java)               │
└────────┬─────────────────────┘
         │
         ▼
┌──────────────────────────────┐
│ Mensagem Criptografada       │
│ "x8k9w2q3j5f7..." (binário)  │
└──────────────────────────────┘

Problema: Como compartilhar essa chave com segurança?
▶ Não podemos enviar a chave pelo mesmo canal!
▶ Alguém pode interceptar!

Solução? CRIPTOGRAFIA ASSIMÉTRICA! (próximo slide)
```

**[SLIDE 9 - Por que AES no Nosso Sistema]**
```
VANTAGENS DO AES:

✅ VELOCIDADE: Criptografa grandes volumes rapidamente
✅ FORÇA: 256 bits = praticamente impossível quebrar por força bruta
✅ PADRÃO: Usada por governos e bancos worldwide
✅ EFICIÊNCIA: Usa menos processamento que RSA

DESVANTAGEM:
❌ Precisa compartilhar a chave (problema resolvido com RSA!)

No nosso sistema:
1. Alice gera uma chave AES aleatória
2. Criptografa a mensagem com essa chave AES
3. Criptografa a chave AES com a chave RSA pública de Bob
4. Envia tudo junto
5. Bob decripta a chave AES (com sua chave RSA privada)
6. Decripta a mensagem (com a chave AES agora conhecida)
```

**[SLIDE 10 - Demonstração Hash vs AES]**
```
EXEMPLO PRÁTICO:

MENSAGEM ORIGINAL:
"Alice: Transferir R$ 1000 para Bob"

COM HASH (SHA-256):
Integridade garantida, mas QUALQUER UMA pode ler
Hash: "5f4a7c2e8b9d1f3a6c4e2b8d7a9f1c3e"

COM AES-256:
Confidencialidade garantida
Criptografada: "x8k9w2q3j5f7m2n9p4r1s8t3u6v9w2x5y8z1a4b7c0d3e6"
Ninguém consegue ler sem a chave!

COM HASH + AES:
✅ Confidencialidade (AES)
✅ Integridade (Hash)
❌ Autenticidade? (não sabemos quem enviou)
❌ Como Bob confia na chave AES?

Solução: CRIPTOGRAFIA ASSIMÉTRICA!
```

**[SLIDE 11 - Resumo Hash e AES]**
```
COMPARAÇÃO:

┌─────────────────────────────────────────┐
│ HASH (SHA-256)                          │
├─────────────────────────────────────────┤
│ Propósito: Garantir Integridade         │
│ Entrada: Texto de qualquer tamanho      │
│ Saída: 64 caracteres (256 bits)        │
│ Bidirecional: NÃO (irreversível)       │
│ Chave: NÃO (determinístico)            │
│ Velocidade: ⚡⚡⚡ Muito rápido         │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ AES-256 (Simétrica)                     │
├─────────────────────────────────────────┤
│ Propósito: Garantir Confidencialidade   │
│ Entrada: Texto de qualquer tamanho      │
│ Saída: Texto criptografado              │
│ Bidirecional: SIM (pode decriptar)      │
│ Chave: SIM (precisa compartilhar)       │
│ Velocidade: ⚡⚡⚡ Muito rápido         │
└─────────────────────────────────────────┘

Próximo: Como compartilhar a chave AES com segurança?
```

---

### ⏱️ **APRESENTADOR 3: Criptografia Assimétrica (RSA) e Assinatura Digital (4 minutos)**

**[SLIDE 12 - Criptografia Assimétrica (RSA)]**
```
CRIPTOGRAFIA ASSIMÉTRICA RSA-2048: O Problema Resolvido

O que é?
▶ USA DUAS CHAVES: Pública (compartilhada) e Privada (secreta)
▶ O que a chave pública criptografa, SÓ a chave privada decripta
▶ O que a chave privada assina, QUALQUER UMA pode verificar com a pública
▶ RSA-2048 = 2048 bits (muito seguro!)

Analogia Simples:
┌────────────────────────────────────────────────────┐
│ Imagine uma caixa de correio pública:             │
│                                                   │
│ QUALQUER PESSOA pode colocar uma carta (publica) │
│ MAS SÓ O DONO tem a chave para abrir (privada)   │
│                                                   │
│ RSA funciona assim!                              │
└────────────────────────────────────────────────────┘

Como funciona?
1. BOB gera um par de chaves:
   • Chave Pública: compartilha com Alice
   • Chave Privada: guarda em segredo

2. ALICE criptografa a chave AES com a chave pública de Bob
   (qualquer um poderia fazer isso, mas SÓ Bob consegue abrir)

3. ALICE envia a chave AES criptografada para Bob

4. BOB usa sua chave privada para decriptar e obter a chave AES

5. BOB agora tem a chave AES e consegue decriptar a mensagem!
```

**[SLIDE 13 - Geração de Chaves RSA]**
```
GERAÇÃO DE CHAVES NO NOSSO SISTEMA (RSAUtil.java):

┌─────────────────────────────────┐
│ Gerador de Chaves RSA           │
│ - Tamanho: 2048 bits            │
│ - Algoritmo: RSA                │
│ - Provider: Java Security       │
└────────────┬────────────────────┘
             │
             ▼
        ┌─────────────────────────────────┐
        │ ALICE                           │
        ├──────────────────────────────┬──┤
        │ Chave Pública:               │  │
        │ "MIIBIjANBgkqhkiG9w0B..." │ │ │ Compartilha
        │ (pode dar para qualquer um) │  │ ↓
        │                              │  │
        │ Chave Privada:               │  │ Bob
        │ "MIIEvQIBADANBgkqhkiG..." │ │ │ recebe
        │ (GUARDA COM SEGURANÇA)     │  │
        └──────────────────────────────┴──┘

        ┌─────────────────────────────────┐
        │ BOB                             │
        ├──────────────────────────────┬──┤
        │ Chave Pública:               │  │
        │ "MIIBIjANBgkqhkiG9w0B..." │  │ │ Compartilha
        │ (pode dar para qualquer um) │  │ ↓
        │                              │  │ Alice
        │ Chave Privada:               │  │ recebe
        │ "MIIEvQIBADANBgkqhkiG..." │  │ │
        │ (GUARDA COM SEGURANÇA)      │  │
        └──────────────────────────────┴──┘
```

**[SLIDE 14 - Fluxo Completo: Hash + AES + RSA]**
```
ALICE ENVIA MENSAGEM PARA BOB:

PASSO 1: Gerar Hash
┌─────────────────────────────────────┐
│ Mensagem: "Oi Bob, tudo bem?"      │
└────────────┬────────────────────────┘
             │
             ▼
Hash SHA-256: "a3f8d9c2e1b7..." (64 chars)

PASSO 2: Gerar Chave AES
┌─────────────────────────────────────┐
│ Gerar chave AES aleatória           │
│ Chave AES: "randomchave256bits..."  │
└─────────────────────────────────────┘

PASSO 3: Criptografar Mensagem com AES
┌──────────────────────┐
│ Mensagem + Hash      │
│ "Oi Bob...a3f8d..."  │
└────────────┬─────────┘
             │
             ▼
Mensagem Criptografada: "x8k9w2q3j5f7m2n9p4r1s8t3u6v9w2x5y8z1a4b7c0d3e6"
(só funciona com a chave AES)

PASSO 4: Criptografar Chave AES com RSA de Bob
┌──────────────────────────────────────┐
│ Chave AES: "randomchave256bits..."    │
│ Chave RSA Pública de Bob              │
└────────────┬─────────────────────────┘
             │
             ▼
Chave AES Criptografada: "MIIBIjANBgkqhkiG9w0BQEFAAOCAQAwGzAdBgkqhkiG9w0BA..." 
(só Bob consegue abrir com sua chave privada)

PASSO 5: Enviar Pacote
Alice → ["Mensagem Cripto", "Chave AES Cripto"] → Bob
```

**[SLIDE 15 - Assinatura Digital: Autenticidade]**
```
ASSINATURA DIGITAL: "Essa mensagem é mesmo de Alice?"

O que é?
▶ Garante que a mensagem veio de Alice (AUTENTICIDADE)
▶ Alice ASSINA a mensagem com sua chave privada
▶ Bob VERIFICA a assinatura com a chave pública de Alice
▶ Se a assinatura for válida, garantido que foi Alice

Como funciona?

ALICE (Remetente):
┌────────────────────────────┐
│ Mensagem: "Oi Bob..."      │
│ + Hash                     │
└────────────┬───────────────┘
             │
             ▼
      ┌─────────────────────────────────┐
      │ Assinar com Chave Privada Alice │
      │ (SignatureUtil.java)            │
      └────────────┬────────────────────┘
                   │
                   ▼
         ┌──────────────────────────┐
         │ Assinatura Digital       │
         │ "3f5a7b2c9d1e..." (256)  │
         └──────────────────────────┘

BOB (Destinatário):
┌────────────────────────────────────────┐
│ Mensagem: "Oi Bob..."                  │
│ + Hash                                 │
│ + Assinatura: "3f5a7b2c9d1e..."        │
│ + Chave Pública Alice                  │
└────────────┬───────────────────────────┘
             │
             ▼
      ┌──────────────────────────────────┐
      │ Verificar Assinatura             │
      │ com Chave Pública Alice          │
      └────────────┬─────────────────────┘
                   │
                   ▼
      ┌──────────────────────────┐
      │ ✅ Assinatura Válida     │
      │                          │
      │ Garantido que Alice      │
      │ enviou essa mensagem!    │
      └──────────────────────────┘
```

**[SLIDE 16 - Exemplo de Verificação de Assinatura]**
```
CENÁRIO 1: Mensagem Autêntica
┌──────────────────────────────────┐
│ Alice envia: "Transferir R$1000"  │
│ Assina com sua chave privada      │
│ Assinatura válida: SIM ✅         │
│                                  │
│ Resultado:                        │
│ ✅ Mensagem é de Alice            │
│ ✅ Não foi alterada               │
│ ✅ Bob confia 100%                │
└──────────────────────────────────┘

CENÁRIO 2: Mensagem Alterada
┌──────────────────────────────────┐
│ Alice envia: "Transferir R$1000"  │
│ Bob recebe: "Transferir R$10000"  │ (alterada!)
│ Assina com sua chave privada      │
│ Assinatura válida: NÃO ❌         │
│                                  │
│ Resultado:                        │
│ ❌ Mensagem foi alterada!         │
│ ❌ Bob rejeita a mensagem         │
│ ❌ Sistema detecta fraude         │
└──────────────────────────────────┘

CENÁRIO 3: Falsa Identidade
┌──────────────────────────────────┐
│ Malandro envia: "Transferir R$..." │
│ Assina com sua chave privada       │
│ Assinatura válida: NÃO ❌          │
│ (não bate com chave pública Alice) │
│                                   │
│ Resultado:                         │
│ ❌ Mensagem não é de Alice         │
│ ❌ Bob rejeita a mensagem          │
│ ❌ Ataque detectado!               │
└──────────────────────────────────┘
```

**[SLIDE 17 - Resumo: Os Três Pilares]**
```
RESUMO: Confidencialidade, Integridade e Autenticidade

1. HASH (Integridade)
   ✅ Detecta alterações na mensagem
   ✅ Rápido e leve
   ❌ Não previne leitura não autorizada

2. AES (Confidencialidade)
   ✅ Protege o conteúdo da mensagem
   ✅ Muito rápido
   ❌ Precisa compartilhar chave

3. RSA (Segurança da Chave)
   ✅ Compartilha chave AES com segurança
   ✅ Permite assinatura digital
   ❌ Mais lento que AES

4. ASSINATURA DIGITAL (Autenticidade)
   ✅ Prova quem enviou a mensagem
   ✅ Não-repúdio (Alice não pode negar)
   ❌ Precisa validar certificado

JUNTOS = SEGURANÇA COMPLETA! 🔐

Próximo: Como validamos identidades com Certificados?
```

---

### ⏱️ **APRESENTADOR 4: Certificados Digitais e Fluxo Completo (4 minutos)**

**[SLIDE 18 - Certificado Digital: A Identidade Verificada]**
```
CERTIFICADO DIGITAL: "Essa chave pública é mesmo de Alice?"

O Problema:
Bob recebe uma chave pública e pensa: "Essa é a chave de Alice?"
Mas e se um invasor enviar sua própria chave dizendo que é de Alice?

A Solução: CERTIFICADO DIGITAL
Um documento digital que:
✅ Confirma a identidade da pessoa
✅ Contém a chave pública
✅ É assinado por uma autoridade confiável
✅ Não pode ser falsificado

Analogia:
┌────────────────────────────────────┐
│ Sua identidade normal:             │
│ Carteira de Identidade             │
│ - Seu nome e foto                  │
│ - Assinado pelo governo            │
│ - Difícil de falsificar            │
│                                   │
│ Certificado Digital é similar!    │
│ - Seu nome e chave pública         │
│ - Assinado por autoridade (AC)     │
│ - Difícil de falsificar            │
└────────────────────────────────────┘
```

**[SLIDE 19 - Estrutura do Certificado Simulado]**
```
CERTIFICADO SIMULADO (JSON) - alice_certificate.json

{
  "issuer": "Autoridade Certificadora Simulada",
  "subject": "Alice",
  "validFrom": "2024-01-01",
  "validTo": "2025-12-31",
  "publicKey": "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8A..." (chave pública),
  "signature": "3f5a7b2c9d1e4g6h8i0j..." (assinado por AC),
  "serialNumber": "12345678",
  "thumbprint": "a1b2c3d4e5f6g7h8i9j0..." (hash único)
}

CAMPOS IMPORTANTES:

1. ISSUER: Quem emitiu o certificado?
   → Autoridade Certificadora Simulada (confiável)

2. SUBJECT: Para quem é o certificado?
   → Alice (proprietária do certificado)

3. VALID FROM / VALID TO: Período de validade?
   → 2024-01-01 até 2025-12-31 (não expirou)

4. PUBLIC KEY: Qual é a chave pública?
   → MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8A... (chave de Alice)

5. SIGNATURE: Como provar que não é falso?
   → Assinado pela Autoridade Certificadora

6. THUMBPRINT: Identificador único?
   → Hash SHA-256 do certificado completo
```

**[SLIDE 20 - Validação de Certificado]**
```
FLUXO: Bob validando o certificado de Alice

1. BOB recebe mensagem assinada por Alice
   ├─ Mensagem: "Oi Bob, tudo bem?"
   ├─ Assinatura: "3f5a7b2c9d1e..."
   └─ Certificado de Alice: alice_certificate.json

2. BOB executa validações:

   ✅ VERIFICAR IDENTIDADE
      Certificado diz: "Esta é a chave pública de Alice"
      Bob confia? SIM (emitido por autoridade confiável)

   ✅ VERIFICAR VALIDADE
      Hoje: 2024-06-13
      Válido de: 2024-01-01
      Válido até: 2025-12-31
      Status: VÁLIDO ✅

   ✅ VERIFICAR ASSINATURA DO CERTIFICADO
      Certificado foi assinado pela AC?
      Bob valida com chave pública da AC
      Status: VÁLIDO ✅

   ✅ VERIFICAR NÃO-REVOGAÇÃO
      Certificado foi revogado?
      Status: ATIVO ✅

3. RESULTADO:
   ✅ Certificado é válido
   ✅ Pode confiar na chave pública de Alice
   ✅ Pode verificar a assinatura da mensagem
   ✅ Garante autenticidade!
```

**[SLIDE 21 - O Fluxo Completo de Comunicação]**
```
SEQUÊNCIA COMPLETA: Alice → Bob (Segura!)

ALICE:
┌─────────────────────────────────────────────────────┐
│ 1. Compor mensagem: "Oi Bob, tudo bem?"            │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 2. Calcular Hash SHA-256                           │
│    Hash: "a3f8d9c2e1b7..."                         │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 3. Gerar Chave AES aleatória                       │
│    Chave AES: "randomchave256bits..."              │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 4. Criptografar (Mensagem + Hash) com AES         │
│    Resultado: "x8k9w2q3j5f7..."                    │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 5. Assinar com chave privada Alice                 │
│    (usa hash da mensagem)                          │
│    Assinatura: "3f5a7b2c9d1e..."                   │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 6. Criptografar Chave AES com RSA público Bob    │
│    Chave AES Cripto: "MIIBIjAN..."                 │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ PACOTE FINAL ENVIADO:                              │
│ {                                                   │
│   "mensagemCriptografada": "x8k9w2q3...",         │
│   "chaveAESCriptografada": "MIIBIjAN...",         │
│   "assinatura": "3f5a7b2c9d1e...",                │
│   "certificado": alice_certificate.json            │
│ }                                                   │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
            (TRANSMISSÃO)
               │
               ▼
              BOB
┌─────────────────────────────────────────────────────┐
│ 1. Receber pacote                                   │
│    ├─ Mensagem Criptografada: "x8k9w2q3..."       │
│    ├─ Chave AES Criptografada: "MIIBIjAN..."      │
│    ├─ Assinatura: "3f5a7b2c9d1e..."               │
│    └─ Certificado Alice: alice_certificate.json    │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 2. Validar Certificado de Alice                    │
│    ✅ Identidade confirmada                        │
│    ✅ Não expirado                                 │
│    ✅ Assinatura válida                            │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 3. Decriptar Chave AES com Chave Privada RSA      │
│    (só Bob pode fazer)                             │
│    Chave AES obtida: "randomchave256bits..."       │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 4. Decriptar Mensagem com Chave AES              │
│    Mensagem: "Oi Bob, tudo bem?"                  │
│    Hash: "a3f8d9c2e1b7..."                        │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 5. Verificar Integridade (Hash)                    │
│    Calcula hash da mensagem recebida              │
│    Compara com hash recebido                      │
│    ✅ Hash bate! Não foi alterada!                 │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ 6. Verificar Autenticidade (Assinatura)           │
│    Verifica assinatura com chave pública Alice    │
│    ✅ Assinatura válida! É mesmo de Alice!        │
└──────────────┬──────────────────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────────────────┐
│ RESULTADO FINAL:                                    │
│ ✅ Confidencialidade: Mensagem criptografada      │
│ ✅ Integridade: Hash validado                     │
│ ✅ Autenticidade: Assinatura verificada           │
│ ✅ Identidade: Certificado validado               │
│                                                    │
│ BOB CONFIA 100% NA MENSAGEM! 🔐                    │
└─────────────────────────────────────────────────────┘
```

**[SLIDE 22 - Cenários de Falha (Segurança em Ação)]**
```
SEGURANÇA EM AÇÃO: O Sistema Detecta Problemas!

CENÁRIO 1: Mensagem Alterada
┌───────────────────────────────────┐
│ Alice envia: "Transferir R$1000"   │
│ Invasor altera: "Transferir R$10M" │
│ (durante a transmissão)            │
│                                   │
│ Bob calcula o hash da mensagem:   │
│ Recebido: "a3f8d9c2e1b7..."      │
│ Calculado: "x1y2z3a4b5c6..."     │
│ ❌ HASH NÃO BATE!                 │
│                                   │
│ Resultado: MENSAGEM REJEITADA! ❌  │
│ Bob percebe a tentativa de fraude │
└───────────────────────────────────┘

CENÁRIO 2: Certificado Expirado
┌───────────────────────────────────┐
│ Certificado Alice:                │
│ Válido até: 2023-12-31            │
│ Hoje: 2024-06-13                  │
│ ❌ EXPIRADO!                      │
│                                   │
│ Bob valida o certificado:         │
│ Status: EXPIRADO                  │
│                                   │
│ Resultado: CERTIFICADO REJEITADO! │
│ Bob não confia na identidade      │
└───────────────────────────────────┘

CENÁRIO 3: Falsa Identidade
┌───────────────────────────────────┐
│ Invasor forja certificado:        │
│ Diz ser "Alice"                   │
│ Mas chave pública é do invasor    │
│                                   │
│ Bob valida assinatura do cert:    │
│ Assinado por: AC Falsa            │
│ Bob não reconhece a AC            │
│ ❌ CERTIFICADO NÃO CONFIÁVEL!     │
│                                   │
│ Resultado: ACESSO NEGADO! ❌      │
│ Ataque detectado!                 │
└───────────────────────────────────┘

CONCLUSÃO: Sistema detecta e rejeita todos os ataques! 🛡️
```

**[SLIDE 23 - Arquitetura de Classes]**
```
DIAGRAMA DE CLASSES (Java)

┌──────────────────────────┐
│      Main (console)      │ ← Ponto de entrada
└────────────┬─────────────┘
             │ executa
             ▼
┌──────────────────────────────────────┐
│ SenderService                        │
├──────────────────────────────────────┤
│ + enviarMensagem(mensagem, usuario)  │
│   └─ Coordena todo envio             │
└────────────┬─────────────────────────┘
             │ usa
             ├─────────────────┬────────────────┬──────────────┐
             ▼                 ▼                ▼              ▼
     ┌─────────────┐  ┌──────────────┐  ┌─────────┐   ┌────────────┐
     │ HashUtil    │  │ AESUtil      │  │ RSAUtil │   │SignatureUtil
     ├─────────────┤  ├──────────────┤  ├─────────┤   ├────────────┤
     │SHA-256      │  │Criptografia  │  │Criptog. │   │Assinar     │
     │             │  │Simétrica     │  │Assimét. │   │Mensagem    │
     │+ calcularHash│  │              │  │         │   │            │
     │             │  │+ criptografar│  │+cripto  │   │+assinar    │
     │             │  │             │  │        │   │            │
     │+ verificar  │  │+ decriptografar│ │+decripto│   │+verificar  │
     └─────────────┘  └──────────────┘  └─────────┘   └────────────┘

┌──────────────────────────────────────┐
│ ReceiverService                      │
├──────────────────────────────────────┤
│ + receberMensagem(pacote)            │
│   └─ Coordena todo recebimento       │
└────────────┬─────────────────────────┘
             │ usa
             ├──────────────┬──────────────┐
             ▼              ▼              ▼
     ┌────────────────┐  ┌─────────────┐  ┌──────────────────┐
     │CertificateService │ HashUtil   │  │SignatureUtil     │
     ├────────────────┤  └─────────────┘  ├──────────────────┤
     │+ validarCert   │                   │+ verificarAssin. │
     │+ carregarCert  │                   │                  │
     └────────────────┘                   └──────────────────┘

┌─────────────────────────────────────────────────┐
│ Model Classes                                   │
├─────────────────────────────────────────────────┤
│ User (Alice, Bob com chaves)                    │
│ Certificate (dados do certificado)              │
│ MessagePackage (mensagem criptografada)         │
│ ReceptionResult (resultado de recepção)         │
└─────────────────────────────────────────────────┘
```

---

### ⏱️ **APRESENTADOR 5: Demonstração Prática e Conclusões (4 minutos)**

**[SLIDE 24 - Como Executar o Sistema]**
```
DEMONSTRAÇÃO: Executando o Sistema (passo a passo)

PRÉ-REQUISITOS:
✅ Java 17 instalado
✅ Maven instalado (ou mvnw.cmd no projeto)
✅ Código-fonte compilado

PASSO 1: Compilar
────────────────
$ mvn clean compile

ou

$ mvn clean package

PASSO 2: Executar Demonstração
──────────────────────────────
$ java -cp target/classes:src/main/resources \
  com.sistemadecomunicacao.Main demo

SAÍDA ESPERADA:
═══════════════════════════════════════════════════════
Sistema de Comunicação Segura entre Usuários
═══════════════════════════════════════════════════════

[DEMO] Gerando chaves RSA para Alice...
[DEMO] Gerando chaves RSA para Bob...
[DEMO] Carregando certificado confiável de Alice...

Alice envía mensagem para Bob:
"Olá Bob, tudo bem com você?"

[ENCODE] Calculando hash da mensagem...
[ENCODE] Gerando chave simétrica (AES)...
[ENCODE] Criptografando mensagem com AES...
[ENCODE] Assinando mensagem com chave privada de Alice...
[ENCODE] Criptografando chave AES com RSA de Bob...

Pacote criptografado enviado com sucesso!

[DECODE] Recebendo pacote...
[DECODE] Validando certificado de Alice...
     ✓ Certificado válido
     ✓ Identidade confirmada
[DECODE] Descriptografando chave AES com RSA privado...
[DECODE] Descriptografando mensagem com AES...
[DECODE] Verificando hash (integridade)...
     ✓ Hash confirmado - Mensagem íntegra!
[DECODE] Verificando assinatura (autenticidade)...
     ✓ Assinatura válida - Mensagem autêntica!

RESULTADO FINAL:
───────────────
Mensagem de Alice recebida com sucesso:
"Olá Bob, tudo bem com você?"

✓ CONFIDENCIALIDADE: Mensagem criptografada
✓ INTEGRIDADE: Hash verificado
✓ AUTENTICIDADE: Assinatura válida
✓ IDENTIDADE: Certificado validado

═══════════════════════════════════════════════════════
```

**[SLIDE 25 - Diferentes Cenários de Teste]**
```
CENÁRIOS DISPONÍVEIS NO SISTEMA:

1. CENÁRIO: demo
────────────────
$ java -cp ... com.sistemadecomunicacao.Main demo

Demonstração completa do fluxo seguro
Mostra sucesso em todos os passos

2. CENÁRIO: success
───────────────────
$ java -cp ... com.sistemadecomunicacao.Main success

Teste de sucesso completo
Valida todos os mecanismos de segurança

3. CENÁRIO: message (teste de integridade)
──────────────────────────────────────────
$ java -cp ... com.sistemadecomunicacao.Main message

❌ Altera a mensagem durante transmissão
✓ Sistema detecta alteração no hash
✓ Mensagem é REJEITADA

Saída:
"[ERRO] Hash não corresponde! Mensagem foi alterada!"

4. CENÁRIO: signature (teste de autenticidade)
──────────────────────────────────────────────
$ java -cp ... com.sistemadecomunicacao.Main signature

❌ Forja uma assinatura
✓ Sistema detecta assinatura inválida
✓ Mensagem é REJEITADA

Saída:
"[ERRO] Assinatura inválida! Não é de Alice!"

5. CENÁRIO: certificate (teste de identidade)
──────────────────────────────────────────────
$ java -cp ... com.sistemadecomunicacao.Main certificate

❌ Invalida o certificado
✓ Sistema detecta certificado inválido
✓ Mensagem é REJEITADA

Saída:
"[ERRO] Certificado adulterado ou expirado!"

CONCLUSÃO: Sistema é robusto e detecta todos os ataques! 🛡️
```

**[SLIDE 26 - Estrutura de Arquivos do Projeto]**
```
ESTRUTURA DO PROJETO:

SistemaDeComunicacao/
│
├── pom.xml                          ← Dependências Maven
├── README.md                        ← Documentação básica
├── diagrama-fluxo.md               ← Diagrama de fluxo
├── APRESENTACAO.md                 ← Esta apresentação! 👈
│
├── src/main/java/com/sistemadecomunicacao/
│   │
│   ├── Main.java                   ← Ponto de entrada
│   │
│   ├── crypto/
│   │   ├── AESUtil.java            ← Criptografia Simétrica
│   │   ├── RSAUtil.java            ← Criptografia Assimétrica
│   │   ├── HashUtil.java           ← Hash SHA-256
│   │   └── SignatureUtil.java      ← Assinatura Digital
│   │
│   ├── model/
│   │   ├── User.java               ← Usuário (Alice/Bob)
│   │   ├── Certificate.java        ← Certificado Digital
│   │   ├── MessagePackage.java     ← Pacote de Mensagem
│   │   └── ReceptionResult.java    ← Resultado de Recepção
│   │
│   ├── service/
│   │   ├── SenderService.java      ← Serviço de Envio
│   │   ├── ReceiverService.java    ← Serviço de Recepção
│   │   └── CertificateService.java ← Gerenciamento de Certificados
│   │
│   └── config/
│       └── DemoKeyMaterial.java    ← Chaves de Demonstração
│
├── src/main/resources/
│   └── certificates/
│       └── alice_certificate.json  ← Certificado de Alice
│
└── target/
    └── classes/                    ← Classe compiladas
```

**[SLIDE 27 - Pontos Fortes da Solução]**
```
NOSSA SOLUÇÃO: Pontos Fortes 💪

✅ COMPLETA
   • Implementa todos os 5 requisitos criptográficos
   • Hash, AES, RSA, Assinatura e Certificado

✅ SEGURA
   • Usa algoritmos padrão internacionais (SHA-256, AES-256, RSA-2048)
   • Detecta alterações, falsificações e identidades falsas
   • Nenhuma chave privada em transmissão

✅ EDUCATIVA
   • Código limpo e bem comentado
   • Fácil de entender e modificar
   • Demonstra conceitos reais de segurança

✅ TESTÁVEL
   • 5 cenários diferentes
   • Testes de sucesso e falha
   • Validação de todos os mecanismos

✅ EXTENSÍVEL
   • Arquitetura de serviços bem definida
   • Fácil adicionar novos usuários
   • Fácil integrar com sistemas reais

✅ DOCUMENTADA
   • README completo
   • Código comentado
   • Esta apresentação! 📊

✅ PRONTA PARA PRODUÇÃO
   • Pode ser adaptada para sistemas reais
   • Conceitos aplicáveis em banking, e-commerce, etc.
```

**[SLIDE 28 - Conclusão]**
```
CONCLUSÃO: Segurança é Essencial! 🔐

O que aprendemos:

1. HASH
   └─ Garante que dados não foram alterados

2. CRIPTOGRAFIA SIMÉTRICA (AES)
   └─ Protege dados em repouso e em trânsito

3. CRIPTOGRAFIA ASSIMÉTRICA (RSA)
   └─ Permite compartilhar chaves com segurança

4. ASSINATURA DIGITAL
   └─ Prova autenticidade e não-repúdio

5. CERTIFICADOS DIGITAIS
   └─ Validam identidades de forma confiável

RESULTADO:
Comunicação completamente segura entre Alice e Bob ✅

APLICAÇÕES NO MUNDO REAL:
• 🏦 Internet Banking
• 🛒 E-commerce
• 📧 Email seguro (PGP/GPG)
• 📱 Mensageiros (WhatsApp, Signal)
• 🔑 SSH e certificados SSL/TLS
• ⚖️ Assinaturas de documentos digitais

MENSAGEM FINAL:
"Segurança não é luxo, é necessidade!
Sem esses mecanismos, nossas comunicações seriam vulneráveis.
Entender criptografia é entender o mundo moderno." 🌍

Obrigado pela atenção! Alguma dúvida? 🙋
```

---

## 📺 ROTEIRO DE VÍDEO (Script para Gravação)

### **INTRO (30 segundos)**
```
[APRESENTADOR 1 olha para câmera]

"Olá! Nós somos [NOMES], alunos da turma de Segurança e Auditoria 
em Sistemas, e estamos aqui para apresentar nosso Sistema de 
Comunicação Segura entre Usuários.

Neste vídeo, vamos mostrar como proteger mensagens usando os pilares 
da criptografia moderna: Hash, Criptografia Simétrica, Criptografia 
Assimétrica, Assinatura Digital e Certificados.

Vamos começar!"

[Fade in para SLIDE 1]
```

### **APRESENTADOR 1 (Introdução)**
```
[Mostra SLIDES 1-5 enquanto fala]

"Todo dia, bilhões de pessoas usam internet para se comunicar. 
Mas como garantir que essas comunicações são:

[APONTA para cada item na tela]
- Confidenciais? (Só o destinatário lê)
- Íntegras? (Não foram alteradas)
- Autênticas? (Vieram de quem disse que vieram)
- Não-repudiáveis? (Quem enviou não pode negar)

Essas são as 4 pilares da segurança da informação.

[MUDA para próximo slide]

Nosso projeto implementa isso tudo. Temos uma arquitetura bem definida
com módulos de criptografia, modelos de dados e serviços de envio e 
recepção. Cada componente tem um papel específico.

[Aponta para diagrama de componentes]

Vamos agora entrar nos detalhes técnicos com o [NOME DO APRESENTADOR 2]!"
```

### **APRESENTADOR 2 (Hash e AES)**
```
[Mostra SLIDES 6-11 enquanto fala]

"Vamos começar com os fundamentos: Hash e Criptografia Simétrica.

[APONTA na tela]

HASH SHA-256 é como uma 'impressão digital' de um texto. Se qualquer 
bit mudar, o hash muda completamente. Assim, Bob consegue verificar 
se a mensagem chegou intacta.

Vamos ver um exemplo prático:

[MOSTRA SLIDE DE EXEMPLO]

Se Alice envia 'Olá Bob', o hash é um número específico.
Se alguém altera para 'Olá Bob!' (só uma exclamação), o hash é 
completamente diferente.

Bob calcula o hash da mensagem que recebeu e compara. Se não bater,
ele sabe que foi alterada!

[TRANSIÇÃO]

Mas Hash não criptografa, apenas verifica integridade.

Para CONFIDENCIALIDADE, usamos AES-256 - Criptografia Simétrica.

[APONTA]

Uma chave única criptografa e decripta a mensagem. É muito rápido e 
seguro. Mas... como compartilhar essa chave com segurança?

Essa é a pergunta que o [NOME DO APRESENTADOR 3] vai responder!"
```

### **APRESENTADOR 3 (RSA e Assinatura)**
```
[Mostra SLIDES 12-17 enquanto fala]

"A pergunta é: Como compartilhar a chave AES com segurança?

A resposta é RSA - Criptografia Assimétrica!

[APONTA]

Diferente do AES, RSA usa DUAS chaves:
- Uma pública (que qualquer um pode ter)
- Uma privada (que só o dono tem)

É como uma caixa de correio:
- Qualquer pessoa pode colocar uma carta (chave pública)
- Mas SÓ o dono pode abrir (chave privada)

[MOSTRA DIAGRAMA]

Alice pega a chave pública de Bob, criptografa a chave AES com ela,
e envia para Bob. SÓ Bob consegue abrir com sua chave privada!

[TRANSIÇÃO]

Mas ainda falta AUTENTICIDADE. Como Bob tem certeza que foi Alice 
que enviou?

Resposta: ASSINATURA DIGITAL!

[APONTA]

Alice assina a mensagem com sua chave privada. Bob verifica com a 
chave pública de Alice. Se a assinatura é válida, garante que foi 
Alice!

Se alguém falsificar, a assinatura não bate!

[APONTA PARA APRESENTADOR 4]

Mas como Bob tem certeza que aquela chave pública é mesmo de Alice?
Vamos ver com o [NOME DO APRESENTADOR 4]!"
```

### **APRESENTADOR 4 (Certificados e Fluxo)**
```
[Mostra SLIDES 18-23 enquanto fala]

"Excelente pergunta! Como validar identidades?

CERTIFICADOS DIGITAIS!

[APONTA]

Um certificado é como sua identidade:
- Contém seu nome
- Contém sua chave pública
- É assinado por uma autoridade confiável
- Não pode ser falsificado

[MOSTRA ESTRUTURA JSON]

Aqui está o certificado de Alice em JSON:
- ISSUER: Quem emitiu (Autoridade Certificadora)
- SUBJECT: Para quem (Alice)
- PUBLIC KEY: A chave pública dela
- SIGNATURE: Prova que foi a AC que emitiu
- VALIDADE: Até quando é válido

Bob valida o certificado e sabe que aquela chave pública é mesmo 
de Alice!

[TRANSIÇÃO PARA FLUXO COMPLETO]

Agora vamos ver o fluxo COMPLETO:

[MOSTRA SLIDE 21 - DIAGRAMA LONGO]

1. Alice compõe mensagem
2. Calcula hash
3. Gera chave AES aleatória
4. Criptografa mensagem com AES
5. Assina com sua chave privada
6. Criptografa a chave AES com RSA de Bob
7. Envia tudo em um pacote

Bob recebe:
1. Valida o certificado
2. Descriptografa a chave AES com sua chave privada
3. Descriptografa a mensagem
4. Verifica hash (integridade)
5. Verifica assinatura (autenticidade)

E consegue ler a mensagem com TOTAL CONFIANÇA!

[APONTA PARA APRESENTADOR 5]

Vamos agora ver isso na prática! [NOME]!"
```

### **APRESENTADOR 5 (Demonstração e Conclusão)**
```
[Mostra SLIDES 24-28 enquanto fala]

"Perfeito! Agora vamos ver o sistema rodando!

[ABRE TERMINAL]

Vamos compilar e executar o código:

mvn clean package

[AGUARDA COMPILAÇÃO]

Pronto! Agora vamos rodar o cenário de DEMO:

[DIGITA COMANDO]

java -cp target/classes:src/main/resources \
  com.sistemadecomunicacao.Main demo

[EXECUTA]

[DURANTE EXECUÇÃO]

Vejam! O sistema está:

[APONTA NA TELA DURANTE EXECUÇÃO]

1. Gerando chaves RSA para Alice e Bob
2. Carregando o certificado confiável de Alice
3. Alice envia mensagem para Bob
4. Calcula hash
5. Gera chave AES
6. Criptografa mensagem
7. Assina digitalmente
8. Criptografa chave AES com RSA de Bob
9. Bob recebe e valida certificado
10. Descriptografa chave AES
11. Descriptografa mensagem
12. Verifica hash e assinatura

[MOSTRA RESULTADO]

Mensagem recebida com sucesso! ✓

Agora vamos testar um cenário de FALHA:

java -cp ... com.sistemadecomunicacao.Main message

[EXECUTA]

[APONTA]

Note! Neste cenário, alteramos a mensagem. Vejam o resultado:

[MOSTRA OUTPUT]

"Hash não corresponde! Mensagem foi alterada!"

O sistema detectou a alteração! 🛡️

[TRANSIÇÃO PARA CONCLUSÃO]

[MOSTRA SLIDE 27 - CONCLUSÃO]

Essa é a beleza da criptografia moderna:

✅ CONFIDENCIALIDADE: Mensagem criptografada
✅ INTEGRIDADE: Hash validado
✅ AUTENTICIDADE: Assinatura verificada
✅ IDENTIDADE: Certificado validado

[APONTA]

Esses conceitos não são apenas teóricos. São usados diariamente:

- Em seu banco online (SSL/TLS)
- Quando você compra na Amazon (Certificados)
- No WhatsApp (End-to-end encryption)
- Em assinatura digital de documentos

[FINAL]

Obrigado por assistir! Qualquer dúvida, estamos aqui para responder!

👨‍💼 [NOMES DE TODOS]
```

---

## ✅ DICAS PARA A GRAVAÇÃO DO VÍDEO

### **Técnica de Apresentação**
- Cada apresentador fala por ~4 minutos
- Revezem a câmera entre apresentadores
- Olhem para câmera ao introduzir tópicos
- Apontem na tela quando mostrarem slides
- Usem tom conversacional, não robótico

### **Equipamento**
- Câmera ou webcam boa (1080p mínimo)
- Microfone de qualidade (sem ruído de fundo)
- Iluminação frontal (evite contraluz)
- Fundo limpo e profissional

### **Edição**
- Corte partes longas ou com erros
- Adicione legendas dos nomes dos apresentadores
- Insira screenshots do código quando relevante
- Adicione transições suaves entre apresentadores
- Finalize com créditos de equipe

### **Timing**
- Introdução: 1 min
- Conteúdo teórico: 12 min
- Demonstração prática: 4 min
- Conclusão: 1 min
- **Total: ~18-20 minutos** ✓

---

## 📝 CHECKLIST PARA APRESENTAÇÃO

- [ ] Slides preparados (28 slides)
- [ ] Scripts memorizados ou impressos
- [ ] Demonstração testada (5 cenários)
- [ ] Equipamento testado (câmera, som, luz)
- [ ] Código compilado e pronto
- [ ] Apresentadores em ordem definida
- [ ] Tempo total calculado (~20 min)
- [ ] Vídeo gravado
- [ ] Vídeo editado
- [ ] Código completo no MOODLE
- [ ] ✅ Trabalho entregue!

---

**Desenvolvido pela equipe para o trabalho prático de SA28S**
**Segurança e Auditoria em Sistemas - Prof. Erinaldo Pereira**
