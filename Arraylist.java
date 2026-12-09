
import java .util.ArrayList;
class ArrayDemo21{
	public static void main(String [] args){
		ArrayList al =  new ArrayList();
		al.add(10);
		al.add(50);
		al.add(90);
		al.add(30);
        al.add(10);
        al.add(null);

   System.out.println(al.isEmpty());
    System.out.println(al);
     System.out.println(al.isEmpty());
     System.out.println(al.contains(30));
     System.out.println(al.get(2));
      System.out.println(al.set(0,50));
         al.add(1,6000);
   System.out.println(al);
	
	}
}
