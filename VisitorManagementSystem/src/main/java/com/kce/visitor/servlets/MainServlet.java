package com.kce.visitor.servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.kce.visitor.bean.VisitorBean;
import com.kce.visitor.service.Administrator;
import com.kce.visitor.dao.VisitorDAO;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String action = request.getParameter("action");

            
            if (action != null && action.equals("add")) {

                String visitorName = request.getParameter("visitorName");
                String purpose = request.getParameter("purpose");
                String visitDateStr = request.getParameter("visitDate");
                String contactNo = request.getParameter("contactNo");
                String remarks = request.getParameter("remarks");

                Date visitDate = Date.valueOf(visitDateStr);

                VisitorBean bean = new VisitorBean();
                bean.setVisitorName(visitorName);
                bean.setPurpose(purpose);
                bean.setVisitDate(visitDate);
                bean.setContactNo(contactNo);
                bean.setRemarks(remarks);

                Administrator admin = new Administrator();
                String result = admin.addRecord(bean);

                request.setAttribute("message", result);

                RequestDispatcher rd =
                        request.getRequestDispatcher("result.jsp");
                rd.forward(request, response);
            }

           
            else if (action != null && action.equals("view")) {

                String visitorName = request.getParameter("visitorName");
                String visitDateStr = request.getParameter("visitDate");

                Date visitDate = Date.valueOf(visitDateStr);

                VisitorDAO dao = new VisitorDAO();
                VisitorBean bean =
                        dao.fetchRecord(visitorName, visitDate);

                request.setAttribute("visitor", bean);

                RequestDispatcher rd =
                        request.getRequestDispatcher("displayVisitor.jsp");
                rd.forward(request, response);
            }

          
            else if (action != null && action.equals("viewAll")) {

                VisitorDAO dao = new VisitorDAO();
                List<VisitorBean> list =
                        dao.fetchAllRecords();

                request.setAttribute("visitorList", list);

                RequestDispatcher rd =
                        request.getRequestDispatcher("displayAllVisitors.jsp");
                rd.forward(request, response);
            }

            else {
                response.getWriter().println("Invalid Action");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
} 
