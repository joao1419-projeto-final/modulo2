# Módulo 2 – Login & Autenticação (JWT)



Sistema completo de autenticação com Spring Boot 3, Spring Security, JWT e MySQL 8.  
Usuário admin criado automaticamente na primeira inicialização.
Usuário padrão (criado automaticamente):
→ username: admin
→ password: 123456
### Portas expostas
```
| Módulo 2 (direto)  8082        http://localhost:8082     
| API Gateway        8090        http://localhost:8090     
| MySQL              3308        (acesso interno)       
```

### Como subir tudo (1 único comando)

```


git clone https://github.com/joao1419/modulo-2
cd modulo2


```
# Sobe MySQL + Módulo 2 + Gateway,


```
docker compose up --build -d
Em até 90 segundos tudo estará no ar e o usuário admin já criado.


Testar login:
Pelo Gateway:
 POST http://localhost:8090/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}'



```
# Direto no módulo (debug)
```


 POST http://localhost:8082/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}'



```


 # Comandos úteis
```

 Ver logs ao vivo
docker compose logs -f modulo2-app
docker compose logs -f api-gateway

```
# Derrubar tudo e limpar o banco (teste do zero)
```


docker compose down -v --remove-orphans



```

# Rebuildar só o que mudou
```


docker compose up --build -d
Tecnologias


```

