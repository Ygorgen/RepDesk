# RepDesk
Sistema de gerenciamento de ordens de serviço para assistências técnicas.

## Segurança e primeiro acesso

A API usa JWT stateless e bancos separados por tenant. O tenant é resolvido pelo
subdomínio da requisição; o tenant presente no JWT também é validado. Configure
os segredos por variáveis de ambiente, nunca no repositório:

- `REPDESK_JWT_SECRET`: obrigatório, com pelo menos 32 bytes.
- `REPDESK_DB_USERNAME` e `REPDESK_DB_PASSWORD`: credenciais do MySQL com
  permissão para acessar o banco do tenant e executar migrações.
- `REPDESK_CORS_ALLOWED_ORIGIN_PATTERNS`: origens do frontend separadas por
  vírgula. O padrão cobre `http://*.localhost:5173` e `http://localhost:5173`;
  em produção, configure os domínios HTTPS reais do frontend.

O primeiro Admin é provisionado por um comando local interativo, sem endpoint
público de cadastro e sem segredo de bootstrap. Execute-o em um terminal
interativo, com as credenciais do MySQL configuradas:

```powershell
$env:REPDESK_DB_USERNAME = Read-Host 'Usuário do MySQL'
$dbPassword = Read-Host 'Senha do MySQL' -AsSecureString
$env:REPDESK_DB_PASSWORD = [System.Net.NetworkCredential]::new('', $dbPassword).Password

.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--app.admin-provisioning.enabled=true --app.admin-provisioning.tenant=kingcell"
```

O comando solicita nome e e-mail e lê a senha sem exibi-la, pedindo confirmação.
Ele cria somente o primeiro Admin do tenant e encerra; depois, inicie a API
normalmente com `REPDESK_JWT_SECRET` configurado. A migração Flyway cria as
tabelas necessárias dentro do banco do tenant. Esse banco precisa existir antes
do provisionamento; o usuário MySQL configurado deve poder executar as migrações.

O provisionamento é recusado se o tenant já tiver usuário. Faça login em
`POST /api/v1/auth/login` com e-mail e senha para receber `accessToken`; envie-o
nas demais chamadas como `Authorization: Bearer <token>`. Os access tokens
expiram em 15 minutos. O endpoint `GET /api/v1/auth/me` retorna o usuário e seus
papéis atuais.

## Papéis e permissões

| Papel | Permissões |
| --- | --- |
| `ADMIN` | Acesso completo, incluindo resumos financeiros diário e mensal e gerenciamento de usuários. |
| `ATTENDANT` | Consultar/criar/editar/excluir ordens de serviço e internal-services; acessar somente o resumo financeiro diário de internal-services. |
| `TECHNICIAN` | Consultar ordens de serviço e alterar somente seu status via `PATCH /api/v1/service-orders/{protocol}/status`; sem acesso a internal-services. |

O Admin gerencia contas em `/api/v1/users` (criar, listar, editar, ativar,
desativar e excluir permanentemente). A desativação invalida o acesso do usuário
imediatamente, inclusive para tokens já emitidos. A exclusão permanente não
pode ser desfeita e libera o e-mail para um novo cadastro. O último Admin ativo
e a própria conta não podem ser desativados ou excluídos.
Senhas são armazenadas com BCrypt.

Ordens de serviço são registros operacionais, não geram resumo financeiro
agregado. Cada nova OS exige `deviceModel` como texto de até 100 caracteres;
registros antigos sem esse dado podem ser completados ao editar a OS.
