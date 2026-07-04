```toml
name = 'login'
method = 'POST'
url = 'http://localhost:8080/auth/login'
sortWeight = 3000000
id = '057e7b39-9c1e-4bd6-aeb2-9f7d8a2a1ca9'

[body]
type = 'JSON'
raw = '''
{
  'password' : 'test',
  'email': 'alice.dupont@example.com'
}'''
```
