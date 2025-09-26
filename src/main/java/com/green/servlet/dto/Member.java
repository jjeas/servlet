package com.green.servlet.dto;

import java.util.Date;

public class Member {
	
	protected int no;
	protected String name;
	protected String email;
	protected String password;
	protected Date createdDate;
	protected Date modifiedDate;
	
	public int getNo() {return this.no;}
	public String getName() {return this.name;}
	public String getEmail() {return this.email;}
	public String getPassword() {return this.password;}
	public Date getCreatedDate() {return this.createdDate;}
	public Date getModifiedDate() {return this.modifiedDate;}
	
	public Member setNo(int no) {
		this.no=no;
		return this;
	}
	public Member setName(String name) {
		this.name = name;
		return this;
	}
	public Member setEmail(String email) {
		this.email = email;
		return this;
	}
	public Member setPassword(String password) {
		this.password = password;
		return this;
	}
	public Member setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
		return this;
	}
	public Member setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
		return this;
	}
	
	@Override
	public String toString() {
		return "Member [no=" + no + ", name=" + name + ", email=" + email + ", password=" + password + ", createdDate="
				+ createdDate + ", modifiedDate=" + modifiedDate + "]";
	}
}
