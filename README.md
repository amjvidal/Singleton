# Configuração de Jogo — Padrão Singleton

Solução da questão **Configuração de Jogo** (Lista de Exercícios Avaliativa II — Padrões de Projetos Orientados a Objetos, IFPE Campus Belo Jardim).

## Como executar

```bash
javac -d out *.java
java -cp out Main
```

> Execute a partir da raiz do repositório, pois a classe `Configuracao` lê o arquivo `config.txt` pelo caminho relativo.

## Histórico de Prompts (IA) e Ajustes Realizados

### Etapa 1 — Estruturação da classe de modelo (`Configuracao`)
- **Prompt utilizado:**
  > *"Estou fazendo um exercício em Java usando o padrão Singleton para ler um arquivo de configuração de jogo no formato chave=valor e disponibilizar os campos individualmente para outros componentes. Não me dê o código pronto; me diga apenas o passo a passo de como estruturar a classe de modelo inicialmente."*
- **Ajuste realizado:** Adicionamos o arquivo `config.txt` com os dados do enunciado e criamos a classe `Configuracao` com um atributo privado para cada chave, *getters* públicos (sem *setters*, para que nenhum componente altere a configuração) e `toString()` para imprimir tudo de uma vez.
- **Commits correspondentes:**
  - `adiciona arquivo config.txt com os dados de configuracao do jogo`
  - `cria classe Configuracao com atributos privados, getters e toString`

### Etapa 2 — Aplicação do Singleton e leitura do arquivo
- **Prompt utilizado:**
  > *"Agora me dê o passo a passo (sem código pronto) de como transformar a classe Configuracao em um Singleton que lê o arquivo `config.txt` uma única vez na inicialização e preenche os atributos."*
- **O que a IA sugeriu vs. por que não serviu totalmente:**
  - A IA sugeriu separar chave e valor com `split("=")` e um `getInstance()` simples, que apenas verifica `if (instancia == null)` antes de criar o objeto.
  - **Por que o ajuste melhora a solução:**
    - O `split("=")` quebra valores que contêm `=`, como os campos em Base64 `WindowInfo` e `LVWindowInfo` (que terminam com `=`), e descarta campos vazios como `WorkingDirectory=`, que ficariam `null`. Trocamos por `split("=", 2)`, que divide apenas no primeiro `=`, e adicionamos `trim()` e o descarte de linhas em branco.
    - O `getInstance()` simples não é seguro em ambiente com várias *threads*: duas *threads* podem passar pelo `if` ao mesmo tempo e criar duas instâncias, lendo o arquivo duas vezes. Aplicamos **Double-Checked Locking** com o atributo `instancia` marcado como `volatile` e um bloco `synchronized`, garantindo uma única instância sem pagar o custo da sincronização em toda chamada.
    - Também extraímos a atribuição dos campos para o método `atribuirCampo(chave, valor)` e passamos a lançar `RuntimeException` com mensagem clara caso o arquivo não possa ser lido.
- **Commits correspondentes:**
  - `implementa padrao Singleton e leitura do arquivo no construtor`
  - `usa split('=', 2) para preservar valores Base64 e campos vazios`
  - `adiciona thread-safety com Double-Checked Locking no Singleton`

### Etapa 3 — Demonstração
- **Prompt utilizado:**
  > *"Me dê o passo a passo (sem código pronto) para criar uma classe Main que demonstre que o Singleton está funcionando corretamente: lendo o arquivo apenas uma vez, permitindo acesso a campos individuais e imprimindo toda a configuração."*
- **Ajuste realizado:** Além de `AppId`, `UserName` e `DLCName`, a `Main` também imprime `WorkingDirectory` entre aspas, para mostrar que o campo vazio é lido corretamente como `''` (e não como `null`).
- **Commit correspondente:** `classe Main para validar instancia unica e acesso aos dados`
