"# Coffee-Place-Web-Application-Using-Java" 


## Admin account

Admin log in uses the `admin` table. Add your account once, with a new password:

```sql
INSERT INTO admin (ademail, adpassword) VALUES ('you@example.com', 'choose-a-new-password');
```

The first log in replaces the plain password in the table with a salted hash.
To reset a forgotten password, update the row with a new plain password and log in again.
