package com.designpatterns;


/** Handler */
interface LoggerHanlder {
	void setNextHandler(LoggerHanlder nextHandler);

	void handleRequest(String level);
}

class InfoLogger implements LoggerHanlder {
	
	LoggerHanlder nextHandler;

	@Override
	public void setNextHandler(LoggerHanlder nextHandler) {
		this.nextHandler = nextHandler;
	}

	@Override
	public void handleRequest(String level) {
		if("INFO".equals(level)) {
			System.out.println("Info logger");
		} else {
			this.nextHandler.handleRequest(level);
		}
	}
	
}

class DebugLogger implements LoggerHanlder {
	
	LoggerHanlder nextHandler;

	@Override
	public void setNextHandler(LoggerHanlder nextHandler) {
		this.nextHandler = nextHandler;
	}

	@Override
	public void handleRequest(String level) {
		if("DEBUG".equals(level)) {
			System.out.println("DEBUG logger");
		} else if(this.nextHandler != null){
			this.nextHandler.handleRequest(level);
		} else {
			System.out.println("No Handler found");
		}
	}
	
}
public class ChainOfResponsibility {
	
	public static void main(String[] args) {
		LoggerHanlder info  = new InfoLogger();
		LoggerHanlder debug  = new DebugLogger();
		
		info.setNextHandler(debug);
		info.handleRequest("DEBUG");
		info.handleRequest("ERROR");
	}
}
