# 🌱 SpaceAgro AI – Plataforma Inteligente para Gestão Agrícola

Sistema desenvolvido para monitoramento de propriedades rurais, gerenciamento de culturas agrícolas e emissão de alertas operacionais, utilizando Java, Spring Boot, Docker e Microsoft Azure.

> **Objetivo Acadêmico:** Aplicar conceitos de DevOps, Cloud Computing, Docker e desenvolvimento de APIs RESTful através de uma solução de gestão agrícola executada em ambiente cloud.

---

# ✨ Destaques

* ✅ API RESTful desenvolvida com Spring Boot
* ✅ Persistência de dados utilizando H2 Database
* ✅ CRUD completo para todas as entidades
* ✅ Relacionamentos JPA entre entidades
* ✅ Validação de dados com Bean Validation
* ✅ Documentação automática com Swagger/OpenAPI
* ✅ Containerização com Docker
* ✅ Deploy em Máquina Virtual Linux no Microsoft Azure
* ✅ Persistência utilizando Volume Docker
* ✅ Comunicação entre containers através de Docker Network

---

# 🎯 Objetivo do Projeto

O SpaceAgro AI foi desenvolvido para auxiliar produtores rurais no gerenciamento de propriedades agrícolas, permitindo o controle de fazendas, culturas cultivadas e alertas relacionados à produção.

A solução centraliza informações importantes do ambiente agrícola e cria uma base tecnológica preparada para futuras integrações com inteligência artificial aplicada ao agronegócio.

---

# 🌾 Funcionalidades

## 👤 Gestão de Usuários

* Cadastro de usuários
* Consulta de usuários
* Atualização de dados
* Exclusão de registros

## 🚜 Gestão de Fazendas

* Cadastro de propriedades rurais
* Associação com usuários
* Consulta e gerenciamento completo

## 🌱 Gestão de Culturas

* Cadastro de culturas agrícolas
* Associação com fazendas
* Controle de área plantada
* Controle de status da cultura

## 🚨 Gestão de Alertas

* Cadastro de alertas operacionais
* Associação com fazendas
* Controle de severidade
* Controle de status

---

# 📊 Modelo de Relacionamento

```text
Usuário
   │
   └── Fazenda
          │
          ├── Cultura
          │
          └── Alerta
```

---

# 🛠 Tecnologias Utilizadas

| Camada          | Tecnologia      |
| --------------- | --------------- |
| Backend         | Java 21         |
| Framework       | Spring Boot     |
| Persistência    | Spring Data JPA |
| Banco de Dados  | H2 Database     |
| Build Tool      | Maven           |
| Containerização | Docker          |
| Cloud           | Microsoft Azure |
| Documentação    | Swagger/OpenAPI |

---

# 🏗 Arquitetura da Aplicação

A aplicação segue uma arquitetura em camadas:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Banco de Dados H2
```

---

# 🖼 Desenho Macro da Arquitetura da Solução

![Arquitetura SpaceAgro AI](src/Diagrama_arquitetura_SpaceAgroAI.png)

---

# 📁 Estrutura do Projeto

```bash
spaceagro-ai/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/fiap/spaceagro/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       └── entity/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   ├── criacao.sh
│   └── Diagrama_arquitetura_SpaceAgroAI.png
│
├── Dockerfile
├── .dockerignore
├── pom.xml
└── README.md
```

---

# ☁️ Infraestrutura Azure

A infraestrutura é criada automaticamente através do script:

```bash
src/criacao.sh
```

O script realiza:

* Criação do Resource Group
* Criação da VNET
* Criação da Subnet
* Criação do NSG
* Liberação das portas:

    * 22 (SSH)
    * 80 (HTTP)
    * 8080 (API)
    * 8082 (H2 Console)
* Criação da VM Ubuntu
* Instalação automática do Docker

---

# 🐳 Execução com Docker / ROTEIRO

## Dockerfile Utilizado

```dockerfile
FROM maven:3.9-eclipse-temurin-21

WORKDIR /app

COPY . /app

RUN mvn clean package -DskipTests

RUN adduser --disabled-password --gecos "" \
    --home /home/appuser \
    --shell /bin/bash appuser \
    && chown -R appuser:appuser /app /home/appuser

USER appuser

EXPOSE 8080

CMD ["java", "-jar", "target/spaceagro-ai-0.0.1-SNAPSHOT.jar"]
```

---

## Pré-requisitos

Após entrar na VM criada no Azure utilizando o criacao.sh, certifique-se de ter as seguintes ferramentas instaladas:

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

# EXCLUIR VM PELO AZURE CLI

```text
az group delete --name rg-cristian5550509 --yes
```



---
# 📚 Conceitos Aplicados

* Programação Orientada a Objetos
* APIs RESTful
* Spring Boot
* Spring Data JPA
* Hibernate
* Relacionamentos entre entidades
* Bean Validation
* Docker
* Volume Docker
* Docker Network
* Cloud Computing
* Microsoft Azure
* Persistência de Dados

---

# 🔗 Repositório

```text
https://github.com/Cristian9655/spaceagro-ai
```

---

# 👨‍💻 Integrante

**Cristian Alvaro Condori Paucara**

**RM 550509**

---

Projeto desenvolvido para a disciplina **DevOps Tools & Cloud Computing – FIAP**.
