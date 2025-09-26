package com.green.servlet.dto;

public class ScoreDTO {
	private int sno;
	private int math;
	private int korea;
	private int eng;
	private int total;
	private float avg;
	private String grade;
	public int getSno() {return sno;}
	public void setSno(int sno) {this.sno = sno;}
	public int getMath() {return math;}
	public void setMath(int math) {this.math = math;}
	public int getKorea() {return korea;}
	public void setKorea(int korea) {this.korea = korea;}
	public int getEng() {return eng;}
	public void setEng(int eng) {this.eng = eng;}
	public int getTotal() {return total;}
	public void setTotal(int total) {
		this.total = total;
	}
	public float getAvg() {
		return avg;
	}
	public void setAvg(float avg) {
		this.avg = avg;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	
	public String calcGrade(float avg) {
		String  grade="";
		if(avg>=90) grade="수";
		else if(avg>=80) grade="우";
		else if(avg>=80) grade="미";
		else if(avg>=80) grade="양";
		else grade="가";
		
		return grade;
	};
	
}
