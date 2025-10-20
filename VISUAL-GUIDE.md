# 🎨 Guia Visual - Sistema de Ajuda OtherCoins

## Menu de Ajuda Principal (/othercoins)

### Para Jogadores Normais:

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
         ⛃ OTHERCOINS - Sistema de Moedas ⛃
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

  ► Comandos de Saldo:
    /otbal list - Lista todas as moedas disponíveis
    /otbal <moeda> - Verifica seu saldo
    /otbal <moeda> <player> - Ver saldo de outro jogador

  ► Comandos de Transferência:
    /otpay <moeda> <player> <quantia> - Transferir moeda
    Exemplo: /otpay coins Steve 100

  ► Informações:
    /othercoins info - Informações do plugin

  » Aliases: /ot, /otc, /ocoins
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

### Para Administradores (/othercoins):

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
       ⚡ OTHERCOINS ADMIN - Menu Completo ⚡
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

  ♦ COMANDOS DE JOGADOR:

    /otbal list
      ↳ Lista todas as moedas disponíveis

    /otbal <moeda> [player]
      ↳ Ver saldo de uma moeda
      ↳ Exemplo: /otbal coins Steve

    /otpay <moeda> <player> <quantia>
      ↳ Transferir moeda para outro jogador
      ↳ Exemplo: /otpay cash Alex 50

  ♦ COMANDOS DE ADMINISTRAÇÃO:

    /otadd <moeda> <player> <quantia>
      ↳ Adiciona moeda para um jogador
      ↳ Exemplo: /otadd coins Steve 1000

    /otremove <moeda> <player> <quantia>
      ↳ Remove moeda de um jogador
      ↳ Exemplo: /otremove cash Steve 50

    /otset <moeda> <player> <quantia>
      ↳ Define o saldo de um jogador
      ↳ Exemplo: /otset coins Steve 5000

  ♦ COMANDOS DE GERENCIAMENTO:

    /othercoins reload
      ↳ Recarrega as configurações do plugin

    /othercoins save
      ↳ Salva todos os dados manualmente

    /othercoins debug
      ↳ Ativa/desativa modo debug

    /othercoins info
      ↳ Mostra informações do plugin

  » Aliases: /ot, /otc, /ocoins, /otherbalances
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## Menu de Informações (/othercoins info)

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    ⛃ OTHERCOINS - Informações ⛃
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

  ► Versão: 1.0.0
  ► Autor: Seu Nome
  ► Minecraft: 1.7.10

  Estatísticas:
    ● Moedas Configuradas: 3
    ● Moedas Ativas: 2
    ● Modo Debug: Desativado

  Moedas Carregadas:
    ✔ Coins (coins) 💰
    ✔ Cash (cash) 💎
    ✘ Tokens (tokens) 🎫

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## Lista de Moedas (/otbal list)

```
━━━━━━━━━⛃ Suas Moedas ━━━━━━━━━

  ● Coins (coins) » 💰1,000.00
  ● Cash Premium (cash) » 💎50
  ● Tokens (tokens) » 🎫10

━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## Mensagens do Sistema

### ✅ Sucesso

```
[OtherCoins] ✔ Configurações recarregadas com sucesso!
[OtherCoins] ✔ Dados salvos com sucesso!
[OtherCoins] Modo debug ATIVADO
[OtherCoins] Você tem 💰1,000.00 Coins.
[OtherCoins] Você enviou 💰100.00 Coins para Steve!
```

### ❌ Erro

```
[OtherCoins] ✘ Você não tem Coins suficiente!
[OtherCoins] ✘ Jogador não encontrado!
[OtherCoins] ✘ Quantia inválida!
[OtherCoins] ✘ Moeda 'xyz' não encontrada!
```

## Códigos de Cor

O plugin usa as seguintes cores:

- 🟡 **Amarelo (&e)** - Comandos e valores
- 🟢 **Verde (&a)** - Sucesso e confirmações
- 🔴 **Vermelho (&c)** - Erros e avisos
- 🟠 **Laranja (&6)** - Títulos e destaques
- ⚪ **Branco (&f)** - Texto normal
- ⚫ **Cinza (&7, &8)** - Detalhes e separadores
- 🟣 **Roxo (&d, &5)** - Comandos de gerenciamento

## Símbolos Especiais

O menu usa símbolos Unicode:

- **⛃** - Logo do OtherCoins
- **⚡** - Admin/Poder
- **♦** - Categorias
- **►** - Setas
- **↳** - Subcategorias
- **●** - Itens de lista
- **✔** - Ativo/Sucesso
- **✘** - Desativado/Erro
- **━** - Linhas decorativas

## Personalização

Você pode personalizar as cores editando os códigos `&` nos arquivos:
- `OtherCoinsCommand.java` - Menu de ajuda
- `config.yml` - Mensagens do sistema

### Exemplo:
```java
c("&6&lOTHERCOINS")  // Laranja + Negrito
c("&a✔ Sucesso")     // Verde + Checkmark
c("&c✘ Erro")        // Vermelho + X
```

## Logs no Console

### Inicialização:
```
[OtherBalances] =================================
[OtherBalances]    OtherBalances v1.0.0 ATIVO
[OtherBalances]   Moedas: 3
[OtherBalances]   Use: /othercoins help
[OtherBalances] =================================
```

### Com Debug Ativo:
```
[OtherBalances] [INFO] [STARTUP] Iniciando OtherBalances v1.0.0...
[OtherBalances] [INFO] [CONFIG] Arquivo de configuração carregado
[OtherBalances] [DEBUG] [CURRENCY] Moeda carregada: Coins (coins) | Símbolo: 💰 | Inicial: 100.0 | Status: Ativa
[OtherBalances] [DEBUG] [COMMANDS] Registrado: /otbal
[OtherBalances] [INFO] [AUTO_SAVE] Salvamento automático configurado: 300 segundos (5 minutos)
```

### Transações:
```
[OtherBalances] [TRANSACTION] PAY | Player: Steve | Currency: coins | Amount: 100.00 | Target: Alex
[OtherBalances] [INFO] [TRANSACTION] Iniciando transferência: Steve -> Alex | 100.0 coins
[OtherBalances] [VALIDATION] Type: BALANCE_CHECK | Status: SUCCESS | Details: Steve tem 500.0 de coins
```

---

**💡 Dica:** Use `/othercoins` sem argumentos para ver o menu de ajuda completo no jogo!
