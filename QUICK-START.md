# 🚀 Guia Rápido - OtherBalances

## Primeiros Passos

### 1. Instalação
```bash
1. Coloque o arquivo .jar na pasta plugins/
2. Reinicie o servidor
3. Os arquivos serão gerados automaticamente
```

### 2. Arquivos Criados
```
plugins/OtherBalances/
├── config.yml    # Configurações das moedas
└── data.yml      # Dados dos jogadores (gerado automaticamente)
```

## ⚡ Configuração Rápida

### Configurar Moedas Básicas

Edite `plugins/OtherBalances/config.yml`:

```yaml
currencies:
  # Moeda comum (renomeável)
  coins:
    enabled: true
    display-name: "Coins"      # ← Mude aqui para renomear
    symbol: "💰"               # ← Mude o símbolo
    starting-balance: 100       # ← Saldo inicial
    decimal-places: 2           # ← 2 = com centavos, 0 = sem centavos
    database:
      type: "yaml"
```

### Adicionar Nova Moeda

Copie e cole este bloco no config.yml:

```yaml
  minhamoeda:                   # ← Nome usado nos comandos (sem espaços)
    enabled: true
    display-name: "Minha Moeda" # ← Nome exibido no jogo
    symbol: "💎"                # ← Símbolo
    starting-balance: 0
    decimal-places: 0
    database:
      type: "yaml"
```

### Recarregar Configuração
```
/otherbalances reload
```

## 💡 Comandos Essenciais

### Para Jogadores
```
/currency list              → Ver todas as moedas
/currency coins             → Ver seu saldo de coins
/pay coins Steve 100        → Enviar 100 coins para Steve
```

### Para Admins
```
/addcurrency coins Steve 1000     → Dar 1000 coins
/setcurrency cash Steve 500       → Definir saldo para 500 cash
/removecurrency coins Steve 50    → Remover 50 coins
```

## 🎯 Exemplos Práticos

### Exemplo 1: Renomear "Coins" para "Dinheiro"

```yaml
currencies:
  coins:  # ← Mantenha "coins" aqui (é o ID)
    enabled: true
    display-name: "Dinheiro"  # ← Mude só aqui
    symbol: "💵"
    starting-balance: 1000
    decimal-places: 2
    database:
      type: "yaml"
```

Agora os jogadores verão "Dinheiro" no jogo!

### Exemplo 2: Adicionar Moeda Premium

Adicione ao config.yml:

```yaml
  cash:
    enabled: true
    display-name: "Cash Premium"
    symbol: "💎"
    starting-balance: 0        # ← Premium começa com 0
    decimal-places: 0
    database:
      type: "yaml"
```

Comandos funcionarão assim:
```
/currency cash              → Ver cash
/pay cash Steve 10          → Enviar 10 cash
/addcurrency cash Steve 50  → (Admin) Dar 50 cash
```

### Exemplo 3: Servidor RPG com 3 Moedas

```yaml
currencies:
  gold:
    enabled: true
    display-name: "Ouro"
    symbol: "🟡"
    starting-balance: 0
    decimal-places: 0
    database:
      type: "yaml"
  
  silver:
    enabled: true
    display-name: "Prata"
    symbol: "⚪"
    starting-balance: 10
    decimal-places: 0
    database:
      type: "yaml"
  
  copper:
    enabled: true
    display-name: "Cobre"
    symbol: "🟫"
    starting-balance: 100
    decimal-places: 0
    database:
      type: "yaml"
```

Uso:
```
/currency gold              → Ver ouro
/currency silver Steve      → Ver prata do Steve
/pay copper Alex 50         → Enviar 50 cobre para Alex
```

## ⚙️ Configurações Úteis

### Ativar Taxa em Transferências (5%)
```yaml
settings:
  enable-tax: true
  tax-percentage: 5
```

### Salvamento Automático
```yaml
settings:
  save-interval: 300  # 300 segundos = 5 minutos
```

## 🔒 Permissões Básicas

Para dar permissões de admin:
```yaml
# No seu plugin de permissões (ex: PermissionsEx, LuckPerms)
otherbalances.admin  → Acesso completo
otherbalances.use    → Usar comandos básicos (já é padrão)
```

## 📊 Testando o Plugin

1. **Teste com você mesmo:**
```
/currency list
/currency coins
```

2. **Teste como admin:**
```
/addcurrency coins SeuNome 1000
/currency coins
```

3. **Teste transferência:**
```
/pay coins OutroJogador 50
```

## ❓ Problemas Comuns

### "Currency not found"
- Verifique se o ID está correto (ex: `coins`, não `Coins`)
- Use `/currency list` para ver IDs disponíveis

### Comandos não funcionam
- Verifique se está usando o ID correto da moeda
- Use `/otherbalances reload` após editar config.yml

### Mudanças não aparecem
- Sempre use `/otherbalances reload` após editar config.yml
- Verifique se o config.yml está com formatação correta (espaços)

## 🎓 Próximos Passos

1. ✅ Configure suas moedas básicas
2. ✅ Teste os comandos
3. ✅ Configure permissões
4. ✅ Personalize as mensagens
5. ✅ Configure salvamento automático
6. ✅ Integre com outros plugins (shops, quests, etc.)

## 💬 Dicas

- **IDs de moedas** devem ser em minúsculas e sem espaços
- **Display names** podem ter espaços e cores
- **Símbolos** podem ser emojis (💰, 💎, 🪙) ou texto
- Sempre faça **backup** antes de editar configs
- Use `/ob save` para forçar salvamento manual

---

**Precisa de ajuda?** Veja o README.md completo!
