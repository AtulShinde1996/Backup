🧠 Interview Question (Very Important)



Q: **Can we add volume to running container?**

A: ❌ No. Volumes must be mounted when container is created.

--------------------------------------------------------------



1 .touch .env

2 .nano .env

3\. MYSQL\_ROOT\_PASSWORD=root

MYSQL\_DATABASE=testdb

MYSQL\_USER=appuser

MYSQL\_PASSWORD=apppass

HOST\_PORT=3307

Save and exit (Ctrl+O, Enter, Ctrl+X in nano).



4.Make sure you are in the same directory as .env:

&nbsp;docker run -d \\

&nbsp; -p ${HOST\_PORT}:3306 \\

&nbsp; --name mysql8db \\

&nbsp; --env-file .env \\

&nbsp; -v mysql-data:/var/lib/mysql \\

&nbsp; mysql:8





----------------------------------------------------------------



adding value do container to save data parmantaly after stop container

-v mysql-data:/var/lib/MySQL



\- v tag

mysql-data -> volume name

/var/lib/MySQL  -> source repo





-----------------------------------------------------------------





Q  -- **how check if the database was created or Not ?**



1️⃣ Check running container

docker ps





You should see mysql8db running.



2️⃣ Enter MySQL container

docker exec -it mysql8db mysql -u root -p





Enter password: root (from .env)



You will enter the MySQL shell:



mysql>



3️⃣ List databases

SHOW DATABASES;





Example output:



+--------------------+

| Database           |

+--------------------+

| information\_schema |

| mysql              |

| performance\_schema |

| testdb             |

+--------------------+





✅ If testdb is listed → database is successfully created.



4️⃣ Switch to your database

USE testdb;





Check tables (should be empty initially):



SHOW TABLES;





------------------------------------------------------------------------







