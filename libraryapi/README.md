## 🚀 Como rodar o ambiente de desenvolvimento

### Pré-requisitos
- Docker e Docker Compose instalados
- Java 21 (caso queira rodar fora do Docker pelo IntelliJ)

### Passo 1: Configurar arquivos locais do pgAdmin
Antes de subir os contêineres pela primeira vez, crie o arquivo de senha automática do pgAdmin a partir do modelo:

```bash
cp docker/pgadmin/pgpass.example docker/pgadmin/pgpass
chmod 600 docker/pgadmin/pgpass
```

### Passo 2: Subir o banco de dados e o pgAdmin
```bash
docker compose up -d librarydb pgadmin4
```
- **pgAdmin:** Acesse `http://127.0.0.1:15432` (`admin@admin.com` / `admin`)
- **API (com Hot Reload):** Rode `docker compose watch`
