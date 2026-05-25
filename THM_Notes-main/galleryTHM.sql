THM Gallery: ------------------------------------------

/*  (username:  dev_oretnom, 
    password: '5da283a2d990e8d8512cf967df5bc0d0') */
/* "DB_USERNAME": "gallery_user"
   "DB_PASSWORD": "passw0rd321" */
MariaDB[(none)] > use gallery_db;
MariaDB[gallery_db] > show tables;
MariaDB[gallery_db] > select * from users; 
/*aka ... 
  SELECT users.password as md5hash FROM users WHERE users.id=1 AND users.username LIKE "admin"; */
 /* b3stpassw0rdbr0xx */

 /* MySQL/ MariaDB Database system... Use internal md5hash from (fName:Admin, lName:admin, pass:(adminPass).md5hashencode(salt='?'))
    user.txt : thm{af05cd30bfed67849befd546ef}
    root.txt:  thm{ba87e0dfe5903adfa6b8b450ad7567bafde87}
*/
