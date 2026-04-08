package org.java.basic.qa;

public class PojoClassStud {
	private int studid;
	private String studname;
	private String course;
	private float fee;
	private String studclass;
	
	public PojoClassStud()
	{
		
	}
	
	public PojoClassStud(int studid, String studname, String course, float fee, String studclass)
	{
		this.studid = studid;
		this.studname = studname;
		this.course= course;
		this.fee = fee;
		this.studclass=studclass;
	}
	public int getStudid()
	{
		return studid;
	}
	public void setStudid(int studid)
	{
		this.studid=studid;
	}
	public String getstudname()
	{
		return studname;
	}
	public void setstudname(String studname)
	{
		this.studname=studname;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public float getFee() {
		return fee;
	}

	public void setFee(float fee) {
		this.fee = fee;
	}

	public String getStudclass() {
		return studclass;
	}

	public void setStudclass(String studclass) {
		this.studclass = studclass;
	}

	@Override
	public String toString() {
		return "PojoClassStud ["
				+ "Student Id=" + studid + ", "
						+ "Student Name=" + studname + ", "
								+ "Course=" + course + ", "
										+ "Fee=" + fee
				+ ", "
				+ "Student Class=" + studclass + "]";
	}
	
}
