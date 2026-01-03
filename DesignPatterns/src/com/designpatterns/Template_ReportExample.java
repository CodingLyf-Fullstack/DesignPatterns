// Handler
package com.designpatterns;

//Template
abstract class ReportExporter {

	public final void export() {
		fetchData();
		formatData();
		writeFile();
	}

	void fetchData() {
		System.out.println("Fetching data from DB");
	}

	abstract void formatData(); // Varies based on report type

	void writeFile() {
		System.out.println("Writing file to disk");
	}
}

//Concrete Templates
class PdfExporter extends ReportExporter {
	void formatData() {
		System.out.println("Formatting data to PDF");
	}
}

class ExcelExporter extends ReportExporter {
	void formatData() {
		System.out.println("Formatting data to Excel");
	}
}

//Client
public class Template_ReportExample {
	public static void main(String[] args) {
		ReportExporter pdf = new PdfExporter();
		pdf.fetchData();
		pdf.formatData();
		pdf.export();

		ReportExporter excel = new ExcelExporter();
		excel.fetchData();
		excel.formatData();
		excel.export();
	}
}
