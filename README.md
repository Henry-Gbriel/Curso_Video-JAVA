# ☕ Curso de Java para Iniciantes — Curso em Vídeo

> Repositório de estudos do curso gratuito de Java do professor Gustavo Guanabara (Curso em Vídeo).  
> Acompanhamento completo das aulas com exercícios práticos e projetos desenvolvidos em aula.

---

## 🗂️ Estrutura Real do Repositório

```
src/
├── PrimeiraAula/
│   └── Main.java
│
├── Segunda_Aula/
│   ├── MinhaSegundaAula.java
│   └── Utilizando_JavaFX/
│
├── Terceira_Aula/
│   ├── SomaSwing.java
│   ├── TesteTipo.java
│   └── TipoPrimitivos.java
│
├── Qaurta_Aula/
│   ├── DivisaoResto.java
│   ├── OperadoresAriitmeticos.java
│   └── OperadorLogicoRelacionais.java
│
├── Quinta_Aula/
│   ├── Eleicao.java
│   ├── EstruturaCodicionais.java
│   ├── ParImpar.java
│   ├── testbolsonaro02jpg.jpg
│   ├── testebolsonaro.jpg
│   ├── testlula.jpg
│   └── testlula02.jpg
│
├── Sexta_Aula/
│   ├── EstruturaRepeticao.java
│   ├── Numeros.java
│   ├── RepeticaoFor.java
│   └── SistemaFatorial.java
│
├── OitavaAula/
│   ├── PercorrerMes.java
│   ├── VetoresInical.java
│   └── VetorFor.java
│
└── NonaAula/
    ├── MetodoInicial.java
    ├── Operacoes.java
    └── TesteFunc.java
```

---

## 📚 Conteúdo por Aula

### 🟢 Primeira Aula — Introdução ao Java
- O que é Java e por que aprender
- Instalação do JDK e IntelliJ IDEA
- Primeiro programa: `Hello, World!`
- Estrutura básica de uma classe Java
- `System.out.println()` e `System.out.format()`

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Olá, Mundo!");
    }
}
```

---

### 🟢 Segunda Aula — Variáveis, Tipos e Primeiro JavaFX
- Tipos primitivos: `int`, `double`, `float`, `boolean`, `char`
- Tipo `String`
- Declaração e atribuição de variáveis
- Convenção de nomes (camelCase)
- Primeiro contato com JavaFX (`Utilizando_JavaFX`)

**Arquivos:** `MinhaSegundaAula.java`, `Utilizando_JavaFX/`

---

### 🟢 Terceira Aula — Tipos Primitivos e Swing
- Tipos primitivos em profundidade
- Conversão entre tipos (`casting`)
- Introdução ao Swing com `SomaSwing`
- Diferença entre `int`, `double` e `float`

**Arquivos:** `TipoPrimitivos.java`, `TesteTipo.java`, `SomaSwing.java`

---

### 🟢 Quarta Aula — Operadores
- Operadores aritméticos: `+`, `-`, `*`, `/`, `%`
- Divisão inteira e resto (`DivisaoResto`)
- Operadores relacionais: `==`, `!=`, `>`, `<`, `>=`, `<=`
- Operadores lógicos: `&&`, `||`, `!`

```java
int a = 10, b = 3;
System.out.println(a / b);  // divisão inteira → 3
System.out.println(a % b);  // resto           → 1
```

**Arquivos:** `DivisaoResto.java`, `OperadoresAriitmeticos.java`, `OperadorLogicoRelacionais.java`

---

### 🟢 Quinta Aula — Estruturas Condicionais + JavaFX
- `if` / `else if` / `else`
- Condições compostas com `&&` e `||`
- JavaFX com `GridPane`, `Label`, `TextField`, `Button`
- `ImageView` para exibir imagens conforme o resultado
- Tratamento de erros com `try/catch` (`NumberFormatException`)
- `Double.parseDouble()` para converter texto em número

```java
if (idade < 16) {
    resultado = "Não pode votar";
} else if (idade < 18) {
    resultado = "Voto opcional";
} else if (idade <= 70) {
    resultado = "Voto obrigatório";
} else {
    resultado = "Voto opcional";
}
```

**Projetos:**
- 🗳️ **Eleicao.java** — informa situação eleitoral pelo ano de nascimento
- 🔢 **ParImpar.java** — verifica se o número é par ou ímpar
- 📖 **EstruturaCodicionais.java** — exercícios de condicionais

**Imagens usadas:** `testlula.jpg`, `testlula02.jpg`, `testebolsonaro.jpg`, `testbolsonaro02jpg.jpg`

---

### 🟢 Sexta Aula — Estruturas de Repetição
- `for` — quando se sabe o número de repetições
- `while` — enquanto a condição for verdadeira
- `do/while` — executa ao menos uma vez antes de verificar
- `for` aninhado (laço dentro de laço)
- Cálculo de fatorial com acumulador

```java
// for
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}

// while
int i = 1;
while (i <= 5) {
    System.out.println(i);
    i++;
}

// do/while — executa pelo menos uma vez
int i = 1;
do {
    System.out.println(i);
    i++;
} while (i <= 5);

// Fatorial com for
int calculo = 1;
for (int i = 1; i <= n; i++) {
    calculo *= i;
}
// 5! = 120
```

**Arquivos:** `EstruturaRepeticao.java`, `RepeticaoFor.java`, `Numeros.java`, `SistemaFatorial.java`

---

### 🟢 Oitava Aula — Vetores (Arrays)
- Declaração e inicialização de vetores
- Acesso por índice
- Percorrer vetores com `for`
- Vetores de `String` (ex: meses do ano)
- Propriedade `.length`

```java
// Vetor de meses
String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril",
                  "Maio", "Junho", "Julho", "Agosto",
                  "Setembro", "Outubro", "Novembro", "Dezembro"};

// Percorrer com for
for (int i = 0; i < meses.length; i++) {
    System.out.println(meses[i]);
}
```

**Arquivos:** `VetoresInical.java`, `VetorFor.java`, `PercorrerMes.java`

---

### 🟢 Nona Aula — Métodos e Funções
- Criação de métodos `static`
- Parâmetros e retorno de valores
- Reutilização de código com métodos
- Separação de responsabilidades

```java
// Método com retorno
public static int somar(int a, int b) {
    return a + b;
}

// Chamando o método
int resultado = somar(5, 3); // resultado = 8
```

**Arquivos:** `MetodoInicial.java`, `Operacoes.java`, `TesteFunc.java`

---

## 🛠️ Projetos Desenvolvidos no Curso

### 🗳️ Sistema de Eleição
> `Quinta_Aula/Eleicao.java`

Usuário digita o ano de nascimento e o sistema informa a situação eleitoral com imagem correspondente.

| Situação | Resultado |
|---|---|
| Menos de 16 anos | Não pode votar |
| 16 a 17 anos | Voto opcional |
| 18 a 70 anos | Voto obrigatório |
| Acima de 70 anos | Voto opcional |

**Conceitos:** `if/else`, `ImageView`, `GridPane`, `try/catch`, `Double.parseDouble()`

---

### 🔢 Par ou Ímpar
> `Quinta_Aula/ParImpar.java`

Usuário digita um número e o sistema informa se é par ou ímpar.

**Conceitos:** operador `%`, `if/else`, `TextField`, `Button`, `Label`

---

### ➗ Divisão e Resto
> `Qaurta_Aula/DivisaoResto.java`

Usuário digita numerador e denominador; o sistema calcula a divisão e o resto.

**Conceitos:** operadores `/` e `%`, `GridPane`, `try/catch`

---

### ✖️ Fatorial
> `Sexta_Aula/SistemaFatorial.java`

Usuário digita um número inteiro e o sistema calcula o fatorial.

**Conceitos:** `for`, variável acumuladora, `Scanner`

---

### 📅 Percorrer Meses
> `OitavaAula/PercorrerMes.java`

Exibe os meses do ano percorrendo um vetor com `for`.

**Conceitos:** vetores `String[]`, `.length`, `for`

---

## ⚙️ Como Executar

### Pré-requisitos
- [JDK 8](https://www.oracle.com/java/technologies/java8-archive-downloads.html)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/)

> ⚠️ **Importante:** No Java 8 o JavaFX já vem incluído no JDK, não é necessário instalar separadamente.

### Executar
1. Clone o repositório
2. Abra no IntelliJ IDEA
3. Navegue até a classe desejada
4. Clique com botão direito → `Run`

---

## 📖 Referências

- [Curso em Vídeo — Java para Iniciantes](https://www.youtube.com/playlist?list=PLHz_AreHm4dkI2ZdjTwZA4mPMxWTfNSpR)
- [Documentação oficial do Java](https://docs.oracle.com/en/java/)
- [Documentação do JavaFX](https://openjfx.io/)

---

*Feito com ☕ e muito `System.out.println()`*
