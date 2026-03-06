package stringClass_Inbuilt_Method;

public class String_Starts__Endswith {

	public static void main(String[] args) {
		
	String name1 = "Rohan is Actor";
	boolean FD = name1.startsWith("Actor");
	boolean fg = name1.endsWith("Actor");
	
	
	String name2= "Nima came to house";
	boolean gb =name2.startsWith("nima");
	boolean hg = name2.endsWith("house");
	
	String name3 ="Raha is typing ";
	boolean verb = name3.startsWith("typing");
	boolean bb = name3.endsWith("Raha");
	
	String name4 = "Today is Wednesday";
	boolean raha1 =name4.endsWith("wednesday");

	System.out.println(FD);
	System.out.println(fg);
	System.out.println(gb);
	System.out.println(hg);
	System.out.println(verb);
	System.out.println(bb);
	System.out.println(raha1);
			
	}

}
