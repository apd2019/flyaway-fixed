package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.*;
import java.time.format.DateTimeParseException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Search;

public class SearchServlet extends HttpServlet {

    @Override
    public void service (HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Search.date = req.getParameter("date");
        Search.source = req.getParameter("source");
        Search.destination = req.getParameter("destination");
        Search.persons = Integer.parseInt(req.getParameter("persons"));

        if (Search.date == null || Search.date.trim().isEmpty()) {
            PrintWriter out = resp.getWriter();
            out.println("Please enter a valid date");
        }
        else {
            try {
                Search.day = getDay(Search.date);
                resp.sendRedirect("search-results.jsp");
            } catch (DateTimeParseException e) {
                PrintWriter out = resp.getWriter();
                out.println("Invalid date format. Please use YYYY-MM-DD format.");
            } catch (Exception e) {
                PrintWriter out = resp.getWriter();
                out.println("Error processing date. Please try again.");
            }
        }
    }

    public String getDay(String dateInp) {
        LocalDate dt = LocalDate.parse(dateInp);
        return dt.getDayOfWeek().toString();
    }
}
