# Sistema de Notificações - Padrão Observer

## 📌 Descrição

Este projeto é uma implementação prática do **Padrão de Projeto Observer** em Java.  
O sistema permite que múltiplos usuários (observadores) recebam notificações automaticamente quando um evento ocorre (por exemplo, atualização de produto ou promoções).

O objetivo é demonstrar como desacoplar a lógica de notificação do código principal, promovendo flexibilidade e reaproveitamento.

---

## 🛠️ Estrutura do Projeto

- `Subject.java` - Interface do Sujeito (Subject)
- `Observer.java` - Interface do Observador (Observer)
- `ConcreteSubject.java` - Implementação do Sujeito
- `ConcreteObserver.java` - Implementação do Observador
- `Main.java` - Classe principal para executar o sistema

---

## 📝 Funcionalidades

- Adicionar e remover observadores dinamicamente.
- Notificar todos os observadores quando um evento acontece.
- Simular diferentes tipos de eventos (mensagens de notificação).

---

## ⚙️ Tecnologias

- **Java** (JDK 11+ recomendado)
- Padrão de Projeto: **Observer**

---

## 📚 Padrão de Projeto: Observer

- **Tipo:** Comportamental
- **Propósito:** Permite que um objeto (sujeito) notifique outros objetos (observadores) sobre mudanças de estado sem precisar conhecê-los detalhadamente.
- **Exemplo real:** Notificações de redes sociais, alertas de apps, newsletters.

---

## 💻 Como Executar

1. Clone o repositório:
    ```bash
   `git clone https://github.com/gustavohenriqueT/NotificationSystem.git`

2. Navegue até a pasta `src`:
    ```bash
   `cd NotificationSystem/src`

3. Compile os arquivos Java:
    ```bash
   `javac *.java`

4. Execute a aplicação:
    ```bash
   `java Main`

---

## 🖥️ Exemplo de Saída
    ```bash
    Nova notificação: Novo produto disponível!
    Alice recebeu a notificação: Novo produto disponível!
    Bob recebeu a notificação: Novo produto disponível!
    Nova notificação: Promoção especial de fim de semana!
    Alice recebeu a notificação: Promoção especial de fim de semana!
    Bob recebeu a notificação: Promoção especial de fim de semana!


---

## 🔧 Conceitos Abordados

- Desacoplamento entre Sujeito e Observadores.
- Flexibilidade para adicionar ou remover observadores dinamicamente.
- Reutilização do padrão em múltiplos contextos que envolvam notificações.

---

## 📖 Referências

- [Design Patterns - Observer](https://refactoring.guru/design-patterns/observer/java/example)
- [Exemplos de Observer em Java no GitHub](https://github.com/topics/observer-pattern-java)


