# MatrizRaiz

Programa desenvolvido em Java que lê os valores de uma matriz `6x2`, calcula o produto dos elementos de cada linha e apresenta a raiz quadrada desse produto.

## Descrição

O programa solicita ao usuário valores inteiros para preencher uma matriz bidimensional chamada `G`, composta por 6 linhas e 2 colunas.

Após preencher cada linha, o programa:

1. Multiplica os dois elementos da linha.
2. Calcula a raiz quadrada do produto utilizando `Math.sqrt()`.
3. Exibe o resultado no console.

## Tecnologias utilizadas

- **Java**
- `BufferedReader` e `InputStreamReader`: leitura de dados pelo console.
- `Math.sqrt()`: cálculo da raiz quadrada.

## Como executar

**1.** Certifique-se de ter o JDK instalado.

**2.** Abra o terminal na pasta onde está o arquivo `MatrizRaiz.java`.

**3.** Compile o programa:

```bash
javac MatrizRaiz.java
```

**4.** Execute:

```bash
java MatrizRaiz
```

## Exemplo de uso

**Entrada:**

```text
Entre com o valor de cada celula[0][0]:
4
Entre com o valor de cada celula[0][1]:
9
```

**Saída:**

```text
Linha 0: 6.0
```

Outro exemplo:

```text
G[1][0] = 2
G[1][1] = 8

Linha 1: 4.0
```

## Tratamento de erros

O programa utiliza um bloco `try-catch` para capturar possíveis exceções durante a leitura dos dados.

Caso ocorra uma falha na leitura ou seja informado um valor que não possa ser convertido para inteiro, será exibida a mensagem:

```text
Ocorreu um erro durante a leitura!
```

## Observação

Se o produto dos dois elementos de uma linha for negativo, o método `Math.sqrt()` retornará `NaN` (*Not a Number*), pois não existe raiz quadrada real de um número negativo.

---

**Autor:** Gsilva-andre
