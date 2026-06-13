# 👥 Guia Prático de Apresentação (5 Apresentadores)

## ⏰ Timeline Geral do Vídeo

| Bloco | Apresentador | Duração | Tempo Acum. |
|---|---|---|---|
| 🎬 Abertura | Todos (brevemente) | 30 seg | 0:30 |
| 1️⃣ Introdução + Arquitetura | Apresentador 1 | 4 min | 4:30 |
| 2️⃣ Hash e AES | Apresentador 2 | 4 min | 8:30 |
| 3️⃣ RSA e Assinatura | Apresentador 3 | 4 min | 12:30 |
| 4️⃣ Certificados + Fluxo | Apresentador 4 | 4 min | 16:30 |
| 5️⃣ Demonstração Prática | Apresentador 5 | 4 min | 20:30 |
| 🎬 Conclusão | Apresentador 1 | 30 seg | 21:00 |

**Tempo Total: ~21 minutos**

---

## 🎤 APRESENTADOR 1 - Introdução e Objetivo

**Duração:** 4 minutos (0:00 - 4:30)

### Estrutura:
1. **Abertura (30 seg):**
   - Apresente a equipe
   - Cite a disciplina e professor
   - Contextualize o tema

2. **Problema da Comunicação (1 min):**
   - Mostre os 4 desafios de segurança
   - Use exemplos práticos
   - Crie senso de urgência

3. **Objetivo do Projeto (1 min):**
   - Explique os 5 mecanismos implementados
   - Mostre estrutura geral
   - Antecipe a entrega de valor

4. **Arquitetura Geral (1:30 min):**
   - Mostre diagrama de componentes
   - Explique cada camada
   - Transição para próximo apresentador

### Materiais Visuais:
- Slide capa com nomes e disciplina
- Slide com desafios de segurança
- Slide com objetivos
- Slide com arquitetura geral
- Slide com componentes do sistema

### 💡 Dicas:
- Mantenha contato visual com câmera
- Use gestos para apontar na tela
- Fale com entusiasmo
- Não leia rapidamente

---

## 🔐 APRESENTADOR 2 - Hash e Criptografia Simétrica

**Duração:** 4 minutos (4:30 - 8:30)

### Estrutura:
1. **Introdução ao Hash (2 min):**
   - Explique o que é SHA-256
   - Mostre um exemplo prático
   - Explique por que funciona

2. **Hash em Ação (1 min):**
   - Demonstre no código
   - Mostre fluxo visual
   - Explique detecção de alterações

3. **AES - Criptografia Simétrica (1 min):**
   - Explique conceito de chave única
   - Mostre vantagens e desvantagens
   - Aponte para o problema da chave

### Materiais Visuais:
- Slide técnico de Hash SHA-256
- Slide de exemplo prático
- Slide de fluxo de hash
- Slide de AES
- Diagrama de criptografia simétrica
- Comparação Hash vs AES

### 💡 Dicas:
- Dê exemplos concretos (mudança de 1 bit)
- Use cores diferentes para destaque
- Não entre em detalhes matemáticos pesados
- Faça analogias simples

---

## 🔑 APRESENTADOR 3 - RSA e Assinatura Digital

**Duração:** 4 minutos (8:30 - 12:30)

### Estrutura:
1. **O Problema (30 seg):**
   - Retome: como compartilhar chave AES?
   - Mostre o risco
   - Aponte para solução

2. **RSA - Assimétrica (1:30 min):**
   - Explique par de chaves
   - Mostre analogia de caixa postal
   - Explique fluxo de criptografia
   - Mostre geração de chaves

3. **Assinatura Digital (1:30 min):**
   - Explique autenticidade
   - Mostre fluxo de assinatura
   - Demonstre verificação
   - Mostre cenários de falha

4. **Transição (30 seg):**
   - Mas como Bob confia na chave pública de Alice?
   - Apresente o próximo tópico

### Materiais Visuais:
- Slide RSA-2048
- Analogia de caixa postal
- Diagrama de chaves pública/privada
- Fluxo de criptografia RSA
- Fluxo de assinatura digital
- Exemplos de validação/rejeição
- Resumo dos 3 pilares

### 💡 Dicas:
- Enfatize "pública" vs "privada"
- Use cores consistentes
- Mostre os cenários de sucesso E falha
- Crie antecipação para próximo tema

---

## 📜 APRESENTADOR 4 - Certificados e Fluxo Completo

**Duração:** 4 minutos (12:30 - 16:30)

### Estrutura:
1. **O Problema (30 seg):**
   - Retome: como Bob valida identidade de Alice?
   - Mostre o risco de falsificação
   - Aponte para solução

2. **Certificados Digitais (1:30 min):**
   - Explique conceito
   - Mostre estrutura JSON
   - Explique cada campo
   - Mostre validações

3. **Fluxo Completo (1:30 min):**
   - Trace o caminho completo
   - Mostre Alice enviando
   - Mostre Bob recebendo
   - Mostre todas as validações
   - Resultado final

4. **Segurança em Ação (30 seg):**
   - Mostre 3 cenários de ataque
   - Como cada é detectado
   - Conclusão de robustez

### Materiais Visuais:
- Slide conceito de certificado
- Slide estrutura JSON do certificado
- Slide validação de certificado
- Slide LONGO fluxo completo
- Diagrama de falhas/ataques
- Resumo arquitetura de classes

### 💡 Dicas:
- O fluxo completo é LONGO - explique com calma
- Aponte passo a passo
- Mostre as setas de fluxo
- Reforce "apenas Bob consegue abrir"

---

## 🎬 APRESENTADOR 5 - Demonstração e Conclusão

**Duração:** 4 minutos (16:30 - 20:30)

### Estrutura:
1. **Preparação (30 seg):**
   - Abra terminal
   - Mostrar estrutura de arquivos
   - Compilar código

2. **Demonstração Demo (1:30 min):**
   - Execute cenário demo
   - Aponte cada passo na tela
   - Explique saídas
   - Mostre resultado final

3. **Demonstração Falha (1 min):**
   - Execute cenário message (alteração)
   - Mostre erro de hash
   - Execute cenário signature (assinatura falsa)
   - Mostre erro de autenticidade
   - Reforce robustez

4. **Conclusão (1 min):**
   - Mostre slide de conclusão
   - Resumo dos 5 pilares
   - Exemplos no mundo real
   - Agradecimentos

### Materiais Visuais:
- Slide como executar
- Terminal com código compilado
- Slide de diferentes cenários
- Slide de estrutura de arquivos
- Slide de pontos fortes
- Slide de conclusão

### 💡 Dicas:
- TESTE TUDO ANTES! (compilação, execução)
- Tenha backup dos comandos
- Se der erro, mostre graciosamente
- Aponte claramente na tela durante execução
- Deixe tempo para ler os outputs

---

## 🎥 Dicas de Gravação por Apresentador

### APRESENTADOR 1:
```
✓ Gravação com frente para câmera
✓ Gestos claros e controlados
✓ Procure não ler muito do papel
✓ Fale devagar para audiência acompanhar
✓ Pause entre tópicos principais

Temas principais:
- Problema: Confidencialidade, Integridade, Autenticidade, Não-repúdio
- Solução: 5 mecanismos criptográficos
- Arquitetura: Camadas de segurança
```

### APRESENTADOR 2:
```
✓ Explique exemplos na tela apontando
✓ Use diferentes cores nos exemplos
✓ Pare para deixar ler o exemplo
✓ Repita conceitos-chave
✓ Use uma voz clara

Temas principais:
- Hash = impressão digital
- AES = criptografia rápida com 1 chave
- Problema: como compartilhar a chave?
```

### APRESENTADOR 3:
```
✓ Use analogias do dia a dia
✓ Aponte a correspondência entre analogia e sistema real
✓ Mostre os dois caminhos (encrypt/decrypt, sign/verify)
✓ Reforce a segurança das chaves privadas
✓ Crie senso de drama nos cenários de falha

Temas principais:
- 2 chaves (pública/privada) = segurança
- Caixa postal = qualquer um coloca, só dono abre
- Assinatura = prova de autoria
```

### APRESENTADOR 4:
```
✓ Leia com cuidado o JSON do certificado
✓ Pause entre cada campo explicado
✓ No fluxo completo, use apontador ou cursor
✓ Siga de cima para baixo, esquerda para direita
✓ Reforce validações

Temas principais:
- Certificado = identidade digital
- Validade, Issuer, Subject são campos críticos
- Fluxo completo = integração de TUDO
- Ataques são detectados
```

### APRESENTADOR 5:
```
✓ Velocidade normal (não muito rápido)
✓ Mostre cada passo da compilação
✓ Deixe o terminal visível durante execução
✓ Aponte os pontos-chave na saída
✓ Mostre sucesso E falha

Temas principais:
- Compilar com Maven
- 5 cenários diferentes
- Cada falha é detectada
- Sistema é robusto
```

---

## 📋 Checklist de Preparação

### Antes de Gravar:

#### Todos os Apresentadores:
- [ ] Leia seu script completo 3x
- [ ] Pratique na frente do espelho 2x
- [ ] Tempo total com seu material
- [ ] Memorize transições
- [ ] Identifique palavras difíceis (treinar pronuncia)

#### Apresentador 1:
- [ ] Prepare nomes de todos (certo)
- [ ] Prepare nome do professor (certo)
- [ ] Prepare slides de 1-5
- [ ] Teste transição para Apresentador 2

#### Apresentador 2:
- [ ] Prepare exemplos de hash (32 chars)
- [ ] Saiba diferenças Hash vs AES
- [ ] Apresente o "problema da chave"
- [ ] Teste transição para Apresentador 3

#### Apresentador 3:
- [ ] Saiba explicar chave pública e privada
- [ ] Domine a analogia de caixa postal
- [ ] Explique assinatura digital
- [ ] Mostre 3 cenários de sucesso/falha
- [ ] Teste transição para Apresentador 4

#### Apresentador 4:
- [ ] Domine estrutura do certificado
- [ ] Practique o fluxo longo
- [ ] Saiba apontar cada passo
- [ ] Resuma 5 pilares
- [ ] Teste transição para Apresentador 5

#### Apresentador 5:
- [ ] **COMPILE O CÓDIGO ANTES!**
- [ ] Teste todos os 5 cenários
- [ ] Memorize os comandos
- [ ] Prepare terminal limpo
- [ ] Tenha screenshot de backup

#### Equipamento:
- [ ] Câmera em 1080p ou melhor
- [ ] Microfone testado (sem ruído)
- [ ] Iluminação frontal (evite sombras)
- [ ] Fundo profissional (sem bagunça)
- [ ] Conexão internet estável

#### Técnica:
- [ ] Slides em full screen
- [ ] Fonte grande (legível de longe)
- [ ] Cores contrastantes
- [ ] Transições lisas

---

## 🎬 Ordem de Gravação Recomendada

### Opção 1: Gravação Linear (Recomendado)
Grave em ordem: Apresentador 1 → 2 → 3 → 4 → 5

**Vantagens:**
- Narrativa flui naturalmente
- Mais fácil manter continuidade
- Contexto já foi estabelecido

**Desvantagens:**
- Se alguém erra, recomeça tudo

### Opção 2: Gravação Modular
Grave cada apresentador separadamente com fundo só dele

**Vantagens:**
- Mais flexível
- Erros não afetam outros
- Fácil editar depois

**Desvantagens:**
- Menos continuidade
- Mais trabalho de edição

### Opção 3: Gravação Misturada
Grave em duplas ou trios primeiro, depois final

**Vantagens:**
- Balanço entre continuidade e flexibilidade
- Tempo menor por sessão

**Desvantagens:**
- Complexidade média

**→ Recomendação: Use Opção 1 (Linear)**

---

## ✂️ Edição Pós-Gravação

### Passos de Edição:
1. **Corte de Silêncios**
   - Remove pausas longas
   - Mantém natural

2. **Correção de Áudio**
   - Nível consistente
   - Sem ruído de fundo

3. **Transições entre Apresentadores**
   - Fade suave (0.5 seg)
   - Ou corte direto

4. **Sobreposição de Slides**
   - Sincronize com áudio
   - Mostre cada slide por tempo adequado

5. **Legendas**
   - Nome de apresentador
   - Conceitos técnicos importantes
   - Timestamps dos tópicos

6. **Créditos Finais**
   - Nomes completos
   - "Obrigado por assistir"
   - Citar professor e disciplina

### Software Sugerido:
- OBS Studio (gratuito) - captura
- DaVinci Resolve (gratuito) - edição
- Adobe Premiere (pago) - profissional

---

## 🎯 Objetivos Alcançados

Ao final do vídeo, o espectador deve entender:

- [x] O que é Hash e como verifica integridade
- [x] O que é criptografia simétrica (AES)
- [x] O que é criptografia assimétrica (RSA)
- [x] Por que precisa de 2 tipos de criptografia
- [x] O que é assinatura digital
- [x] Como certificados validam identidade
- [x] Como tudo funciona junto
- [x] Aplicações no mundo real
- [x] Como executar a aplicação
- [x] Que sistema é robusto e detecta ataques

---

## 📞 Contato e Dúvidas

Se durante a gravação tiverem dúvidas:

1. **Sobre conceitos:** Consulte slides 1-5 (teoria básica)
2. **Sobre fluxo:** Veja slide 21 (diagrama completo)
3. **Sobre código:** Execute sistema antes de gravar
4. **Sobre timing:** Use cronômetro durante ensaio

---

**Boa gravação a todos! 🎬🎥📹**

Lembre-se: Qualidade > Perfeição
É melhor um vídeo bom que um perfeito que nunca é gravado!
