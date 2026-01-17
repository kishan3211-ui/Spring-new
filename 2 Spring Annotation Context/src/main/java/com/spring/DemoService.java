package com.spring;


      public class DemoService{
    	  
    	  String demoMessage;

		public String getDemoMessage() {
			return demoMessage;
		}

		public void setDemoMessage(String demoMessage) {
			this.demoMessage = demoMessage;
		}
    	  
    	  public void printDemoMessage() {
    		  
    		  System.out.println("1 message :"+demoMessage);
    		  
    	  }
    	  
      }
     