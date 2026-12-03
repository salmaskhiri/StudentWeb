<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur 404</title>
</head>
<body>
    <h1>Erreur 404 - Page introuvable</h1>
    <p>La ressource demandee
        <code>${requestScope['jakarta.servlet.error.request_uri']}</code>
        n'existe pas dans l'application StudentWeb.</p>
    <p><a href="${pageContext.request.contextPath}/">Retour a l'accueil</a></p>
</body>
</html>
