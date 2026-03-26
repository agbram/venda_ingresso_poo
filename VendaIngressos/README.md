# 🎟️ Sistema de Venda de Ingressos (POO)

## 📌 Descrição

Este projeto consiste em um sistema de venda de ingressos desenvolvido em Java, aplicando conceitos de Programação Orientada a Objetos (POO), multithreading, serialização de dados e tratamento de exceções.

O sistema permite o cadastro e gerenciamento de ingressos por setor, controle de limite de vendas, execução de compras simultâneas e persistência de dados em arquivo.

---

## 🚀 Tecnologias Utilizadas

* Java
* Programação Orientada a Objetos (POO)
* Multithreading
* Serialização de objetos
* Swing (Interface gráfica)

---

## 📂 Estrutura de Pacotes

```
venda_ingresso/
│
├── main/
│   └── Principal.java
│
├── entities/
│   └── Ingresso.java
│
├── enums/
│   └── SetorEnum.java
│
├── exceptions/
│   ├── QuantidadeInvalidaException.java
│   └── SetorEsgotadoException.java
│
├── services/
│   ├── GerenciadorIngresso.java
│   ├── GerenciadorArquivo.java
│   └── CompradorRunnable.java
│
└── ui/
    ├── TelaInicial.java
    ├── JanelaCadastroIngresso.java
    └── JanelaGrafica.java
```

---

## ⚙️ Funcionalidades

* Cadastro de ingressos por setor
* Controle de limite de ingressos por setor
* Aplicação de meia entrada
* Tratamento de exceções personalizadas
* Execução de compras simultâneas com threads
* Salvamento automático (thread daemon)
* Serialização de dados em arquivo `.ser`
* Exportação de relatório em `.txt`

---

## 🧵 Multithreading

O sistema simula múltiplos usuários comprando ingressos simultaneamente através de threads.

Cada compra registra a thread responsável utilizando:

```
Thread.currentThread().getName()
```

Após a desserialização, o campo `threadOrigem` pode aparecer como `null`, pois esse atributo não representa um estado persistente confiável da aplicação.

---

## 💾 Persistência de Dados

Os dados são armazenados utilizando serialização em:

* `ingressos.ser` → armazenamento dos objetos
* `ingressos.txt` → relatório legível

---

## ▶️ Como Executar

1. Clone o repositório:

```
git clone <link-do-repositorio>
```

2. Abra o projeto em uma IDE (NetBeans ou VS Code)

3. Execute a classe:

```
Principal.java
```

---

## 🌿 Controle de Versão

O projeto foi desenvolvido utilizando Git com organização por branches:

* `feature/enums`
* `feature/pacotes`
* `feature/excecoes`
* `feature/serializacao`
* `feature/threads`

Os commits seguem o padrão **Conventional Commits**, com mensagens descritivas e separação por requisito.

---

## 👨‍💻 Autor

* Nome: Gustavo Braga
* Disciplina: Programação Orientada a Objetos

---

## 📌 Observações

* O projeto segue boas práticas de organização de código
* Todas as funcionalidades foram implementadas conforme os requisitos da atividade
* O sistema foi estruturado para facilitar manutenção e escalabilidade futura

---
