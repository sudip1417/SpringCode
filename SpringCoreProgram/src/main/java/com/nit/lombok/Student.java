package com.nit.lombok;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Student {

	private int studentId;
	private String studentName;
	private Address address;
	
}
