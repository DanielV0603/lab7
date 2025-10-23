<%@page import="java.util.ArrayList" %>
<%@page import="com.example.lab7.Beans.genero" %>
<%@page import="com.example.lab7.Beans.editorial" %>
<jsp:useBean id="listaGeneros" type="ArrayList<genero>" scope="request" />
<jsp:useBean id="listaEditorial" type="ArrayList<editorial>" scope="request" />
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <jsp:include page="../includes/bootstrap_header.jsp" />
    <title>Añadir nuevo libro</title>
</head>
<body>
<div class='container'>
    <h1 class='mb-3'>Añadir nuevo libro</h1>
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="<%= request.getContextPath()%>">Home</a></li>
            <li class="breadcrumb-item active">Libros</li>
        </ol>
    </nav>

    <form method="POST" action="<%=request.getContextPath()%>/libroServlet?action=crear" class="col-md-6 col-lg-6">
        <div class="mb-3">
            <label for="libroId">Libro ID</label>
            <input type="text" class="form-control" id="libroId" name="libroId">
        </div>
        <div class="mb-3">
            <label for="titulo">Título</label>
            <input type="text" class="form-control" id="titulo" name="titulo">
        </div>
        <div class="mb-3">
            <label for="autor">Autor</label>
            <input type="text" class="form-control" id="autor" name="autor">
        </div>
        <div class="mb-3">
            <label for="paginas">Paginas</label>
            <input type="text" class="form-control" id="paginas" name="paginas">
        </div>
        <div class="mb-3">
            <label for="premios">Premios</label>
            <input type="text" class="form-control" id="premios" name="premios">
        </div>
        <div class="mb-3">
            <label for="genero_id">Manager</label>
            <select name="genero_id" class="form-select" id="genero_id">
                <option value="0">-- Sin jefe --</option>
                <% for(genero genero: listaGeneros){ %>
                <option value="<%=genero.getId()%>"> <%=genero.getNombre()%> </option>
                <% } %>
            </select>
        </div>
        <div class="mb-3">
            <label for="editorial_id">Manager</label>
            <select name="editorial_id" class="form-select" id="editorial_id">
                <option value="0">-- Sin jefe --</option>
                <% for(editorial editorial: listaEditorial){ %>
                <option value="<%=editorial.getId()%>"> <%=editorial.getNombre()%> </option>
                <% } %>
            </select>
        </div>
        <div class="mb-3">
            <label for="paginas">Paginas</label>
            <input type="text" class="form-control" id="paginas" name="paginas">
        </div>
        <a href="<%=request.getContextPath()%>/libroServlet" class="btn btn-danger">Regresar</a>
        <button type="submit" class="btn btn-primary">Submit</button>
    </form>
</div>
<jsp:include page="../includes/bootstrap_footer.jsp" />
</body>
</html>


