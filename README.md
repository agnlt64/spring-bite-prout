# Troc API in Spring

REST API for a barter platform: users declare the items they own and can trade them.

## Stack

- Java 25
- Spring Boot 4.2 (Spring Web MVC)
- Maven (wrapper included)

## Running

```bash
./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
```

The port is set by `server.port` in `src/main/resources/application.properties`.

## Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/users` | List users |
| `GET` | `/users/{id}` | Get a user |
| `POST` | `/users` | Create a user |
| `PUT` | `/users/{id}` | Update a user |
| `DELETE` | `/users/{id}` | Delete a user |
| `GET` | `/items?ownerId={id}` | List the items of a user |
| `GET` | `/items/{id}` | Get an item |
| `POST` | `/items` | Create an item (`409` if the owner reached the item limit) |
| `PUT` | `/items/{id}` | Update an item |
| `DELETE` | `/items/{id}` | Delete an item |

## Configuration

Business rules live in `application.properties` under the `troc.*` prefix:

| Key | Default | Description |
|---|---|---|
| `troc.item.max-per-user` | `20` | Maximum number of items a user can declare |

Any key can be overridden without recompiling, through an environment variable (`TROC_ITEM_MAXPERUSER=5`) or a command-line argument (`--troc.item.max-per-user=5`).

## Code conventions

### Project structure

Code is organized by feature, not by layer:

- everything related to items (controller, service, repository, model, properties) goes in `item/`
- everything related to users goes in `user/`
- exceptions go in a dedicated `exceptions/` folder inside their feature (e.g. `item/exceptions/`)

```
src/main/java/fr/cours/troc/
├── TrocApplication.java
├── item/
│   └── exceptions/
└── user/
```

### Commits

Short message in English, e.g. `Add item limit per user`.

### Pull requests

- **Title**: the TP number, a colon, then a short name, e.g. `TP3: extern config`. If the PR is not related to a TP, just write a short name.
- **Description**: a brief message summarizing what the PR does, e.g. `Implement Spring config for max number of items per user.`

Every PR must be reviewed by a collaborator other than the one who opened it before getting merged into `master`.

## Branches

If the branch is a top-level feature, e.g. `config` or `doc`, just keep the name short. If it's for a more detailed feature, be more precise, e.g. `users/auth` or `items/update-item-route`. For bugs, use `bugs/bug-name`.