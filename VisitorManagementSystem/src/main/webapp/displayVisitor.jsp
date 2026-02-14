<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.kce.visitor.bean.VisitorBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>Visitor Details</title>
</head>
<body>

<h2>Visitor Record</h2>

<%
    VisitorBean visitor = 
        (VisitorBean) request.getAttribute("visitor");

    if(visitor != null){
%>

<table border="1" cellpadding="10">
    <tr>
        <th>Visitor ID</th>
        <td><%= visitor.getVisitorId() %></td>
    </tr>
    <tr>
        <th>Visitor Name</th>
        <td><%= visitor.getVisitorName() %></td>
    </tr>
    <tr>
        <th>Purpose</th>
        <td><%= visitor.getPurpose() %></td>
    </tr>
    <tr>
        <th>Visit Date</th>
        <td><%= visitor.getVisitDate() %></td>
    </tr>
    <tr>
        <th>Contact Number</th>
        <td><%= visitor.getContactNo() %></td>
    </tr>
    <tr>
        <th>Remarks</th>
        <td><%= visitor.getRemarks() %></td>
    </tr>
</table>

<%
    } else {
%>

<h3>No Record Found</h3>

<%
    }
%>

<br><br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
