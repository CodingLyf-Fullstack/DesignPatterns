package com.designpatterns;

import java.lang.reflect.Constructor;

class AppConfig {

	private static AppConfig instance = new AppConfig();

	/**
	 * Fix for Reflection:
	 * 
	 * If you uncomment it, it throws exception saying, Caused by: java.lang.RuntimeException: Use getInstance()
	 * We should use this constructor to avoid breaking by reflection 
	 */
//    private AppConfig() {
//        if (instance != null) {
//        	 throw new RuntimeException("Use getInstance()");
//        }
//    }

	private AppConfig() {
	}

	public static AppConfig getInstance() {
		return instance;
	}
}

public class BreakSingleton_Reflection {
	public static void main(String[] args) {

		try {
			Constructor<AppConfig> constructor = AppConfig.class.getDeclaredConstructor();

			constructor.setAccessible(true);

			AppConfig obj1 = constructor.newInstance();
			AppConfig obj2 = constructor.newInstance();

			//When objects are different, two different hashcodes will be printed
			System.out.println(obj1.hashCode());
			System.out.println(obj2.hashCode());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
