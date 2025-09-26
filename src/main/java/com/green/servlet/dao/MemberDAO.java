package com.green.servlet.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.sql.DataSource;

import com.green.servlet.dto.Member;

public class MemberDAO {
	PreparedStatement stmt = null;
	ResultSet rs = null;

	DataSource ds;

	public void setDataSource(DataSource ds) {
		this.ds = ds;
	}

	public List<Member> selectList() throws Exception {

		Connection conn = null;
		try {
			conn = ds.getConnection();
			String sql = "select * from members order by mno asc";
			stmt = conn.prepareStatement(sql);
			rs = stmt.executeQuery();
			List<Member> members = new ArrayList<>();
			while (rs.next()) {
				members.add(new Member().setName(rs.getString("mname")).setEmail(rs.getString("email"))
						.setNo(rs.getInt("mno")).setCreatedDate(rs.getDate("cre_date"))
						.setModifiedDate(rs.getDate("mod_date")).setPassword(rs.getString("pwd")));
			}
			return members;
		} catch (Exception e) {
			throw e;
		} finally {
			try {if (rs != null) rs.close();} catch (Exception e) {}
			try {if (stmt != null) stmt.close();} catch (Exception e) {}
			try {if (conn != null) conn.close();} catch (Exception e) {}
		}

	}

	public int insert(Member member) throws Exception {
		
		Connection conn = null;
		try {
			conn = ds.getConnection();
			System.out.println(conn);
			stmt = conn.prepareStatement(
					"insert into members (email,pwd,mname,cre_date,mod_date) " + " values(?,?,?,now(),now())");
			stmt.setString(1, member.getEmail());
			stmt.setString(2, member.getPassword());
			stmt.setString(3, member.getName());
			int result = stmt.executeUpdate();
			return result;
		} catch (Exception e) {
			throw new ServletException();
		} finally {
			try {if (stmt != null)stmt.close();} catch (Exception e) {}
			try {if (conn != null)conn.close();} catch (Exception e) {}
		}
	}

	public Member selectOne(int no) throws Exception {
		Connection conn = null;
		try {
			Member member = null;
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			conn = ds.getConnection();
			System.out.println(conn);
			String sql = "select * from members where mno=" + no;
			stmt = conn.prepareStatement(sql);
			rs = stmt.executeQuery();
			if (rs.next()) {
				member = new Member().setName(rs.getString("mname")).setEmail(rs.getString("email"))
						.setNo(rs.getInt("mno")).setCreatedDate(rs.getDate("cre_date"))
						.setModifiedDate(rs.getDate("mod_date")).setPassword(rs.getString("pwd"));
			}
			return member;

		} catch (Exception e) {
			throw new ServletException();
		} finally {
			try {if (stmt != null) stmt.close();} catch (Exception e) {}
			try {if (conn != null) conn.close();} catch (Exception e) {}
		}
	}
	
	public int update(Member member) throws Exception{
		Connection conn=null;
		PreparedStatement stmt = null;
		try {
			conn = ds.getConnection();
			System.out.println(conn);
			stmt = conn.prepareStatement("update members set email=?,mname=?,mod_date=now() where mno=? ");
			stmt.setString(1, member.getEmail());
			stmt.setString(2, member.getName());
			stmt.setInt(3, member.getNo());
			int result = stmt.executeUpdate();
			return result;
		} catch (Exception e) {
			throw e;
		} finally {
			try {if(stmt!=null) stmt.close();} catch(Exception e) {}
			try {if(conn!=null) conn.close();} catch(Exception e) {}
		}
	}
	
	public Member exist(String email, String password) throws Exception{
		Connection conn = null;
		try {
			conn = ds.getConnection();
			Member member = null;
			String sql = "select * from members where email =? and pwd=?";
			stmt = conn.prepareStatement(sql);
			stmt.setString(1, email);
			stmt.setString(2, password);
			rs = stmt.executeQuery();	
			if(rs.next()) {
				email = rs.getString("email");
				String name = rs.getString("mname");
				member = new Member().setEmail(email).setName(name);
			}
			return member;
			
		}catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {if (rs != null) rs.close();} catch (Exception e) {}
			try {if (stmt != null) stmt.close();} catch (Exception e) {}
			try {if (conn != null) conn.close();} catch (Exception e) {}
		}
		return null;
	}
	
	public int delete(int no) throws Exception{
		Connection conn = null;
		try {
		
			conn = ds.getConnection();
			System.out.println(conn);
			String sql = "delete from members where mno=" + no;
			stmt = conn.prepareStatement(sql);
			int result = stmt.executeUpdate();
			return result;
		} catch (Exception e) {
			throw new ServletException();
		} finally {
			try {if(stmt!=null) stmt.close();} catch(Exception e) {}
			try {if(conn!=null) conn.close();} catch(Exception e) {}
		}
	}
}
