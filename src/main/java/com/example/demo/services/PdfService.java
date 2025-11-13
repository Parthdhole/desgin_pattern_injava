package com.example.demo.services;

public class PdfService implements DocumentService   {

//	@Override
//	public void readData() {
//		// TODO Auto-generated method stub
//		System.out.println(" read the data from db");
//	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println(" processing the data from pdf");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println(" print the data from pdf");
		return "pdf";
	}


	

}
