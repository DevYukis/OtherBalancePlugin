# 🛠️ Guia de Build - Gradle

## 📋 Pré-requisitos

- **Java 7 ou superior** instalado
- **Gradle 7.6** (incluído no projeto via wrapper)
- **Conexão com internet** (primeira vez, para baixar dependências)

## 🚀 Comandos de Build

### Windows (PowerShell/CMD)

#### 1. Limpar e Compilar
```powershell
.\gradlew clean build
```

#### 2. Compilar apenas
```powershell
.\gradlew build
```

#### 3. Criar JAR com dependências (Shadow JAR)
```powershell
.\gradlew shadowJar
```

#### 4. Limpar tudo (incluindo cache)
```powershell
.\gradlew cleanAll
```

#### 5. Ver informações do build
```powershell
.\gradlew buildInfo
```

#### 6. Compilar e copiar para servidor de teste
```powershell
.\gradlew shadowJar copyToServer
```

### Linux/Mac

```bash
./gradlew clean build
./gradlew shadowJar
./gradlew cleanAll
```

## 📦 Arquivos Gerados

Após o build, os arquivos serão gerados em:

```
build/
├── libs/
│   ├── OtherBalances-1.0.0.jar           # JAR normal
│   └── OtherBalances-1.0.0-all.jar       # JAR com dependências (Shadow)
└── classes/
    └── java/
        └── main/
            └── [arquivos compilados]
```

**Para usar no servidor**: Copie o arquivo `OtherBalances-1.0.0.jar` ou `OtherBalances-1.0.0-all.jar` para a pasta `plugins/` do seu servidor.

## 🔧 Tarefas Disponíveis

| Comando | Descrição |
|---------|-----------|
| `gradlew tasks` | Lista todas as tarefas disponíveis |
| `gradlew clean` | Limpa arquivos de build |
| `gradlew build` | Compila e cria o JAR |
| `gradlew jar` | Cria apenas o JAR (sem testes) |
| `gradlew shadowJar` | Cria JAR com dependências incluídas |
| `gradlew cleanAll` | Limpa build e target (Maven legacy) |
| `gradlew buildInfo` | Mostra informações do projeto |
| `gradlew copyToServer` | Copia JAR para pasta server/plugins |
| `gradlew --refresh-dependencies` | Atualiza dependências |

## 📝 Estrutura do Projeto Gradle

```
minecraft-plugin/
├── build.gradle              # Configuração principal do build
├── settings.gradle           # Configurações do projeto
├── gradle.properties         # Propriedades do Gradle
├── gradlew.bat              # Wrapper para Windows
├── gradlew                  # Wrapper para Linux/Mac
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── src/
│   ├── main/
│   │   ├── java/           # Código fonte Java
│   │   └── resources/      # Arquivos de recursos
│   └── test/               # Testes (se houver)
└── build/                   # Arquivos gerados (git ignore)
```

## 🎯 Workflow Recomendado

### Desenvolvimento Normal

```powershell
# 1. Fazer alterações no código
# 2. Compilar e testar
.\gradlew clean build

# 3. Se tudo OK, criar o JAR final
.\gradlew shadowJar

# 4. Copiar para o servidor
Copy-Item "build\libs\OtherBalances-1.0.0.jar" -Destination "C:\Servidor\plugins\"
```

### Build Rápido (sem limpar)

```powershell
.\gradlew build
```

### Build Completo (limpar + compilar)

```powershell
.\gradlew clean build
```

## 🐛 Troubleshooting

### Problema: Gradle não encontrado

**Solução**: Use o wrapper incluído:
```powershell
.\gradlew --version
```

### Problema: Erro de permissão (Linux/Mac)

**Solução**: Dar permissão de execução:
```bash
chmod +x gradlew
```

### Problema: Dependências não baixam

**Solução**: Forçar atualização:
```powershell
.\gradlew build --refresh-dependencies
```

### Problema: Build muito lento

**Solução 1**: Ativar daemon (já ativado em gradle.properties)

**Solução 2**: Aumentar memória em `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m
```

### Problema: Java version incorreto

**Solução**: Verificar JAVA_HOME:
```powershell
# Windows
echo $env:JAVA_HOME

# Definir temporariamente
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.7.0"
```

## ⚙️ Configurações Avançadas

### Mudar Versão do Plugin

Edite `build.gradle`:
```gradle
version = '2.0.0'
```

### Adicionar Dependências

Edite `build.gradle`:
```gradle
dependencies {
    compileOnly 'org.bukkit:bukkit:1.7.10-R0.1-SNAPSHOT'
    
    // Adicionar nova dependência
    implementation 'com.google.code.gson:gson:2.8.9'
}
```

### Configurar Servidor de Teste

1. Crie a pasta `server/plugins/` na raiz do projeto
2. Use o comando:
```powershell
.\gradlew shadowJar copyToServer
```

### Shadow JAR - Incluir Bibliotecas

Se você usar bibliotecas externas, elas serão incluídas no JAR:

```gradle
dependencies {
    implementation 'com.google.code.gson:gson:2.8.9'
}
```

E relocar para evitar conflitos:

```gradle
shadowJar {
    relocate 'com.google.gson', 'com.exemplo.plugin.libs.gson'
}
```

## 📊 Comparação Maven vs Gradle

| Aspecto | Maven | Gradle |
|---------|-------|--------|
| **Arquivo Config** | pom.xml | build.gradle |
| **Formato** | XML | Groovy/Kotlin |
| **Velocidade** | Mais lento | Mais rápido |
| **Cache** | Limitado | Avançado |
| **Build Incremental** | Não | Sim |
| **Flexibilidade** | Menor | Maior |

## 🎓 Comandos Úteis

```powershell
# Ver todas as dependências
.\gradlew dependencies

# Ver tarefas disponíveis
.\gradlew tasks

# Build com logs detalhados
.\gradlew build --info

# Build com debug
.\gradlew build --debug

# Ver propriedades do projeto
.\gradlew properties

# Gerar wrapper atualizado
.\gradlew wrapper --gradle-version 7.6
```

## 📦 Publicar/Distribuir

### Criar Release

```powershell
# 1. Mudar versão em build.gradle
# version = '1.0.0'

# 2. Build completo
.\gradlew clean build shadowJar

# 3. Arquivos finais estão em build/libs/
```

### Estrutura de Release

```
OtherBalances-v1.0.0/
├── OtherBalances-1.0.0.jar        # Plugin
├── README.md                      # Documentação
├── QUICK-START.md                 # Guia rápido
├── VISUAL-GUIDE.md                # Guia visual
└── config-examples.yml            # Exemplos
```

## 🔄 Migração Maven → Gradle

Ambos os sistemas podem coexistir:

- `pom.xml` - Para quem usa Maven
- `build.gradle` - Para quem usa Gradle

**Você pode manter os dois** ou deletar `pom.xml` se só usar Gradle.

## 💡 Dicas

1. **Use o Wrapper**: Sempre use `.\gradlew` em vez de `gradle` global
2. **Cache**: O Gradle cacheia muito, buildar pela segunda vez é muito mais rápido
3. **Incremental**: Gradle só recompila o que mudou
4. **Paralelo**: Gradle compila múltiplos módulos em paralelo (se houver)
5. **Daemon**: O daemon do Gradle acelera muito os builds subsequentes

---

**🎉 Pronto para Build!** Use `.\gradlew build` para começar!
