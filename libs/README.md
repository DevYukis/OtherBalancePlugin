# Pasta de Bibliotecas

## 📦 Como adicionar o Bukkit/Spigot JAR

Para compilar o plugin, você precisa do arquivo JAR do Bukkit ou Spigot 1.7.10.

### Opção 1: Baixar Manualmente

1. Baixe o Bukkit/Spigot 1.7.10 de um destes locais:
   - [GetBukkit](https://getbukkit.org/download/craftbukkit)
   - [Spigot BuildTools](https://hub.spigotmc.org/jenkins/job/BuildTools/)
   - [MC Archive](https://mcarchive.net/)

2. Copie o arquivo JAR para esta pasta (`libs/`)
   - Exemplo: `libs/bukkit-1.7.10.jar`
   - Ou: `libs/spigot-1.7.10.jar`

3. Execute o build:
   ```powershell
   .\gradlew clean build
   ```

### Opção 2: Compilar com Maven (mantém pom.xml)

Se você tem o `pom.xml`, pode usar Maven:
```powershell
mvn clean package
```

O Maven baixará automaticamente as dependências dos repositórios configurados.

### Arquivos Esperados

Coloque nesta pasta:
- `bukkit-1.7.10.jar` (ou)
- `spigot-1.7.10.jar` (ou)
- `craftbukkit-1.7.10.jar`

### Nota

- Estes JARs são necessários apenas para **compilação**
- Não serão incluídos no plugin final (são `compileOnly`)
- No servidor, você já terá o Bukkit/Spigot instalado
