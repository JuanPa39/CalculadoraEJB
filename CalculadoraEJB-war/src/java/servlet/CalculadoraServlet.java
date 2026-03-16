package servlet;

import ejb.CalculadoraBean;
import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/calcular")
public class CalculadoraServlet extends HttpServlet {

    @EJB
    CalculadoraBean calculadora;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double num1 = Double.parseDouble(request.getParameter("num1"));
        double num2 = 0;
        if(request.getParameter("num2") != null && !request.getParameter("num2").isEmpty()){
            num2 = Double.parseDouble(request.getParameter("num2"));
        }
        String operacion = request.getParameter("operacion");

        double resultado = 0;

        if(operacion.equals("sumar")){
            resultado = calculadora.sumar(num1, num2);
        }
        if(operacion.equals("restar")){
            resultado = calculadora.restar(num1, num2);
        }
        if(operacion.equals("multiplicar")){
            resultado = calculadora.multiplicar(num1, num2);
        }
        if(operacion.equals("dividir")){
            resultado = calculadora.dividir(num1, num2);
        }
        if(operacion.equals("modulo")){
            resultado = calculadora.modulo(num1, num2);
        }
        if(operacion.equals("cuadrado")){
            resultado = calculadora.cuadrado(num1);
        }

        request.setAttribute("resultado", resultado);

        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }
}