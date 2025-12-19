package com.school.app;
import com.school.staff.Principal;
import com.school.management.School;

public class SchoolApp {
	public static void main(String[] args) {
		Principal p = new Principal();
		p.setPrincipalName("Sumanth");
		p.setExperienceYears(10);
		School s = new School();
		s.setLocation("Vizianagaram");
		s.setName("Chanakya Public School");
		p.showPrincipalInfo();
		s.showSchoolInfo();
	}
}
