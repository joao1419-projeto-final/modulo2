# Módulo 2 – Serviço de Autenticação (Login)

Este módulo é responsável por:

- Gerenciar autenticação de usuários
- Gerar tokens JWT
- Enviar logs para o Graylog

O serviço roda na porta **8082** e utiliza:

- **MySQL** (`appdb`)  
- **Graylog** (centralização de logs)  
- **Opensearch** (engine do Graylog)  

---

## 🚀 Como subir o módulo (unificado)

Com o Docker instalado, na pasta raiz, execute:

```
docker compose up -d --build
Aguarde até que todos os containers estejam saudáveis.

Verifique:
docker ps

Após o MySQL subir, execute:


docker exec -it mysql mysql -u root -p
Senha:
Root@1234Secure

Depois execute os comandos SQL:
sql
USE appdb;

INSERT INTO usuarios (username, password, role, ativo)
VALUES (
    'admin',
    '$2a$10$6zjF7Vh8uG3J2ExkEo5EIOkJ6.U9D5X4CqvYwP.7J6QOeI3cg7nGm', 
    'ROLE_ADMIN',
    true
);
A senha desse hash é: admin123

Pronto! Agora você consegue autenticar no Postman.

📡 Endpoints Disponíveis
🔐 POST http://localhost:8080/api/modulo2/auth/login
Autentica um usuário existente e retorna um token JWT.

Exemplo (JSON):

json
{
  "username": "admin",
  "password": "admin123"
}
Retorno esperado:

json
Copiar código
{
  "token": "xxxxxxxx.yyyyyyyyy.zzzzzzzzz"
}
👤 GET /auth/me
Retorna os dados do usuário logado.

Headers:

Copiar código
Authorization: Bearer SEU_TOKEN_AQUI
Exemplo de retorno:

json

{
  "id": 1,
  "username": "admin",
  "role": "ROLE_ADMIN",
  "ativo": true
}
🧪 GET /auth/test
Endpoint protegido apenas para verificar se o JWT está funcionando.

```

### Headers:

```
Authorization: Bearer SEU_TOKEN_AQUI

🗄️ Banco de Dados – Estrutura da Tabela
Tabela usuarios:

Campo	Tipo	Descrição
id	bigint	PK autoincrement
username	string	único
password	string	hash bcrypt
role	string	ex: ROLE_USER / ROLE_ADMIN
ativo	boolean	indica se o usuário está ativo

```

### 📝 Observações importantes

Não há endpoint de registro; usuários devem ser criados diretamente no banco.

Logs do módulo são enviados automaticamente para o Graylog (modulo2-graylog).

A variável JWT_SECRET deve estar definida no docker-compose.yml unificado.

Serviço integrado com o MySQL central (appdb) usado pelos módulos 1 e 2.