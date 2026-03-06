  package stringClass_Inbuilt_Method;

public class String_equalIgnore {

	public static void main(String[] args) {
		
		String cv = "Weather is good";
		String nm = "weather is good";
        boolean gh = cv.equalsIgnoreCase(nm);
        System.out.println(gh);
	}

}
