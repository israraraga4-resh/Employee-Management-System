 (browser for GET; Postman for other methods)
Base URL: http://localhost:8080/api/v1/employees

| Method | Relative path | Expected status |
|---|---|---|
| POST | / | 201 |
| GET | / | 200 |
| GET | /1 | 200 if present |
| PUT | /1 | 200 if present |
| DELETE | /1 | 204 if present |
| GET | /reports/prefix?letter=A | 200 |
| GET | /reports/experience?years=3 | 200 |
| GET | /reports/salary?minSalary=50000 | 200 |

For POST and PUT use the base URL without trailing slash for POST, and /1 for PUT, Content-Type application/json, and body:
```json
{"empName":"Asha Rao","doj":"2020-05-10","gender":"Female","bsalary":55000.00}
```
Use the returned empNo for update/get/delete. Experience uses strictly before today's date minus years, as required by the repository signature. Salary uses greater than or equal. Invalid data returns 400; missing employee returns 404.

