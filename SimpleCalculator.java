package com.in.nit;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.Period;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/cal")
public class SimpleCalculator extends GenericServlet {

    public void service(ServletRequest req, ServletResponse rep)
            throws ServletException, IOException {

        rep.setContentType("text/html");
        PrintWriter out = rep.getWriter();

        out.println("""
        <html>
        <head>
            <title>Simple Interest Calculator</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background: #f4f6f9;
                }
                .container {
                    width: 420px;
                    margin: 60px auto;
                    background: #fff;
                    padding: 25px;
                    border-radius: 10px;
                    box-shadow: 0 0 10px rgba(0,0,0,0.1);
                }
                h2 {
                    text-align: center;
                    color: #333;
                }
                label {
                    font-weight: bold;
                }
                input {
                    width: 100%;
                    padding: 8px;
                    margin-top: 5px;
                    margin-bottom: 15px;
                    border-radius: 5px;
                    border: 1px solid #ccc;
                }
                button {
                    width: 100%;
                    padding: 10px;
                    background: #007bff;
                    color: white;
                    border: none;
                    border-radius: 5px;
                    font-size: 16px;
                    cursor: pointer;
                }
                button:hover {
                    background: #0056b3;
                }
                .result {
                    margin-top: 20px;
                    padding: 15px;
                    background: #e9f5ff;
                    border-radius: 8px;
                }
                .error {
                    color: red;
                    font-weight: bold;
                }
            </style>
        </head>
        <body>
            <div class="container">
                <h2>Simple Interest Calculator</h2>

                <form method="post" action="cal">
                    <label>Principal Amount</label>
                    <input type="number" name="principle" required>

                    <label>Interest (%)</label>
                    <input type="number" name="interst" required>

                    <label>Start Date</label>
                    <input type="date" name="startDate" required>

                    <label>End Date</label>
                    <input type="date" name="date" required>

                    <button type="submit">Calculate</button>
                </form>
        """);

        // 🔹 Process data after submit
        if (req.getParameter("principle") != null) {

            int principle = Integer.parseInt(req.getParameter("principle"));
            int interest = Integer.parseInt(req.getParameter("interst"));

            LocalDate startDate = LocalDate.parse(req.getParameter("startDate"));
            LocalDate endDate = LocalDate.parse(req.getParameter("date"));

            Period period = Period.between(startDate, endDate);

            int years = period.getYears();
            int months = period.getMonths();
            int days = period.getDays();

            if (principle > 0) {
                double iamount = principle * interest / 100;
                int totalMonths = years * 12 + months;
                double interestAmount =
                        (totalMonths * iamount) + (days * (iamount / 30));
                double totalAmount = principle + interestAmount;

                out.println("""
                    <div class="result">
                        <h3>Result</h3>
                        Duration: %d years %d months %d days<br>
                        Interest Rate: %d%%<br>
                        Principal Amount: %.2f<br>
                        Interest Amount: %.2f<br>
                        <b>Total Amount: %.2f</b>
                    </div>
                """.formatted(years, months, days, interest,
                        (double) principle, interestAmount, totalAmount));
            } else {
                out.println("<p class='error'>Principal must be greater than zero</p>");
            }
        }

        out.println("""
            </div>
        </body>
        </html>
        """);
    }
}
