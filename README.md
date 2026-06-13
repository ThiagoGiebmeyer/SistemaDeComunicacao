# Sistema de Comunicacao Segura

Aplicacao Java de console que simula a comunicacao segura entre Alice e Bob com:

- SHA-256 para integridade.
- AES para criptografia da mensagem.
- RSA para proteger a chave AES.
- RSA com SHA-256 para assinatura digital.
- Certificado digital simulado em JSON para validacao da identidade.

## Como executar

### Opcao 1: com Maven

```bash
mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main
```

Para executar um cenario especifico:

```bash
mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main -Dexec.args=success
mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main -Dexec.args=message
mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main -Dexec.args=signature
mvn exec:java -Dexec.mainClass=com.sistemadecomunicacao.Main -Dexec.args=certificate
```

### Opcao 2: compilacao manual com javac

```powershell
Set-Location c:\All\Projetos\SistemaDeComunicacao
$sources = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out @sources
java -cp "out;src/main/resources" com.sistemadecomunicacao.Main demo
```

## Cenarios disponiveis

- `demo`: executa sucesso, mensagem alterada, assinatura alterada e certificado alterado.
- `success`: executa apenas o fluxo normal.
- `message`: altera a mensagem criptografada e mostra falha de integridade.
- `signature`: altera a assinatura e mostra falha de autenticacao.
- `certificate`: altera o certificado e mostra falha na validacao.

## Estrutura principal

- `src/main/java/com/sistemadecomunicacao/Main.java`
- `src/main/java/com/sistemadecomunicacao/crypto/`
- `src/main/java/com/sistemadecomunicacao/model/`
- `src/main/java/com/sistemadecomunicacao/service/`
- `src/main/resources/certificates/alice_certificate.json`

## Observacao sobre o certificado

O certificado e simulado em JSON local e funciona como confianca estatica para a demonstracao. A validacao compara os campos recebidos com o certificado confiavel armazenado no projeto.

## Diagrama do fluxo

Veja o arquivo [diagrama-fluxo.md](diagrama-fluxo.md).