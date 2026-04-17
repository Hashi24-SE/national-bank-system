<%@ page import="com.bank.core.dto.AccountDTO" %>
<%
  AccountDTO acc = (AccountDTO) request.getAttribute("account");
%>
<html>
<body>
<h2>Account Info</h2>
<p>Account Number: <%= acc.getAccountNumber() %></p>
<p>Balance: <%= acc.getBalance() %></p>
</body>
</html>
