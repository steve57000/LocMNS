```toml
name = 'create user'
method = 'POST'
url = 'http://localhost:8080/users/'
sortWeight = 2000000
id = '254d26d8-25fb-40b7-8d7b-b0723fdad717'

[body]
type = 'JSON'
raw = '''
{
  "first_name": "steve",
  "last_name": "Bell",
  "email": "steve57@hotmail.fr",
  "password": "alicepwd",
  "address": "1 rue du jean aimare",
  "phone": "0601010101",
  "uri": "oura",
  "created_at": "CURRENT_TIMESTAMP",
  "updated_at": "CURRENT_TIMESTAMP"
}'''
```
