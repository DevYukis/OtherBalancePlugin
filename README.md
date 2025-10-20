# Minecraft Plugin

Este projeto é um plugin para Minecraft 1.7.10 utilizando Bukkit 1.7.R4. O plugin é projetado para ser fácil de usar e personalizável, permitindo que os jogadores tenham uma experiência única no jogo.

## Estrutura do Projeto

A estrutura do projeto é a seguinte:

```
# OtherBalances - Sistema de Múltiplas Moedas v1.0.0

[![Minecraft](https://img.shields.io/badge/Minecraft-1.7.10-green.svg)](https://www.minecraft.net/)
[![Java](https://img.shields.io/badge/Java-7-orange.svg)](https://www.java.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

Plugin completo para Minecraft 1.7.10 que permite criar e gerenciar múltiplas moedas personalizáveis no seu servidor com sistema avançado de logs e comandos administrativos.

**Desenvolvido por:** DevYuki

---

## ✨ Características Principais

### 💰 Sistema de Moedas
- ✅ **Múltiplas moedas** configuráveis via arquivo config.yml
- ✅ **Moeda padrão**: Coins (totalmente personalizável)
- ✅ **Moedas adicionais**: Cash, Tokens, Gems, ou qualquer outra
- ✅ **Símbolos personalizados** para cada moeda (Unicode suportado)
- ✅ **Casas decimais configuráveis** por moeda
- ✅ **Saldo inicial configurável** para novos jogadores
- ✅ **Ativar/desativar moedas** individualmente

### 🎮 Comandos para Jogadores
- `/otbal <moeda>` - Ver saldo próprio ou de outro jogador
- `/otbal list` - Listar todas as moedas disponíveis
- `/otpay <moeda> <jogador> <quantia>` - Transferir moeda
- `/ottop <moeda> [quantidade]` - Ranking de jogadores
- `/othercoins` - Menu de ajuda completo e colorido

### 🔧 Comandos Administrativos
- `/otadd <moeda> <jogador> <quantia>` - Adicionar moeda
- `/otremove <moeda> <jogador> <quantia>` - Remover moeda
- `/otset <moeda> <jogador> <quantia>` - Definir saldo
- `/otgive <moeda> <quantia>` - Distribuir para todos online
- `/otcurrency create/edit/delete/info/list` - Editor de moedas
- `/otdebug` - Informações detalhadas do sistema
- `/othercoins reload` - Recarregar configurações
- `/othercoins save` - Salvar dados manualmente

### � Sistema Avançado
- 🔐 **Permissões completas** para cada comando
- � **Sistema de logs** abrangente (transações, validações, erros)
- 💾 **Auto-save** configurável (padrão: 5 minutos)
- 🎨 **Interface colorida** com Unicode e formatação
- 🏆 **Sistema de ranking** por moeda
- 🔍 **Debug mode** para administradores
- ⚡ **Otimizado** para Minecraft 1.7.10

---

## 📦 Instalação

1. **Download**: Baixe o arquivo `OtherBalances-1.0.0.jar`
2. **Instalação**: Coloque na pasta `plugins/` do seu servidor
3. **Inicialização**: Reinicie o servidor ou use `/reload`
4. **Configuração**: Edite `plugins/OtherBalances/config.yml`
5. **Reload**: Use `/othercoins reload` para aplicar mudanças

---
4. Configure as moedas em `plugins/OtherBalances/config.yml`
5. Use `/otherbalances reload` para recarregar as configurações

## ⚙️ Configuração

### Adicionar uma nova moeda

Edite o arquivo `config.yml` e adicione uma nova moeda seguindo este padrão:

```yaml
currencies:
  # Nome da moeda (usado nos comandos)
  minhamoeda:
    enabled: true                    # Ativar/desativar a moeda
    display-name: "Minha Moeda"     # Nome exibido no jogo
    symbol: "🪙"                     # Símbolo da moeda
    starting-balance: 50            # Saldo inicial dos jogadores
    decimal-places: 2               # Casas decimais (0 para números inteiros)
    database:
      type: "yaml"                  # Tipo de banco de dados
```

### Renomear a moeda padrão (Coins)

Basta editar a seção `coins` no config.yml:

```yaml
currencies:
  coins:
    enabled: true
    display-name: "Seu Nome Aqui"  # Mude aqui
    symbol: "💰"                    # Mude o símbolo se quiser
    starting-balance: 100
    decimal-places: 2
    database:
      type: "yaml"
```

### Configurações Gerais

```yaml
settings:
  save-interval: 300        # Salvamento automático (segundos)
  enable-tax: false         # Ativar taxa em transferências
  tax-percentage: 5         # Porcentagem da taxa
```

## 🎮 Comandos

> 💡 **Nota**: Todos os comandos usam o prefixo "**ot**" para evitar conflitos com outros plugins!

### 📊 Comandos de Saldo

| Comando | Descrição | Exemplos |
|---------|-----------|----------|
| `/otbal <moeda>` | Ver seu saldo | `/otbal coins`, `/otbal cash` |
| `/otbal <moeda> <player>` | Ver saldo de outro jogador | `/otbal coins Steve` |
| `/otbal list` | Listar todas as moedas | `/otbal list` |

**Aliases:** `/otbalance`, `/otsaldo`, `/otmoney`

### 💸 Comandos de Transferência

| Comando | Descrição | Exemplos |
|---------|-----------|----------|
| `/otpay <moeda> <player> <quantia>` | Transferir moeda | `/otpay coins Steve 100` |

**Aliases:** `/otpagar`, `/otsend`, `/otenviar`

### 🔧 Comandos de Admin

| Comando | Descrição | Exemplos |
|---------|-----------|----------|
| `/otadd <moeda> <player> <quantia>` | Adicionar moeda | `/otadd coins Steve 1000` |
| `/otremove <moeda> <player> <quantia>` | Remover moeda | `/otremove cash Steve 50` |
| `/otset <moeda> <player> <quantia>` | Definir saldo | `/otset coins Steve 5000` |

**Aliases do otadd:** `/otaddcurrency`, `/otgive`, `/otdar`  
**Aliases do otremove:** `/otremovecurrency`, `/ottake`, `/ottirar`  
**Aliases do otset:** `/otsetcurrency`, `/otdefine`

### ⚙️ Comandos de Gerenciamento

| Comando | Descrição |
|---------|-----------|
| `/othercoins` | Menu de ajuda principal (colorido e elaborado) |
| `/othercoins help` | Ajuda detalhada |
| `/othercoins info` | Informações do plugin |
| `/othercoins reload` | Recarregar configurações |
| `/othercoins save` | Salvar dados manualmente |
| `/othercoins debug` | Ativar/desativar modo debug |

**Aliases:** `/ot`, `/otc`, `/ocoins`, `/otherbalances`

## 🔑 Permissões

| Permissão | Descrição | Padrão |
|-----------|-----------|--------|
| `otherbalances.use` | Usar comandos básicos | `true` |
| `otherbalances.currency` | Ver saldos | `true` |
| `otherbalances.pay` | Transferir moedas | `true` |
| `otherbalances.admin` | Acesso admin completo | `op` |
| `otherbalances.admin.add` | Adicionar moeda | `op` |
| `otherbalances.admin.remove` | Remover moeda | `op` |
| `otherbalances.admin.set` | Definir saldo | `op` |
| `otherbalances.reload` | Recarregar plugin | `op` |

## � Sistema de Logs

O plugin possui um **sistema de logs avançado** que registra todas as ações:

### 📁 Localização dos Logs
```
plugins/OtherBalances/logs/
└── 2025-10-20.log  (um arquivo por dia)
```

### 📝 Tipos de Logs

- **[INFO]** - Informações gerais (inicialização, carregamento)
- **[WARN]** - Avisos (configurações faltando)
- **[ERROR]** - Erros (falhas ao salvar/carregar)
- **[DEBUG]** - Logs detalhados (somente com modo debug ativo)
- **[TRANSACTION]** - Registro de todas as transações
- **[COMMAND]** - Comandos executados
- **[VALIDATION]** - Validações de permissões e saldos
- **[DATA_LOAD]** - Carregamento de dados
- **[DATA_SAVE]** - Salvamento de dados

### 🐛 Modo Debug

Ative o modo debug para ver logs detalhados:
```
/othercoins debug
```

Isso registrará:
- Todos os comandos executados
- Validações de moedas e jogadores
- Checks de saldo antes/depois de transações
- Processos internos do plugin

**Exemplo de log de transação:**
```
[2025-10-20 15:30:45] [TRANSACTION] PAY | Player: Steve | Currency: coins | Amount: 100.00 | Target: Alex
[2025-10-20 15:30:45] [INFO] [ADMIN] Steve pagou 100 coins para Alex
```

## �📝 Exemplos de Uso

### Exemplo 1: Servidor RPG com 3 moedas

```yaml
currencies:
  gold:
    enabled: true
    display-name: "Ouro"
    symbol: "🪙"
    starting-balance: 100
    decimal-places: 0
  
  silver:
    enabled: true
    display-name: "Prata"
    symbol: "⚪"
    starting-balance: 500
    decimal-places: 0
  
  gems:
    enabled: true
    display-name: "Gemas"
    symbol: "💎"
    starting-balance: 0
    decimal-places: 0
```

### Exemplo 2: Servidor com moeda comum e premium

```yaml
currencies:
  coins:
    enabled: true
    display-name: "Coins"
    symbol: "💰"
    starting-balance: 1000
    decimal-places: 2
  
  vipcoins:
    enabled: true
    display-name: "VIP Coins"
    symbol: "⭐"
    starting-balance: 0
    decimal-places: 0
```

## 🛠️ Desenvolvimento

### Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/exemplo/plugin/
│   │   ├── Main.java                      # Classe principal
│   │   ├── commands/                      # Comandos do plugin
│   │   │   ├── CurrencyCommand.java
│   │   │   ├── PayCommand.java
│   │   │   ├── AdminCurrencyCommand.java
│   │   │   └── OtherBalancesCommand.java
│   │   ├── currency/                      # Sistema de moedas
│   │   │   ├── Currency.java
│   │   │   └── CurrencyManager.java
│   │   ├── data/                          # Gerenciamento de dados
│   │   │   └── DataManager.java
│   │   └── utils/
│   │       └── ConfigManager.java
│   └── resources/
│       ├── config.yml                     # Configurações
│       └── plugin.yml                     # Metadados do plugin
```

### Compilar o Plugin

```bash
mvn clean package
```

O arquivo `.jar` será gerado em `target/minecraft-plugin-1.0-SNAPSHOT.jar`

### Arquivos Gerados

Após a primeira execução, o plugin criará:
```
plugins/OtherBalances/
├── config.yml          # Configurações das moedas
├── data.yml            # Dados dos jogadores
└── logs/
    └── YYYY-MM-DD.log  # Logs diários
```

## 🐛 Suporte

Se encontrar bugs ou tiver sugestões:
1. Verifique se suas configurações estão corretas
2. Veja os logs do servidor em `logs/latest.log`
3. Use `/otherbalances reload` após fazer alterações no config.yml

## 📄 Licença

Este projeto é fornecido como está, sem garantias.

## 🎉 Créditos

Desenvolvido para Minecraft 1.7.10 com Bukkit/Crucible
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── exemplo
│       │           └── plugin
│       │               ├── Main.java
│       │               ├── commands
│       │               │   └── ExampleCommand.java
│       │               ├── listeners
│       │               │   └── ExampleListener.java
│       │               └── utils
│       │                   └── ConfigManager.java
│       └── resources
│           ├── plugin.yml
│           └── config.yml
├── pom.xml
└── README.md
```

## Instalação

1. Certifique-se de ter o Bukkit 1.7.R4 instalado em seu servidor Minecraft.
2. Baixe o arquivo JAR do plugin.
3. Coloque o arquivo JAR na pasta `plugins` do seu servidor.
4. Reinicie o servidor.

## Uso

Após a instalação, o plugin estará ativo e pronto para uso. Você pode usar os comandos definidos no plugin para interagir com suas funcionalidades.

## Contribuição

Sinta-se à vontade para contribuir com melhorias ou correções. Para isso, faça um fork do repositório, faça suas alterações e envie um pull request.

## Licença

Este projeto está licenciado sob a MIT License. Veja o arquivo LICENSE para mais detalhes.