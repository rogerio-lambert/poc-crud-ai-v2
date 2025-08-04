# Configurando a variável de ambiente JAVA_HOME no IntelliJ IDEA

Este documento fornece instruções detalhadas sobre como configurar a variável de ambiente JAVA_HOME no IntelliJ IDEA, o que é essencial para executar comandos Gradle e outras ferramentas Java.

## O que é JAVA_HOME?

JAVA_HOME é uma variável de ambiente que aponta para o diretório de instalação do Java. Muitas ferramentas Java, incluindo Gradle, Maven e outras, usam esta variável para localizar o runtime Java.

## Sintomas de JAVA_HOME não configurado

Se você encontrar erros como:

```
JAVA_HOME is not set and no 'java' command could be found in your PATH.
```

Isso indica que a variável JAVA_HOME não está configurada corretamente.

## Configurando JAVA_HOME no IntelliJ IDEA

Existem várias maneiras de configurar o JAVA_HOME no IntelliJ IDEA:

### 1. Configuração a nível de projeto

Esta configuração afeta apenas o projeto atual:

1. Abra o IntelliJ IDEA e o projeto desejado
2. Vá para **File > Settings** (ou pressione `Ctrl+Alt+S`)
3. No painel esquerdo, navegue até **Build, Execution, Deployment > Build Tools > Gradle**
4. No painel direito, em **Gradle JVM**, selecione a versão do Java que você deseja usar
5. Clique em **Apply** e depois em **OK**

![Configuração de Gradle JVM](https://i.imgur.com/example1.png)

### 2. Configuração do SDK do projeto

1. Vá para **File > Project Structure** (ou pressione `Ctrl+Alt+Shift+S`)
2. No painel esquerdo, selecione **Project**
3. No painel direito, em **Project SDK**, selecione a versão do Java
4. Se a versão desejada não estiver listada, clique em **New...** e navegue até o diretório de instalação do JDK
5. Clique em **Apply** e depois em **OK**

![Configuração de Project SDK](https://i.imgur.com/example2.png)

### 3. Configuração global do IntelliJ

Esta configuração afeta todos os projetos:

1. Vá para **File > Settings** (ou pressione `Ctrl+Alt+S`)
2. No painel esquerdo, navegue até **Build, Execution, Deployment > Build Tools > Gradle**
3. Mude para a aba **Global Gradle settings**
4. Em **Gradle JVM**, selecione a versão do Java
5. Clique em **Apply** e depois em **OK**

### 4. Configuração do ambiente do sistema operacional

Para configurar o JAVA_HOME permanentemente no seu sistema operacional:

#### Windows:

1. Clique com o botão direito em **Este Computador** e selecione **Propriedades**
2. Clique em **Configurações avançadas do sistema**
3. Clique em **Variáveis de Ambiente**
4. Na seção **Variáveis do Sistema**, clique em **Novo**
5. Digite `JAVA_HOME` como nome da variável
6. Digite o caminho para o diretório de instalação do JDK como valor (por exemplo, `C:\Program Files\Java\jdk-21`)
7. Clique em **OK** em todas as janelas

#### macOS:

Adicione as seguintes linhas ao arquivo `~/.bash_profile` ou `~/.zshrc`:

```bash
export JAVA_HOME=$(/usr/libexec/java_home)
export PATH=$JAVA_HOME/bin:$PATH
```

Depois, execute `source ~/.bash_profile` ou `source ~/.zshrc` para aplicar as alterações.

#### Linux:

Adicione as seguintes linhas ao arquivo `~/.bashrc` ou `~/.zshrc`:

```bash
export JAVA_HOME=/path/to/your/jdk
export PATH=$JAVA_HOME/bin:$PATH
```

Substitua `/path/to/your/jdk` pelo caminho real para o diretório de instalação do JDK.

Depois, execute `source ~/.bashrc` ou `source ~/.zshrc` para aplicar as alterações.

## Verificando a configuração

Para verificar se o JAVA_HOME está configurado corretamente:

1. Abra o terminal integrado do IntelliJ (View > Tool Windows > Terminal)
2. Execute o comando:

```bash
echo $JAVA_HOME
```

Isso deve mostrar o caminho para o diretório de instalação do JDK.

Para verificar se o Gradle está usando o JDK correto:

1. Abra o terminal integrado do IntelliJ
2. Execute o comando:

```bash
./gradlew --version
```

Isso deve mostrar informações sobre o Gradle e o JDK que está sendo usado.

## Solução de problemas comuns

### O IntelliJ não reconhece o JDK

Se o IntelliJ não estiver reconhecendo o JDK:

1. Vá para **File > Project Structure**
2. No painel esquerdo, selecione **Platform Settings > SDKs**
3. Clique no botão **+** e selecione **JDK**
4. Navegue até o diretório de instalação do JDK e selecione-o
5. Clique em **OK**

### Gradle ainda não encontra o Java

Se o Gradle ainda estiver relatando que não pode encontrar o Java:

1. Verifique se o wrapper do Gradle está configurado para usar a versão correta do Java
2. Abra o arquivo `gradle/wrapper/gradle-wrapper.properties`
3. Verifique a propriedade `distributionUrl` e certifique-se de que está apontando para uma versão do Gradle compatível com o JDK que você está usando

## Conclusão

Configurar corretamente o JAVA_HOME no IntelliJ IDEA é essencial para o desenvolvimento Java. Seguindo as etapas acima, você deve ser capaz de configurar o JAVA_HOME e resolver problemas relacionados à localização do JDK.

Se você continuar enfrentando problemas, consulte a [documentação oficial do IntelliJ IDEA](https://www.jetbrains.com/help/idea/sdk.html) ou entre em contato com o suporte.