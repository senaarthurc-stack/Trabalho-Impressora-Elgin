# 🖨️ Integração Java com Impressora Elgin i9
Trabalho Elgin
---

## 📘 O que o programa faz

O programa foi desenvolvido em Java com o objetivo de realizar a comunicação com a impressora térmica Elgin i9. Através da biblioteca de comunicação da Elgin e de comandos ESC/POS, o sistema permite executar operações e testes relacionados ao funcionamento da impressora.

O sistema possui um login de acesso e um menu com funcionalidades que permitem testar a conexão, realizar impressões de texto, enviar comandos ESC/POS, verificar as portas de comunicação e executar diferentes operações disponibilizadas pela impressora.

---

## Como executar o programa

1. Baixe ou clone o repositório do GitHub.
2. Extraia os arquivos, caso tenha baixado o projeto em ZIP.
3. Abra o projeto no IntelliJ IDEA.
4. Verifique se o Java 17 está configurado.
5. Certifique-se de que os arquivos da biblioteca Elgin e as DLLs necessárias estejam presentes no projeto.
6. Conecte a impressora Elgin i9 ao computador via USB.
7. Abra o arquivo Main.java.
8. Clique em Run para executar o programa.
9. Realize o login utilizando as credenciais de teste e acesse o menu principal.

---

## Login de teste

Para acessar o sistema, utilize as credenciais de teste configuradas no programa:

* Usuário: teste
* Senha: 1234

Após inserir as credenciais corretamente, o programa permitirá o acesso ao menu principal, onde estarão disponíveis as funcionalidades de comunicação com a impressora Elgin i9.


---

## ⚙️ Instalação e Execução

### 🔽 1. Baixar o Projeto do GitHub
1. Acesse o repositório.
2. Clique no botão **Code**.
3. Selecione **Download ZIP**.
4. Aguarde o download.

### 📦 2. Extrair o Arquivo ZIP
1. Vá até o local onde o arquivo foi salvo.
2. Clique com o botão direito → **Extrair aqui** / **Extract All**.
3. Será criada uma nova pasta com os arquivos.

### 🧭 3. Importar no IntelliJ IDEA
1. Abra o **IntelliJ IDEA**.
2. Clique em **Open**.
3. Escolha a pasta extraída.
4. Aguarde o carregamento.
5. Caso apareça, clique em **Import Project** (Maven/Gradle).
6. Verifique o SDK em:
   - *File → Project Structure → Project SDK → Java 17*
7. Abra o arquivo `Main.java` e clique em ▶️ **Run**.

---

## Lista das opções de menu

   1  - Configurar Conexao
   2  - Abrir Conexao
   3  - Fechar Conexao
   4  - Imprimir Texto
   5  - Imprimir QRCODE
   6  - Imprimir Codigo de Barras
   7  - Imprimir XML SAT
   8  - Imprimir XML de cancelamento SAT
   9  - Abrir Gaveta
   10  - Sinal Sonoro
   11  - Avançar Papel
   0  - Sair

---

## Autores  

- Arthur Cunha de Sena
- Caio Xavier
- Gustavo Pereira

---

## Testes realizados

- Execução do programa no IntelliJ IDEA.
- Verificação do login e acesso ao menu.
- Testes de comunicação com a impressora Elgin i9.
- Testes das funcionalidades de impressão disponíveis.
