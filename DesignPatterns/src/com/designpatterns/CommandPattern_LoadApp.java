package com.designpatterns;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

//Command interface
interface LoanCommand {
	void execute();
}

//Receiver class
class LoanService {
	public void approveLoan(String loanId) {
		System.out.println("Loan Approved: " + loanId);
	}

	public void rejectLoan(String loanId) {
		System.out.println("Loan Rejected: " + loanId);
	}
}

//Concrete command classes
class ApproveLoanCommand implements LoanCommand {
	private LoanService service;
	private String loanId;

	public ApproveLoanCommand(LoanService service, String loanId) {
		this.service = service;
		this.loanId = loanId;
	}

	public void execute() {
		service.approveLoan(loanId);
	}
}

class RejectLoanCommand implements LoanCommand {
	private LoanService service;
	private String loanId;

	public RejectLoanCommand(LoanService service, String loanId) {
		this.service = service;
		this.loanId = loanId;
	}

	public void execute() {
		service.rejectLoan(loanId);
	}
}

//Invoker class
class LoanWorkflowEngine {
	private List<LoanCommand> commands = new ArrayList<>();

	public void addCommand(LoanCommand command) {
		commands.add(command);
	}

	public void processCommands() {
		for (LoanCommand command : commands) {
			command.execute();
		}
		commands.clear();
	}
}

public class CommandPattern_LoadApp {
	public static void main(String[] args) {
		
		// Usage example
		LoanService service = new LoanService();
		LoanWorkflowEngine engine = new LoanWorkflowEngine();

		engine.addCommand(new ApproveLoanCommand(service, "LN001"));
		engine.addCommand(new RejectLoanCommand(service, "LN002"));

		engine.processCommands();
	}
}




