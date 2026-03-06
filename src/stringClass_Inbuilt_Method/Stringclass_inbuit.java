package stringClass_Inbuilt_Method;

public class Stringclass_inbuit {

	public static void main(String[] args) {
		// start with
		String country ="I live in usa";
        boolean x =country.startsWith("usa");
        System.out.println(x);
	
      String color = "I like white";
      boolean y = color.endsWith("white");
      System.out.println(y);
      
      String vv = "Rose is pink";
      String cc ="rose is pink";
      boolean bb = vv.equalsIgnoreCase(cc);
      System.out.println(bb);
      
      String zz ="Dhaka";
      char ff = zz.charAt(3);
      System.out.println(ff);
      
      String uu ="I am mafia don";
      boolean hh =uu.contains("Mafia");
      System.out.println(hh);
}
}
