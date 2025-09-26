package com.green.servlet.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.green.servlet.dao.MemberDAO;

@SuppressWarnings("serial")
@WebServlet("/member/delete")
public class MemberDeleteServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("여기는 memberdelete service이다");
		Connection conn = null;
		Statement stmt = null;
		
		
		int r = Integer.parseInt(request.getParameter("no"));
		try {
			ServletContext sc = this.getServletContext();
			MemberDAO memberDao = (MemberDAO) sc.getAttribute("memberDao");
			int v = memberDao.delete(r);
			if(v>0) response.sendRedirect("/member/list");
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}

}
