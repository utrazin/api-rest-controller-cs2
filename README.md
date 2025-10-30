Enzo Dutra de Oliveira Rodrigues

# 🎯 CS2 Skins API

API REST feita com **Spring Boot (Java 17)** que lista skins do **Counter-Strike 2**.

Os dados são estáticos (em memória) e já vem com 20 skins cadastradas automaticamente.

---

## 🚀 Endpoints principais

| Método | Rota | Descrição |
|--------|-------|-----------|
| GET | /skins | Lista todas as skins |
| GET | /skins/{id} | Busca uma skin pelo ID |
| GET | /skins/search?raridade=Covert | Filtra skins por raridade |
| POST | /skins | Adiciona uma nova skin |
| DELETE | /skins/{id} | Remove uma skin |

---

## ⚙️ Como rodar

### Opção 1 – Pela IDE
1. Abra o projeto no IntelliJ ou Eclipse
2. Execute a classe `Cs2skinsapiApplication`

### Opção 2 – Pelo terminal
No diretório do projeto, rode:
```bash
mvn spring-boot:run