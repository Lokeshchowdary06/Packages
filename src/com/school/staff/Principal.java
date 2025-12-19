package com.school.staff;

public class Principal {
	private String principalName;
	private int experienceYears;
	public String getPrincipalName() {
		return principalName;
	}
	public void setPrincipalName(String principalName) {
		this.principalName = principalName;
	}
	public int getExperienceYears() {
		return experienceYears;
	}
	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}
	public void showPrincipalInfo()
	{
		System.out.println("Principal Name:(Mr/Ms) "+principalName);
		System.out.println("Experience of Principal: "+experienceYears+"Years");
	}
}
