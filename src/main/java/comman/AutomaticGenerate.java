package comman;

import org.apache.maven.surefire.shared.lang3.RandomStringUtils;

public class AutomaticGenerate {

	public static String  rendomString() {
		String genrateString  =RandomStringUtils.randomAlphabetic(5);
		return genrateString;
	}
}
