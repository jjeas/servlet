package com.green.servlet.dto;

public class UserDTO {
	private int math;
	private int korea;
	private int eng;
	private int total;
	private float avg;
	private String grade;
	
	public int getMath() {
		return math;
	}
	public UserDTO setMath(int math) {
		this.math = math;
		return this;
	}
	public int getKorea() {
		return korea;
	}
	public UserDTO setKorea(int korea) {
		this.korea = korea;
		return this;
	}
	public int getEng() {
		return eng;
	}
	public UserDTO setEng(int eng) {
		this.eng = eng;
		return this;
	}
	public int getTotal() {
		return total;
	}
	public UserDTO setTotal(int total) {
		this.total = total;
		return this;
	}
	public float getAvg() {
		return avg;
	}
	public UserDTO setAvg(float avg) {
		this.avg = avg;
		return this;
	}
	public String getGrade() {
		return grade;
	}
	public UserDTO setGrade(String grade) {
		this.grade = grade;
		return this;
	}

}
