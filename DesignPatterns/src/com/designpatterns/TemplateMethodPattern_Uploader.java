package com.designpatterns;

import java.io.File;
import java.util.AbstractList;

abstract class FileUploader {

	public final void upload(File file) { // Template Method
		validate(file);
		convert(file);
		doUpload(file); // subclass specific
		log(file);
	}

	void validate(File file) {
		System.out.println("Validating file");
	}

	void convert(File file) {
		System.out.println("Converting file");
	}

	abstract void doUpload(File file); // step that varies

	void log(File file) {
		System.out.println("Upload logged");
	}
}

class S3Uploader extends FileUploader {
	@Override
	void doUpload(File file) {
		System.out.println("Uploading to AWS S3");
	}
}

class GCPUploader extends FileUploader {
	@Override
	void doUpload(File file) {
		System.out.println("Uploading to Google Cloud");
	}
}

class TemplateMethodPattern_Uploader {
	public static void main(String[] args) {
		FileUploader uploader = new S3Uploader();
		uploader.upload(new File("test.txt"));

		uploader = new GCPUploader();
		uploader.upload(new File("test.txt"));
	}
}
