# money-transfer-application
Spring boot application to transfer money between accounts

**API Reference**

**Accounts**
| Method | Endpoint | Description|
|---|---|---|
| POST | /api/accounts | Create an account |
| GET |	/api/accounts |	List all accounts |
| GET	| /api/accounts/{id} |	Get account by ID |
| PUT |	/api/accounts/{id} | Update account name |
| DELETE | /api/accounts/{id} |	Delete an account |

**Money Transfer**
| Method | Endpoint | Description|
|---|---|---|
| POST | /api/accounts/transfer | Transfer money between accounts |
