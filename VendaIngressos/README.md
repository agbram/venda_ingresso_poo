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

## 🧠 Conceitos Aplicados

### Serialização
A serialização permite converter objetos Java em bytes para serem gravados em arquivo. No projeto, a classe `Ingresso` implementa `Serializable`, e a classe `GerenciadorArquivo` utiliza `ObjectOutputStream` para salvar e `ObjectInputStream` para carregar os dados do arquivo `ingressos.ser`.

O campo `threadOrigem` é marcado como `transient`, o que significa que ele **não é serializado**. Ao desserializar, seu valor será `null`.

### Multithreading
O sistema simula compras simultâneas utilizando `Thread` e `Runnable`. A classe `CompradorRunnable` implementa `Runnable` e define a tarefa de compra. As threads são criadas com nomes descritivos:

```java
Thread t1 = new Thread(new CompradorRunnable("João", SetorEnum.AMARELO, 2, gerenciador), "Thread-Joao");
t1.start();
t1.join(); // aguarda finalização
```

O método `comprarIngresso()` em `GerenciadorIngresso` é `synchronized`, garantindo que apenas uma thread por vez acesse a lista de ingressos, evitando race conditions.

Uma thread daemon realiza salvamento automático a cada 500ms e é encerrada com `interrupt()` após o `join()` de todos os compradores.

---

## 🌿 Branches

| Branch | O que foi implementado |
|---|---|
| `main` | Código inicial e merges de todas as features |
| `feature/enums` | SetorEnum + refatoração dos if-else de preço (E01 a E03) |
| `feature/pacotes` | Reorganização dos arquivos nos pacotes corretos |
| `feature/excecoes` | Exceções customizadas e correção de bugs |
| `feature/serializacao` | GerenciadorArquivo, serialização e exportação .txt |
| `feature/threads` | CompradorRunnable, synchronized e thread daemon (M01 a M07) |

---

## 👨‍💻 Autor

* Nome: Gustavo Braga
* Turma: TSI - 3º Semestre
* Disciplina: Programação Orientada a Objetos

---
