package com.green.servlet.controller;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.green.servlet.dto.Member;
import com.green.servlet.dto.UserDTO;

@SuppressWarnings("serial")
@WebServlet("/user/list")
public class ScoreListServlet extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("여기는 memberlist service이다");
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		List<UserDTO> users = new ArrayList<>();
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/jdbcdb?serverTimezone=Asia/Seoul&useSSL=false&characterEncoding=UTF-8","root","1234"
					);
			System.out.println(conn);
			stmt = conn.createStatement();
			rs=stmt.executeQuery("select * from users order by sno asc");
			response.setContentType("text/html; charset=UTF-8");
			while(rs.next()) {
				users.add(
						new UserDTO().setMath(rs.getInt("math"))
						.setKorea(rs.getInt("korea"))
						.setEng(rs.getInt("eng"))
						.setTotal(rs.getInt("total"))
						.setAvg(rs.getFloat("avg"))
						.setGrade(rs.getString("grade"))
						);
			}
			request.setAttribute("users", users);
			RequestDispatcher rd = request.getRequestDispatcher("/member/userlist.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			throw new ServletException();
		}
	}
}
