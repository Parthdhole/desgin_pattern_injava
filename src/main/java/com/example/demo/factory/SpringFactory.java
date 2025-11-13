package com.example.demo.factory;

import org.springframework.aop.AfterReturningAdvice;

import com.example.demo.services.DocumentService;
import com.example.demo.services.ExcelService;
import com.example.demo.services.PdfService;

public class SpringFactory {
	
public static DocumentService getObject(String type)
  {
	  if(type.equals("pdf"))
		  return new PdfService();
	  
	  if(type.equals("excel"))
		  return new ExcelService();
	  
	 return null; 
  }
	
 
 }
