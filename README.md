# 📚 Sistema de Gestão de Seminários

Projeto desenvolvido em Java para praticar e consolidar conceitos fundamentais de **Programação Orientada a Objetos (POO)**, focando em **Associação de Classes** (1:1, 1:N e N:1) e estruturas condicionais para prevenção de exceções (`NullPointerException`).

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (JDK 17+)
* **IDE:** IntelliJ IDEA
* **Controle de Versão:** Git & GitHub

---

## 📌 Funcionalidades & Regras de Negócio

* Um **Aluno** pode estar em apenas um seminário.
* Um **Seminário** pode ter nenhum ou vários alunos.
* Um **Professor** pode ministrar um ou vários seminários.
* Um **Seminário** deve ter um **Local** associado.

---

## 📂 Estrutura do Projeto

```text
src/
 └── ProjetoRelatorioSeminario/
      ├── dominio/
      │    ├── Estudante.java
      │    ├── Local.java
      │    ├── Professor.java
      │    └── Seminario.java
      └── test/
           └── ProjetoSeminarioTest.java