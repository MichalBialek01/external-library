https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-apache-maven-registry

1. Opcja 1:
    ~/.m2/settings.xml

   <servers>
    <server>
      <id>github</id>
      <username>TWOJ_LOGIN_GITHUB</username>
      <password>TWOJ_PAT</password>
    </server>
  </servers>

    <distributionManagement>
        <repository>
            <id>github</id>
            <name>GitHub Packages</name>
            <url>https://maven.pkg.github.com/michalbialek01/external-library</url> // OWNER/REPOSITORY_NAME/
        </repository>
    </distributionManagement>
   
2. Opcja 2: Github actions: 

Utworzenie pliku: .github/workflows/publish.yml 
