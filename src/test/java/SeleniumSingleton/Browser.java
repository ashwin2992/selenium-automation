package SeleniumSingleton;

import java.io.Serializable;

public class Browser implements Serializable {

	// 1. Private static instance of the class
	private volatile static Browser browser; // null
	
	// 2. Private constructor to prevent/avoid instantiation/object
	private Browser() {

		if (browser != null) { // handling reflection attack

			throw new IllegalStateException("object already exists");
		}
	}

	// 3. Public static getInstance method to provide access to the instance/object
	public static Browser getInstance() {
		if (browser == null) {
			synchronized (Browser.class) {
				if (browser == null) {

					browser = new Browser();
				}
			}
		}
		return browser;
	}

	// Individual public method of the class public void displayMesg() {
	public void displayMessage() {
		System.out.println("browser info");

	}
}
