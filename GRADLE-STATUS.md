# ✅ Gradle Configurado!

## 📦 Status do Projeto

✅ Gradle 9.1.0 instalado  
✅ Gradle Wrapper 8.5 gerado  
✅ Build.gradle configurado  
✅ Estrutura do projeto pronta  

## ⚠️ Próximo Passo: Adicionar Bukkit JAR

Para compilar o plugin, você precisa adicionar o Bukkit/Spigot 1.7.10 JAR:

### 🔧 Opção 1: Usar Gradle (Recomendado depois de adicionar JAR)

1. Baixe o Bukkit 1.7.10 JAR
2. Coloque em `libs/bukkit-1.7.10.jar`
3. Execute:
```powershell
.\gradlew clean build
```

### 🔧 Opção 2: Usar Maven (Funciona Agora!)

O Maven está configurado e pode baixar dependências automaticamente:

```powershell
mvn clean package
```

**Arquivo gerado:** `target\minecraft-plugin-1.0-SNAPSHOT.jar`

## 📋 Comandos Gradle Disponíveis

| Comando | Descrição |
|---------|-----------|
| `.\gradlew build` | Compilar o projeto |
| `.\gradlew clean build` | Limpar e compilar |
| `.\gradlew shadowJar` | Criar JAR com dependências |
| `.\gradlew tasks` | Ver todas as tarefas |
| `.\gradlew --refresh-dependencies` | Atualizar dependências |

## 📋 Comandos Maven Disponíveis

| Comando | Descrição |
|---------|-----------|
| `mvn compile` | Compilar o projeto |
| `mvn clean package` | Limpar e criar JAR |
| `mvn clean install` | Instalar no repositório local |

## 🎯 Recomendação

**Use Maven por enquanto** até você adicionar o Bukkit JAR na pasta `libs/`:

```powershell
mvn clean package
```

O JAR será gerado em: `target\minecraft-plugin-1.0-SNAPSHOT.jar`

## 📝 Arquivos de Build

O projeto agora suporta **ambos** os sistemas:

- ✅ **build.gradle** - Para Gradle
- ✅ **pom.xml** - Para Maven
- ✅ **gradlew.bat** - Gradle Wrapper para Windows
- ✅ **gradle.properties** - Configurações do Gradle

## 🔗 Links Úteis

- [Baixar Bukkit 1.7.10](https://getbukkit.org/download/craftbukkit)
- [Gradle Docs](https://docs.gradle.org/)
- [BUILD-GUIDE.md](BUILD-GUIDE.md) - Guia completo de build

---

**Sucesso!** 🎉 O Gradle está configurado e pronto para uso!
