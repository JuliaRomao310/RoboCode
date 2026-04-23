# 🤖 Template Robocode Tank Royale - Java

## link deste repositório: https://github.com/mmamorim/robocode-template


Este é o repositório base para a criação do seu robô. Siga as instruções abaixo para desenvolver, compilar e enviar seu robô para a arena de batalha.

## 📁 Estrutura do Projeto

- `MeuRobo.java`: Onde você escreverá a lógica da sua IA.
- `MeuRobo.json`: Arquivo de configuração (Nome, Autor, Descrição).
- `lib/`: Contém a biblioteca necessária para o robô funcionar.
- `run.cmd`: Script para execução no **Windows** (alunos).
- `run.sh`: Script para execução no **Linux** (professor).

---

## 🚀 Passo a Passo para o Aluno

### 1. Criar seu Repositório
1. Clique no botão **"Use this template"** aqui no GitHub.
2. Dê um nome ao seu repositório e clone-o em sua máquina local.

### 2. Configurar o Robô
Abra o arquivo `MeuRobo.json` e edite os seguintes campos:
- `"name"`: O nome que seu robô terá na arena.
- `"authors"`: Seu nome (ou da dupla).
- `"description"`: Uma breve frase sobre sua estratégia.

### 3. Desenvolver a IA
Edite o arquivo `MeuRobo.java`. Você pode alterar o comportamento dentro do método `run()` e criar novos eventos como o `onScannedBot`.

### 4. Compilar (IMPORTANTE)
Como o professor utilizará o código compilado, você deve gerar o arquivo `.class` antes de enviar. No terminal (dentro da pasta do projeto), execute:

```cmd
javac -cp "lib/*" MeuRobo.java
```

### 5. Enviar para o GitHub
Após compilar, faça o commit e o push dos arquivos. Certifique-se de que o arquivo `MeuRobo.class` foi enviado!

```bash
git add .
git commit -m "Meu robô está pronto para a batalha"
git push
```

---

## ⚠️ Regras de Ouro
1. **Case Sensitivity:** Se você renomear sua classe para `Exterminador`, o arquivo deve ser `Exterminador.java`, e os scripts `run.sh` e `run.cmd` devem ser atualizados para chamar `Exterminador`. O Linux do professor diferencia maiúsculas de minúsculas!
2. **Pasta lib:** Não apague o conteúdo da pasta `lib`, ele é essencial para a compilação.
3. **Loop Principal:** Garanta que seu código dentro de `run()` esteja dentro de um `while (isRunning())` para que ele não pare de funcionar após o primeiro movimento.

---
祝 (Boa sorte) e que vença o melhor código!
