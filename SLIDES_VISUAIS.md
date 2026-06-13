# 📊 SLIDES DA APRESENTAÇÃO

## Slide 1: Capa

```
╔════════════════════════════════════════════════════════════╗
║                                                            ║
║       SISTEMA DE COMUNICAÇÃO SEGURA ENTRE USUÁRIOS         ║
║                                                            ║
║              Trabalho Prático 1 - SA28S                    ║
║                                                            ║
║         Segurança e Auditoria em Sistemas                  ║
║                                                            ║
║              Professor: Erinaldo Pereira                   ║
║                                                            ║
║                                                            ║
║  Integrantes:                                              ║
║  • [Nome 1]                                                ║
║  • [Nome 2]                                                ║
║  • [Nome 3]                                                ║
║  • [Nome 4]                                                ║
║  • [Nome 5]                                                ║
║                                                            ║
║              [Data: junho de 2024]                         ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 2: O Problema da Comunicação

```
╔════════════════════════════════════════════════════════════╗
║          O DESAFIO DA COMUNICAÇÃO NA INTERNET              ║
║                                                            ║
║  Alice                                    Bob              ║
║  (Remetente)                              (Destinatário)   ║
║      │                                       │             ║
║      │    "Oi Bob, tudo bem?"                │             ║
║      │──────────────────────────────────────→│             ║
║      │                                       │             ║
║      │   ❌ Alguém está interceptando?       │             ║
║      │   ❌ A mensagem foi alterada?         │             ║
║      │   ❌ Quem realmente enviou?           │             ║
║      │   ❌ Pode negar o envio depois?       │             ║
║      │                                       │             ║
║                                                            ║
║  OS 4 PILARES DA SEGURANÇA:                                ║
║                                                            ║
║  🔒 CONFIDENCIALIDADE: Só Bob pode ler                     ║
║  ✅ INTEGRIDADE: Mensagem não foi alterada                ║
║  👤 AUTENTICIDADE: Realmente vem de Alice                  ║
║  📋 NÃO-REPÚDIO: Alice não pode negar                      ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 3: Objetivo do Projeto

```
╔════════════════════════════════════════════════════════════╗
║                   OBJETIVO DO PROJETO                      ║
║                                                            ║
║  ✅ Implementar Sistema de Comunicação SEGURA              ║
║                                                            ║
║  Utilizando 5 mecanismos criptográficos:                  ║
║                                                            ║
║  1️⃣  HASH (SHA-256)                                       ║
║     └─ Verificação de Integridade                         ║
║                                                            ║
║  2️⃣  CRIPTOGRAFIA SIMÉTRICA (AES-256)                      ║
║     └─ Confidencialidade da Mensagem                      ║
║                                                            ║
║  3️⃣  CRIPTOGRAFIA ASSIMÉTRICA (RSA-2048)                   ║
║     └─ Proteção da Chave Simétrica                        ║
║                                                            ║
║  4️⃣  ASSINATURA DIGITAL                                   ║
║     └─ Autenticidade do Remetente                         ║
║                                                            ║
║  5️⃣  CERTIFICADO DIGITAL                                  ║
║     └─ Validação de Identidade                            ║
║                                                            ║
║                                                            ║
║  RESULTADO: ✅ Comunicação 100% SEGURA                     ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 4: Arquitetura Geral

```
╔════════════════════════════════════════════════════════════╗
║               ARQUITETURA DO SISTEMA                       ║
║                                                            ║
║        ┌──────────────────────────────────┐                ║
║        │   SISTEMA DE COMUNICAÇÃO SEGURA  │                ║
║        │          (Java 17)               │                ║
║        └──────────────┬───────────────────┘                ║
║                       │                                    ║
║         ┌─────────────┴─────────────┐                      ║
║         │                           │                      ║
║         ▼                           ▼                      ║
║    ┌──────────┐              ┌──────────┐                 ║
║    │   ALICE  │              │    BOB   │                 ║
║    │(Remetente)              │(Destinatário)              ║
║    └──────────┘              └──────────┘                 ║
║         │                           ▲                      ║
║         └───────────┬───────────────┘                      ║
║                     │                                      ║
║                     ▼                                      ║
║   ┌─────────────────────────────────────┐                 ║
║   │  CAMADA DE SEGURANÇA CRIPTOGRÁFICA  │                 ║
║   ├─────────────────────────────────────┤                 ║
║   │ • Cálculo de Hash (SHA-256)         │                 ║
║   │ • Criptografia (AES-256)            │                 ║
║   │ • Criptografia Assimétrica (RSA)    │                 ║
║   │ • Assinatura Digital                │                 ║
║   │ • Validação de Certificado          │                 ║
║   └─────────────────────────────────────┘                 ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 5: Componentes do Sistema

```
╔════════════════════════════════════════════════════════════╗
║              COMPONENTES DA APLICAÇÃO                      ║
║                                                            ║
║  📦 Camada de Criptografia                                ║
║  ├─ AESUtil.java          → Criptografia Simétrica        ║
║  ├─ RSAUtil.java          → Criptografia Assimétrica      ║
║  ├─ HashUtil.java         → Hash SHA-256                  ║
║  └─ SignatureUtil.java    → Assinatura Digital            ║
║                                                            ║
║  📦 Camada de Modelos                                     ║
║  ├─ User.java             → Usuário (Alice, Bob)          ║
║  ├─ Certificate.java      → Certificado Digital           ║
║  ├─ MessagePackage.java   → Pacote Criptografado          ║
║  └─ ReceptionResult.java  → Resultado da Recepção         ║
║                                                            ║
║  📦 Camada de Serviços                                    ║
║  ├─ SenderService.java    → Gerencia Envio                ║
║  ├─ ReceiverService.java  → Gerencia Recepção             ║
║  └─ CertificateService.java → Valida Certificados         ║
║                                                            ║
║  📦 Camada de Configuração                                ║
║  └─ DemoKeyMaterial.java  → Chaves de Demonstração        ║
║                                                            ║
║  📦 Recursos                                              ║
║  └─ alice_certificate.json → Certificado de Alice         ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 6: Hash SHA-256

```
╔════════════════════════════════════════════════════════════╗
║              HASH SHA-256 - INTEGRIDADE                    ║
║                                                            ║
║  O QUE É?                                                  ║
║  • Função que gera "impressão digital" de um texto        ║
║  • Entrada: qualquer tamanho                              ║
║  • Saída: sempre 64 caracteres (256 bits)                ║
║  • IRREVERSÍVEL: não pode recuperar original              ║
║  • DETERMINÍSTICO: mesma entrada = mesmo hash             ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  EXEMPLOS:                                                 ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  Entrada:  "Olá Bob, tudo bem?"                           ║
║  Hash:     a3f8d9c2e1b7f4a6c8e2b5d7a9f1c3e5               ║
║                                                            ║
║  Entrada:  "Olá Bob, tudo bem?"  (MESMO TEXTO)            ║
║  Hash:     a3f8d9c2e1b7f4a6c8e2b5d7a9f1c3e5  (MESMO)     ║
║                                                            ║
║  Entrada:  "Olá Bob, tudo bom?"   (UMA LETRA DIFF)        ║
║  Hash:     x1y2z3a4b5c6d7e8f9g0h1i2j3k4l5m6n7  (DIFF!)   ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  POR QUE FUNCIONA?                                        ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  ✅ Se Bob calcula o hash da mensagem recebida            ║
║  ✅ E compara com o hash recebido                         ║
║  ✅ Se forem iguais → mensagem não foi alterada! ✓        ║
║  ✅ Se forem diferentes → foi alterada! ✗                 ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 7: Aplicação do Hash

```
╔════════════════════════════════════════════════════════════╗
║         HASH EM AÇÃO - VERIFICANDO INTEGRIDADE             ║
║                                                            ║
║  ALICE ENVIA:                                              ║
║  ┌──────────────────────────────────┐                     ║
║  │ Mensagem: "Oi Bob, compra café?" │                    ║
║  └────────────┬─────────────────────┘                     ║
║               │                                            ║
║               ▼  SHA-256                                   ║
║  ┌──────────────────────────────────┐                     ║
║  │ Hash: a3f8d9c2e1b7f4a6c8e2b5d7a9 │                    ║
║  └──────────────────────────────────┘                     ║
║                                                            ║
║  ALICE ENVIA JUNTO: [Mensagem] + [Hash]                  ║
║                                                            ║
║  ─────────────────────────────────────────────────        ║
║                   TRANSMISSÃO                              ║
║  ─────────────────────────────────────────────────        ║
║                                                            ║
║  BOB RECEBE:                                               ║
║  ┌──────────────────────────────────┐                     ║
║  │ Mensagem: "Oi Bob, compra café?" │                    ║
║  │ Hash Recebido: a3f8d9c2e1b7...  │                     ║
║  └────────────┬─────────────────────┘                     ║
║               │                                            ║
║               ▼ SHA-256                                    ║
║  ┌──────────────────────────────────┐                     ║
║  │ Hash Calculado: a3f8d9c2e1b7...  │                     ║
║  └────────────┬─────────────────────┘                     ║
║               │                                            ║
║               ▼                                            ║
║  ┌──────────────────────────────────┐                     ║
║  │ Compara:                         │                     ║
║  │ Recebido = Calculado?            │                     ║
║  │ ✅ SIM → Integridade Garantida!  │                     ║
║  │ ❌ NÃO → Mensagem foi Alterada! │                     ║
║  └──────────────────────────────────┘                     ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 8: Criptografia Simétrica (AES)

```
╔════════════════════════════════════════════════════════════╗
║         CRIPTOGRAFIA SIMÉTRICA (AES-256)                   ║
║                                                            ║
║  O QUE É?                                                  ║
║  • Uma ÚNICA chave para criptografar E descriptografar    ║
║  • AES = Advanced Encryption Standard (padrão mundial)    ║
║  • 256 bits = muito seguro (2^256 possibilidades)        ║
║  • Rápido e eficiente                                     ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  FLUXO:                                                    ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║                    ┌──────────────────┐                    ║
║                    │ Mensagem Clara:  │                    ║
║                    │ "Olá Bob..."     │                    ║
║                    └────────┬─────────┘                    ║
║                             │                              ║
║        ┌────────────────────┘                              ║
║        │    ┌──────────────────────────┐                   ║
║        │    │ Chave AES (compartilhada)│                   ║
║        │    │ "minha_chave_256bits..." │                   ║
║        │    └──────────────┬───────────┘                   ║
║        │                   │                               ║
║        │                   ▼                               ║
║        └──────────▶ ┌──────────────────┐                   ║
║                    │ Criptografar AES │                    ║
║                    │ (AESUtil.java)   │                    ║
║                    └────────┬─────────┘                    ║
║                             │                              ║
║                             ▼                              ║
║                    ┌──────────────────┐                    ║
║                    │ Mensagem Cripto: │                    ║
║                    │ "x8k9w2q3j5f7..."│                    ║
║                    │ (só com chave!)  │                    ║
║                    └──────────────────┘                    ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  PROBLEMA:                                                 ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  ❌ Como compartilhar a chave com Bob com segurança?      ║
║  ❌ Se enviar a chave no mesmo canal, pode interceptar!   ║
║                                                            ║
║  🔐 SOLUÇÃO: CRIPTOGRAFIA ASSIMÉTRICA (próximo slide!)     ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 9: Por que AES no Sistema

```
╔════════════════════════════════════════════════════════════╗
║        POR QUE AES NO NOSSO SISTEMA?                       ║
║                                                            ║
║  VANTAGENS:                                                ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  ⚡ VELOCIDADE                                             ║
║     Criptografa grandes volumes rapidamente                ║
║     Operações simples no processador                       ║
║                                                            ║
║  🔐 FORÇA                                                  ║
║     256 bits = praticamente impossível quebrar             ║
║     Nenhum computador consegue força bruta                 ║
║                                                            ║
║  ✅ PADRÃO INTERNACIONAL                                  ║
║     Usado por governos e bancos worldwide                  ║
║     Confiança estabelecida                                 ║
║                                                            ║
║  💪 EFICIÊNCIA                                             ║
║     Menos processamento que RSA                            ║
║     Bateria e energia economizados                         ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  DESVANTAGEM:                                              ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  ❌ PRECISA COMPARTILHAR A CHAVE                           ║
║     Como enviar chave com segurança?                       ║
║     → SOLUÇÃO: RSA!                                        ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  FLUXO NO NOSSO SISTEMA:                                   ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  1. Alice gera chave AES aleatória                         ║
║  2. Criptografa mensagem com essa chave AES               ║
║  3. Criptografa a chave AES com a chave RSA               ║
║     pública de Bob                                         ║
║  4. Envia tudo junto                                       ║
║  5. Bob decripta a chave AES (com sua chave RSA privada)  ║
║  6. Bob decripta a mensagem (com a chave AES agora       ║
║     conhecida)                                             ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 10: Demonstração Hash vs AES

```
╔════════════════════════════════════════════════════════════╗
║          HASH vs AES - COMPARAÇÃO PRÁTICA                  ║
║                                                            ║
║  CENÁRIO:                                                  ║
║  Mensagem Original: "Alice: Transferir R$ 1000 para Bob"  ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  OPÇÃO 1: COM HASH (SHA-256) APENAS                       ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  Integridade: ✅ GARANTIDA                                ║
║  └─ Hash detecta qualquer alteração                       ║
║                                                            ║
║  Confidencialidade: ❌ NÃO PROTEGIDA                      ║
║  └─ Qualquer um consegue ler a mensagem!                  ║
║  └─ Alice: Transferir R$ 1000 para Bob  ← VISÍVEL!       ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  OPÇÃO 2: COM AES (CRIPTOGRAFIA) APENAS                   ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  Confidencialidade: ✅ GARANTIDA                          ║
║  └─ Mensagem criptografada:                               ║
║  └─ "x8k9w2q3j5f7m2n9p4r1s8t3u6v9w2x5y8z1a4b7c0d3e6"    ║
║                                                            ║
║  Integridade: ❌ NÃO DETECTADA                            ║
║  └─ Se alguém alterar a mensagem criptografada,          ║
║     Bob não consegue detectar.                            ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  OPÇÃO 3: COM HASH + AES (SOLUÇÃO COMPLETA)               ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  ✅ Confidencialidade: Protegida por AES                  ║
║  ✅ Integridade: Verificada por Hash                      ║
║  ❌ Autenticidade: Ainda não (próximo tema!)              ║
║  ❌ Confiança na chave: Precisa de RSA!                   ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slide 11: Resumo Hash e AES

```
╔════════════════════════════════════════════════════════════╗
║           COMPARAÇÃO: HASH vs AES                          ║
║                                                            ║
║  ┌──────────────────────────────────────┐                 ║
║  │ HASH (SHA-256)                       │                 ║
║  ├──────────────────────────────────────┤                 ║
║  │ Propósito: Integridade                │                 ║
║  │ Entrada: Qualquer tamanho             │                 ║
║  │ Saída: 64 caracteres (256 bits)      │                 ║
║  │ Bidirecional: NÃO (irreversível)     │                 ║
║  │ Usa Chave: NÃO (determinístico)      │                 ║
║  │ Velocidade: ⚡⚡⚡ Muito Rápido      │                 ║
║  │ Segurança: ✅ Impossível reverter     │                 ║
║  └──────────────────────────────────────┘                 ║
║                                                            ║
║  ┌──────────────────────────────────────┐                 ║
║  │ AES-256 (Criptografia Simétrica)     │                 ║
║  ├──────────────────────────────────────┤                 ║
║  │ Propósito: Confidencialidade          │                 ║
║  │ Entrada: Qualquer tamanho             │                 ║
║  │ Saída: Texto criptografado            │                 ║
║  │ Bidirecional: SIM (pode decriptar)    │                 ║
║  │ Usa Chave: SIM (precisa compartilhar) │                 ║
║  │ Velocidade: ⚡⚡⚡ Muito Rápido      │                 ║
║  │ Segurança: ✅ Impossível quebrar      │                 ║
║  └──────────────────────────────────────┘                 ║
║                                                            ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║  PRÓXIMO TEMA:                                             ║
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ ║
║                                                            ║
║  Como compartilhar a chave AES com SEGURANÇA?             ║
║                                                            ║
║  🔐 SOLUÇÃO: CRIPTOGRAFIA ASSIMÉTRICA (RSA)               ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

## Slides 12-28: [Continuação...]

*(Os slides 12-28 seguem o mesmo padrão visual dos slides anteriores)*

*Para economizar espaço, mostramos apenas o template. Você pode criar os slides 12-28 seguindo o mesmo formato, usando os conteúdos do arquivo APRESENTACAO.md como referência.*

---

## 🎨 Paleta de Cores Sugerida

```
CORES RECOMENDADAS:

📗 Verde (Segurança, Sucesso):
   HEX: #27AE60
   RGB: (39, 174, 96)

📕 Vermelho (Problema, Erro):
   HEX: #E74C3C
   RGB: (231, 76, 60)

📘 Azul (Informação):
   HEX: #3498DB
   RGB: (52, 152, 219)

📙 Amarelo/Laranja (Atenção):
   HEX: #F39C12
   RGB: (243, 156, 18)

⬛ Cinza/Preto (Texto):
   HEX: #2C3E50
   RGB: (44, 62, 80)

⬜ Branco (Fundo):
   HEX: #FFFFFF
   RGB: (255, 255, 255)
```

---

## 📌 Elementos Visuais para Incluir

### Ícones/Símbolos:
- 🔒 Cadeado = Segurança/Criptografia
- ✅ Check = Sucesso/Válido
- ❌ X = Erro/Inválido
- 👤 Pessoa = Usuário
- 📧 Email = Mensagem
- 🔑 Chave = Chave criptográfica
- ⚡ Raio = Velocidade
- 🛡️ Escudo = Proteção

### Diagramas Recomendados:
- Fluxo de dados (setas)
- Comparação lado-a-lado (tabelas)
- Hierarquias (árvores)
- Timelines (linhas do tempo)
- Componentes de arquitetura (caixas)

### Animações (se usar PowerPoint/Google Slides):
- Entrada de texto (appear)
- Revelação de código (wipe)
- Transição entre slides (dissolve)
- Animação de setas (path)

---

**FIM DOS SLIDES**

Use este documento como referência para criar os slides em sua ferramenta preferida!
