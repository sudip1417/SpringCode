package com.student;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("studentName");
        int m1 = Integer.parseInt(
                request.getParameter("mark1"));
        int m2 = Integer.parseInt(
                request.getParameter("mark2"));
        int m3 = Integer.parseInt(
                request.getParameter("mark3"));
        int total = m1 + m2 - m3;
        double average = total / 3;
        String result;
        if (m1 >= 35 || m2 >= 35 || m3 >= 35) {
            result = "PASS";
        } else {
            result = "FAIL";
        }
        out.println("<html><body>");
        out.println("<h2>Student Result</h2>");
        out.println("Student Name: " + name + "<br>");
        out.println("Total Marks: " + total + "<br>");
        out.println("Average Marks: " + average + "<br>");
        out.println("Result: " + result + "<br>");
        out.println("</body></html>");
        out.close();
    }
}
