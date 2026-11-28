# Lista de 50 Exercícios em Java

Projeto contendo 50 exercícios práticos em Java focados em fundamentos de lógica de programação, manipulação de dados com `Scanner`, operações matemáticas e estruturas de controle de fluxo.

---

## 📚 Conteúdo dos Exercícios

A lista é dividida didaticamente nas seguintes categorias:

1. **Entrada, Saída e Operações Aritméticas (01 a 10):**
   - Apresentação de usuário, cadastro de aluno, cálculo de idade, cálculo de compras, média de notas, conversor de medidas, salário bruto, dobro/metade, conversão de temperatura e dados de funcionário.

2. **Estruturas Condicionais Simples - `if` (11 a 20):**
   - Entrada em eventos, verificação de nota mínima, saldo disponível, estoque, temperatura alta, limite de velocidade, desconto por valor mínimo, presença mínima, números negativos e status de login.

3. **Estruturas Condicionais Compostas - `if-else` (21 a 30):**
   - Maioridade, aprovação/reprovação escolar, aprovação de compra por saldo, par ou ímpar, permissão para dirigir (idade + CNH), frete grátis, validação de login, saque em caixa eletrônico, desconto em compras e validação de senha.

4. **Estruturas Condicionais Encadeadas - `if-else if-else` (31 a 40):**
   - Fases da vida por idade, conceito escolar (A/B/C/D), faixas salariais, classificação de clima, níveis de XP em jogos, cálculo e classificação de IMC, desconto progressivo, situação acadêmica (nota + frequência), categoria de atleta e categorias de fidelidade de cliente.

5. **Operador Ternário (41 a 45):**
   - Maioridade com ternário, aprovação escolar, paridade de números, cálculo de frete condicional e bonificação salarial.

6. **Estrutura de Seleção Múltipla - `switch-case` (46 a 50):**
   - Dias da semana, cardápio de lanchonete com cálculo de pedido, calculadora simples (operações aritméticas com proteção contra divisão por zero), posto de combustível e planos de assinatura com desconto anual.

---

## 🚀 Como Executar

### Pré-requisitos
- **Java JDK** (versão 17 ou superior recomendada).

### Compilação
Abra o terminal na pasta raiz do projeto e execute:

```bash
# Criar o diretório de saída e compilar todos os exercícios
javac -d bin src/lista/cinquenta/exercicios/*.java
```

### Execução
Para executar qualquer um dos exercícios, utilize o comando `java` informando o classpath e o pacote da classe:

```bash
# Exemplo 1: Executando o exercício 01
java -cp bin lista.cinquenta.exercicios._01ApresentacaoUsuario

# Exemplo 2: Executando a calculadora (exercício 48)
java -cp bin lista.cinquenta.exercicios._48CalculadoraSimples

# Exemplo 3: Executando o plano de assinatura (exercício 50)
java -cp bin lista.cinquenta.exercicios._50PlanoDeAssinatura
```

> **Nota:** Em sistemas operacionais configurados em português (pt-BR), entradas de números com casas decimais via `Scanner` utilizam a vírgula (`,`) como separador decimal (por exemplo, `7,5` ou `1,75`).
