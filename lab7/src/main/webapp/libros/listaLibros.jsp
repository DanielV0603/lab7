<%@ page import="com.example.lab7.Beans.libro" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<jsp:useBean type="java.util.ArrayList<com.example.lab7.Beans.libro>" scope="request" id="lista"/>

<!DOCTYPE html>
<html>
<head>
    <jsp:include page="../includes/bootstrap_header.jsp"/>
    <title>Listar Libros</title>
</head>
<body>
<div class='container'>

    <h1 class='mb-3'>Lista de libros</h1>
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="<%= request.getContextPath()%>">Home</a></li>
            <li class="breadcrumb-item active">Trabajos</li>
        </ol>
    </nav>
    <a class="btn btn-primary mb-3" href="<%=request.getContextPath()%>/libroServlet?action=formCrear">Añadir Libro</a>
    <table class="table">
        <tr>
            <th>Libro ID</th>
            <th>Título</th>
            <th>Autor</th>
            <th>Páginas</th>

            <th>Premios</th>
            <th>Genero</th>
            <th>Editorial</th>
            <th></th>
            <th></th>
        </tr>
        <%
            for (libro libro : lista) {
        %>
        <tr>
            <td><%=libro.getId()%>
            </td>
            <td><%=libro.getTitulo()%>
            </td>
            <td><%=libro.getAutor()%>
            </td>
            <td><%=libro.getPaginas()%>
            </td>
            <td><%=libro.getPremios()%>
            </td>
            <td><%=libro.getGenero_id().getNombre()%>
            </td>
            <td><%=libro.getEditorial_id().getNombre()%>
            </td>
            <td>
                <a class="btn btn-primary"
                   href="<%=request.getContextPath()%>/libroServlet?action=editar&id=<%=libro.getId()%>">
                    <i class="bi bi-pencil-square"></i>
                </a>
            </td>
            <td>
                <a class="btn btn-danger"
                   href="<%=request.getContextPath()%>/libroServlet?action=borrar&id=<%=libro.getId()%>">
                    <i class="bi bi-trash3"></i>
                </a>
            </td>
        </tr>
        <%
            }
        %>
    </table>
</div>
<jsp:include page="../includes/bootstrap_footer.jsp"/>
</body>
</html>


