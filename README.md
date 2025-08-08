# Jogo da Forca (Java)

Este é um projeto simples de terminal que implementa o clássico **Jogo da Forca** em Java, utilizando conceitos de programação orientada a objetos, tratamento de exceções e manipulação de strings para exibir visualmente o boneco da forca.

## 🚀 Como Executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/jogo-da-forca.git
cd jogo-da-forca
```

2. Compile o projeto com o `javac` ou use o VSCode com o plugin Java.

3. Para rodar:

```bash
java br.com.dio.forca.Main palavra
```

Exemplo:
```bash
java br.com.dio.forca.Main t e s t e
```

> Cada letra deve ser passada como argumento separado.

---

## 🧱 Estrutura do Projeto

- `br.com.dio.forca.Main` — Classe principal com menu de interação.
- `model/` — Contém os modelos `JogoDaForca`, `LetraDaForca` e `StatusJogo`.
- `exception/` — Exceções personalizadas para jogo finalizado e letra repetida.

---

## ✅ Funcionalidades

- Representação visual da forca com partes do corpo sendo desenhadas.
- Controle de tentativas com letras visíveis/invisíveis.
- Detecção de vitória ou derrota.
- Tratamento de letras repetidas e jogo já finalizado.

---

## 📋 Exemplo de Execução

```bash
Bem vindo ao jogo da forca, tente adivinhar a palavra, boa sorte

  -----  
  |   |  
  |   |  
  |      
  |      
  |      
  |      
  |      
  |      
=========-----

Selecione uma das opções:
1. Informar uma letra
2. Verificar status do jogo
3. Sair
```

---

## 📌 Requisitos

- Java 17+ (ou ajustável para versões anteriores)
- Terminal com suporte a `System.lineSeparator()` (padrão)

---

## 📄 Licença

Este projeto é livre para fins educativos e pessoais. 🌱