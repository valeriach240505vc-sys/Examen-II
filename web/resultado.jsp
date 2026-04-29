<%-- 
    Document   : resultado.jsp
    Created on : 28 abr 2026, 6:44:00?p. m.
    Author     : Valeria
--%>

<%@ page import="DAO.SalarioDAO" %>
<%@ page import="java.sql.ResultSet" %>

<%
int id = Integer.parseInt(request.getParameter("idEmpleado"));
int anio = Integer.parseInt(request.getParameter("anio"));

SalarioDAO dao = new SalarioDAO();

ResultSet rs = dao.obtenerSalarios(id, anio);

double suma = 0;
int contador = 0;
%>

<h2>Salarios del empleado</h2>

<table border="1">
    <tr>
        <th>Año</th>
        <th>Mes</th>
        <th>Salario</th>
    </tr>

<%
while(rs.next()){
    int a = rs.getInt("anio");
    int m = rs.getInt("mes");
    double salario = rs.getDouble("salario_bruto");

    suma += salario;
    contador++;
%>

    <tr>
        <td><%= a %></td>
        <td><%= m %></td>
        <td><%= salario %></td>
    </tr>

<%
}
%>

</table>

<%
if(contador > 0){
    double aguinaldo = suma / contador;
    aguinaldo = Math.round(aguinaldo * 100.0) / 100.0;
%>

<h2>Aguinaldo: <%= aguinaldo %></h2>

<%
} else {
%>

<h2>No hay datos para ese empleado</h2>

<%
}
%>