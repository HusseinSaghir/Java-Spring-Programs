package edu.wccnet.hsaghir.DI_XML_Demo;

import org.springframework.stereotype.Component;

@Component
public class CommunityCollegeService implements CollegeService {

	public String getService(String collegeName) {
		// TODO Auto-generated method stub
		return collegeName + " is a 2 year community college.";
	}

}
