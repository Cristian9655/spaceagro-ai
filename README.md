# SpaceAgro AI - Deploy Docker na Azure VM

Projeto desenvolvido em Java 21 com Spring Boot para gerenciamento agrícola, contendo CRUD completo de:

* Usuários
* Fazendas
* Culturas
* Alertas

A aplicação é executada em containers Docker utilizando banco de dados H2 persistido em volume Docker.

---

# Pré-requisitos

A VM deve possuir:

* Docker Engine
* Docker Compose Plugin
* Git

---

# PARTE 1 — Clonar o Projeto

## 1. Clonar o repositório

```bash
git clone https://github.com/Cristian9655/spaceagro-ai.git
```

---

## 2. Entrar na pasta do projeto

```bash
cd spaceagro-ai
```

---

# PARTE 2 — Configuração Docker

## 3. Criar volume Docker

Responsável pela persistência dos dados do banco.

```bash
docker volume create h2-data
```

---

## 4. Criar network Docker

Rede compartilhada entre aplicação e banco.

```bash
docker network create spaceagro-network
```

---

## 5. Subir container do H2

```bash
docker run -d \
--name h2db-rm550509 \
--network spaceagro-network \
-p 9090:9090 \
-p 8082:81 \
-v h2-data:/opt/h2-data \
-e H2_OPTIONS='-ifNotExists' \
oscarfonts/h2
```

---

## 6. Verificar containers

```bash
docker ps
```

---

## 7. Build da aplicação

```bash
docker build -t spaceagro-ai .
```

---

## 8. Subir container da API

```bash
docker run -d \
--name spaceagro-ai-rm550509 \
--network spaceagro-network \
-p 8080:8080 \
-e SPRING_PROFILES_ACTIVE=docker \
spaceagro-ai
```

---

## 9. Verificar containers novamente

```bash
docker ps
```

Resultado esperado:

```text
CONTAINER ID   IMAGE          NAMES
xxxxxxxxxxxx   spaceagro-ai   spaceagro-ai-rm550509
xxxxxxxxxxxx   oscarfonts/h2  h2db-rm550509
```

---

# PARTE 3 — Logs dos Containers

## Logs da aplicação

```bash
docker logs spaceagro-ai-rm550509
```

---

## Logs do banco

```bash
docker logs h2db-rm550509
```

---

# PARTE 4 — Acessando os Containers

## Container da Aplicação

Entrar:

```bash
docker container exec -it spaceagro-ai-rm550509 bash
```

Verificações:

```bash
whoami
pwd
ls -l
```

---

## Container do Banco

Entrar:

```bash
docker container exec -it h2db-rm550509 sh
```

Verificações:

```bash
whoami
pwd
ls -l
```

---

# PARTE 5 — Teste de Persistência

Após cadastrar registros via Postman:

## Parar containers

```bash
docker stop spaceagro-ai-rm550509
docker stop h2db-rm550509
```

---

## Remover containers

```bash
docker rm spaceagro-ai-rm550509
docker rm h2db-rm550509
```

---

## Recriar os containers

Executar novamente os passos:

* 5 (Container H2)
* 8 (Container API)

---

## Validar persistência

Acessar novamente o H2 Console e executar:

```sql
SELECT * FROM TB_USUARIO;
```

```sql
SELECT * FROM TB_FAZENDA;
```

```sql
SELECT * FROM TB_CULTURA;
```

```sql
SELECT * FROM TB_ALERTA;
```

Os registros devem continuar existindo devido ao volume Docker:

```text
h2-data
```

---

# Endpoints da API

Substitua `IP_DA_VM` pelo IP público da máquina virtual.

## H2 Console

```text
http://IP_DA_VM:8080/h2-console
```

---

## Usuários

```text
http://IP_DA_VM:8080/usuarios
```

---

## Fazendas

```text
http://IP_DA_VM:8080/fazendas
```

---

## Culturas

```text
http://IP_DA_VM:8080/culturas
```

---

## Alertas

```text
http://IP_DA_VM:8080/alertas
```

---

# Configuração do H2 Console

Ao acessar o H2 Console, utilizar:

```text
JDBC URL:
jdbc:h2:tcp://h2db-rm550509:1521/test
```

Usuário:

```text
sa
```

Senha:

```text
(em branco)
```

---

# Estrutura Docker Utilizada

## Containers

```text
spaceagro-ai-rm550509
h2db-rm550509
```

## Network

```text
spaceagro-network
```

## Volume

```text
h2-data
```

---

# Tecnologias

* Java 21
* Spring Boot 3.5
* Spring Data JPA
* Hibernate
* H2 Database
* Docker
* Azure Virtual Machine
* Swagger/OpenAPI
* Maven
* Lombok

```
```
