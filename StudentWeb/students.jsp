<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Student list</title>
</head>
<body>
    <h1>Student list</h1>

    <h2>Bonus 1 - Expression Language</h2>
    <p>Valeur brute de ${'$'}{param.name} : <strong>${param.name}</strong></p>

    <h2>Bonus 2 - c:if / c:out</h2>
    <c:if test="${empty param.name}">
        <p style="color:#b00">Aucun parametre <code>name</code> fourni dans l'URL.</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Bonjour <c:out value="${param.name}"/> !</p>
    </c:if>

    <h2>Bonus 3 - c:forEach / c:set</h2>
    <ul>
        <c:forEach var="i" begin="1" end="5">
            <li>${i}</li>
        </c:forEach>
    </ul>
    <c:set var="filiere" value="MP2-GL ISIMM"/>
    <p>Variable stockee avec c:set : <c:out value="${filiere}"/></p>

    <p><a href="${pageContext.request.contextPath}/">Retour a l'accueil</a></p>
</body>
</html>
