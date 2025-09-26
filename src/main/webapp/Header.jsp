<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.green.servlet.dto.Member" %>

<%
    // 세션에 로그인한 사용자 정보가 있다고 가정
    Member member = (Member)session.getAttribute("member");
%>

<div style="background-color:#00008b; color:#ffffff; height:20px; padding:5px;">
    그린아카데미
    <% if(member != null && member.getEmail() != null){ %>
        <span style="float:right">
            <%= member.getName() %>
             <a style="color: white" href="/auth/logout">로그아웃</a>
        </span>
    <% } %>
</div>