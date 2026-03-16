<%-- 
    Document   : index
    Created on : 15/03/2026, 10:21:42 PM
    Author     : j8318
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Calculadora</title>

    <script>
    function cambiarOperacion() {
        var operacion = document.getElementById("operacion").value;
        var campoNum2 = document.getElementById("campoNum2");

        if (operacion === "cuadrado") {
            campoNum2.style.display = "none";
        } else {
            campoNum2.style.display = "block";
        }
    }
    </script>

    </head>

    <body>

    <h2>Calculadora JSP + EJB</h2>

        <form action="calcular" method="post">

            Numero 1:
            <input type="text" name="num1"><br><br>

            <div id="campoNum2">
            Numero 2:
            <input type="text" name="num2"><br><br>
            </div>

            Operacion:

            <select name="operacion" id="operacion" onchange="cambiarOperacion()">
            <option value="sumar">Sumar</option>
            <option value="restar">Restar</option>
            <option value="multiplicar">Multiplicar</option>
            <option value="dividir">Dividir</option>
            <option value="modulo">Modulo</option>
            <option value="cuadrado">Cuadrado</option>
            </select>

            <br><br>

            <input type="submit" value="Calcular">

        </form>

    </body>
</html>