package basic;

public class Operators {

	public static void main(String[] args) {
		
		
		System.out.println("Arthimetic Operators");
		int a=10;
		int b=20;
	    System.out.println(a+b);
	    System.out.println(a-b);
	    System.out.println(a/b);
	    System.out.println(a*b);
	    System.out.println(a%b);
	    
	    
	    System.out.println("Unary Operators");
	    
	    int c=5;
	    int d=6;
	    
	    System.out.println(++c + d--); //pre-increment and post-decrement
	    System.out.println(c);
	    System.out.println(++c + ++d); // pre-increment and pre-increment
	    System.out.println(d);
	    
	    System.out.println("Conditional Operators");
	    int g=30;
	    int h=40;
	    System.out.println(g>h);//false
	    System.out.println(g<h);//true
	    System.out.println(g>=h);//false
	    System.out.println(g<=h);//true
	    System.out.println(g==h);//false
	    System.out.println(g!=h);//true
	    
	    System.out.println("Logical Operators");
	    int s=50;
	    int t=60;
	    int u=45;
	    System.out.println(s>t && s<t);
	    System.out.println(s<u && t<u);
	    System.out.println(t>u || s<t);
	    
	    

	}

}
