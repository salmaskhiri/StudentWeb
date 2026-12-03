# TP2 – JDBC et déploiement Web (bonus EL/JSTL)

Programmation Web avancée – MP2-GL – ISIMM – 2026/2027

| Dossier | Contenu |
|---|---|
| `sql/` | `isimm_lab2.sql` : création de la base `isimm_lab2`, table `students`, 4 étudiants |
| `jdbc/` | `src/TestJDBC.java` + driver `lib/mysql-connector-j-9.7.0.jar` |
| `StudentWeb/` | application Web Tomcat (JSP, `WEB-INF/web.xml`, JSTL dans `WEB-INF/lib`) |
| `captures/` | captures d'écran des résultats |
| `rapport/` | compte rendu (PDF + source HTML) |

Environnement : MySQL 8.4 (WAMP), JDK 17, Tomcat 10.1 (Jakarta EE).

## 1. Base de données

```bash
mysql -u root < sql/isimm_lab2.sql
```

## 2. JDBC

```bash
cd jdbc
javac -d out src/TestJDBC.java
java -cp "out;lib/mysql-connector-j-9.7.0.jar" TestJDBC     # Linux/macOS : remplacer ; par :
```

Identifiants dans `TestJDBC.java` : `root` / mot de passe vide (configuration WAMP par défaut).

## 3. StudentWeb

Copier le dossier `StudentWeb` dans `<TOMCAT>/webapps/`, démarrer Tomcat, puis tester :

- http://localhost:8080/StudentWeb/ – page d'accueil (`welcome-file-list`)
- http://localhost:8080/StudentWeb/students – mapping vers `students.jsp`
- http://localhost:8080/StudentWeb/students?name=Ali – bonus EL/JSTL
- http://localhost:8080/StudentWeb/inconnu – page `error404.jsp`
