package com.designpatterns;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Config implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static Config instance = new Config();

	private Config() {
	}

	public static Config getInstance() {
		return instance;
	}

	/**
	 * Fix for serialization, If you uncomment it, then two hashcodes display same
	 * number, means they both are same references
	 */
//	private Object readResolve() {
//	    return instance;
//	}

}

public class BreakSingleton_Serialization {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		Config c1 = Config.getInstance();
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("a.obj"));
		out.writeObject(c1);

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("a.obj"));
		Config c2 = (Config) in.readObject();

		////When objects are different, two different hashcodes will be printed
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());

	}
}
