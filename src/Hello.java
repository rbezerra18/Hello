import java.util.ArrayList;

public class Hello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String hello = "Hello World!";
		System.out.println(hello);
		
		ArrayList<String> list = new ArrayList<String>() ;

		list.add("alpha");
		list.add("bravo");
		list.add("charlie");
		list.add("delta");
		list.add("echo");

		for ( String name : list ) {
		    System.out.println( name );
		}
		
		String str1 = "held";
		String str2;
		
		str2 = str1.substring(0,2);
		str2 = str2 + "ra";
		str2 = str2.concat(str1.substring(2,4));
		
		System.out.println(str2);
	}

}