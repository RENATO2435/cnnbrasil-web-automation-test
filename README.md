
# cnnbrasil-ui-automation

Automação web para o portal da CNN Brasil.

## Tecnologias

- Java 21
- Gradle 8+
- JUnit 5
- Selenium Webdriver 4+

## Como rodar
```bash
# (opcional) gerar o wrapper uma vez
gradle wrapper

# rodar testes (Chrome por padrão)
./gradlew test

# alterar navegador
./gradlew test -Dbrowser=firefox

# headless
./gradlew test -Dheadless=true
```

## Configuração
Edite `src/test/resources/config/default.properties`:
```properties
baseUrl=https://www.cnnbrasil.com.br/
browser=chrome
headless=false
timeout=10
```

Ou crie perfis por ambiente:
- `src/test/resources/config/dev.properties`
- `src/test/resources/config/homolog.properties`

Selecione o perfil com `-Denv=dev`.

## Organização
- `src/main/java/br/com/cnnbrasil/config` — Configurações (Owner)
- `src/main/java/br/com/cnnbrasil/drivers` — Fábrica do WebDriver
- `src/main/java/br/com/cnnbrasil/support` — Utilitários (esperas, screenshots, etc.)
- `src/main/java/br/com/cnnbrasil/pages` — Page Objects
- `src/main/java/br/com/cnnbrasil/tests` — Test cases (JUnit 5)
- `src/main/java/br/com/cnnbrasil/hooks` — Hooks de teste (BeforeAll/AfterAll, etc.)

# Estratégia de Testes – Portal CNN Brasil

Este documento descreve a estratégia de testes adotada para automação de cenários funcionais no portal CNN Brasil, incluindo tipos de testes, cobertura, ferramentas, métricas e cenários já implementados.

---

## 📌 1. Estratégia de Testes

### **Tipos de Testes**
- **Testes Funcionais:** Validar elementos e interações principais (menus, botões, modais, navegação).
- **Testes de Integração:** Garantir que páginas internas carreguem corretamente após interações.
- **Testes de Usabilidade (básicos):** Verificar se as interações são intuitivas e livres de erros.
- **Testes de Desempenho:** Monitorar tempos de carregamento.

---

### **Cobertura de Testes**
- Mapeamento de elementos críticos: menus, seções, carrosséis, modais.
- Cenários cobrindo:
    - Fluxos simples (carregamento da home)
    - Fluxos intermediários (acesso a conteúdos multimídia)
    - Fluxos encadeados (busca + paginação + abertura de matéria)
- Reutilização de mapeamentos e Page Objects para facilitar manutenção.

---

### **Ferramentas e Tecnologias**
| Ferramenta/Tech       | Função                                                    |
|-----------------------|-----------------------------------------------------------|
| **Selenium WebDriver** | Automação de interação com navegador                   |
| **JUnit 5**           | Estrutura de testes unitários e funcionais                 |
| **AssertJ**           | Assertivas fluentes                                        |
| **Java 17**           | Linguagem base                                             |
| **Gradle**            | Gerenciamento de dependências                              | 

**Justificativa:**  
Essas ferramentas oferecem testes modulares, de fácil manutenção, e integração direta com pipelines CI/CD.

---

### **Métricas e Relatórios**
- **Taxa de sucesso dos testes (%)**
- **Tempo médio de execução**
- **Número de falhas por funcionalidade**
- **Histórico de falhas reincidentes**

Relatórios gerados via build > test-results, com logs claros para depuração.

---

## 📌 2. Plano de Testes e Cenários

### **Cenário 1 – Validação da Home**
**Objetivo:** Garantir que a página inicial carrega e exibe os elementos principais.

**Fluxo:**
1. Acessar a **home** do portal.
2. Validar presença do **header principal** (logo, menu, lupa, link "Ao vivo").
3. Validar presença do **carrossel de destaques**.
4. Validar seções principais (Últimas notícias, etc.).

**Resultado Esperado:**  
Todos os elementos são exibidos corretamente.

---

### **Cenário 2 – Acessar Ao Vivo e Abrir Short**
**Objetivo:** Validar acesso à página "Ao Vivo", abertura de vídeo na seção Shorts e exibição do modal.

**Fluxo Atual Implementado:**
1. Na Home, clicar no link **Ao vivo** (header principal).
2. Já na página `/ao-vivo`, rolar até encontrar a seção **Shorts**.
3. Clicar em um dos vídeos dessa seção.
4. Validar que o modal de vídeo abriu.

**Resultado Esperado:**  
Modal de vídeo aberto e player carregado.

> **Possível Bug:**  
> O menu “Ao vivo” leva diretamente para a página interna com conteúdos; não existe um “menu superior da página interna” para selecionar “Esportes”.

---

### **Cenário 3 – Busca e Paginação**
**Objetivo:** Validar busca, navegação na paginação e abertura de matéria.

**Fluxo:**
1. Na Home, clicar no **ícone de lupa**.
2. Pesquisar por **"avião"**.
3. Na página de resultados, ir para **página 2**.
4. Selecionar a **terceira matéria** da lista.
5. Validar que a página da matéria abriu corretamente.

**Resultado Esperado:**  
Página 2 carregada e link da terceira matéria leva para conteúdo com título e corpo visíveis.

---



