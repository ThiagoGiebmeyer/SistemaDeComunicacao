# Diagrama do Fluxo

```mermaid
flowchart LR
    A[Alice digita a mensagem] --> B[SHA-256 da mensagem]
    B --> C[Assinatura digital com chave privada de Alice]
    C --> D[Gera chave AES aleatoria]
    D --> E[Criptografa a mensagem com AES]
    D --> F[Criptografa a chave AES com RSA usando a chave publica de Bob]
    E --> G[Pacote enviado]
    F --> G
    H[Certificado JSON de Alice] --> G
    G --> I[Bob recebe o pacote]
    I --> J[Valida o certificado]
    J --> K[Recupera a chave publica de Alice]
    K --> L[Descriptografa a chave AES com a chave privada de Bob]
    L --> M[Descriptografa a mensagem com AES]
    M --> N[Recalcula SHA-256]
    N --> O[Verifica assinatura digital]
    O --> P[Exibe mensagem, integridade, assinatura e certificado]
```