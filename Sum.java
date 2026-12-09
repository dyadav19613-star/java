//class Test{
//	 public static void main(String[]args) { 
//   System.out.println("hello");
//	}
//}
//_____________________________________________

//class Sub{
//	 public static void main(String[]args) { 
//	 int a=15;
//	 int b=5;
//	 int s;
//	 s=a-b;
//	System.out.println(s);		
// }
//}
//_______________________________________________

//class Add{
//	 public static void main(String[]args) {
//	int a=10;
//	int b=20,sum=0;
//	sum=a+b;
//	 	System.out.println(sum);		
//	}
//}
//________________________________________________

//class Sum{
//	 public static void main(String[]args) {
//	int a=10;
//	int b=20,s=0;
//	 s=a*b;
//	 	System.out.println(s);		
//	}
//}
//_________________________________________________

//class Sum{
//	 public static void main(String[]args) {
//	int n=1234;
//	int r=0;
//	while(n!=0)
//	{
//		r=n%10;
//		n=n/10;
//	 	System.out.println(r);
//	 }
//	}
//}
//___________________________________________________

//class Even{
//	 public static void main(String[]args) {
//	int n=20;
//	int i;
//	for(i=1;i<=20;i++)
//	{
//     if(i%2==0)
//		 	System.out.println(i);}		
//	}
//}
//____________________________________________________

//class Odd{
//	 public static void main(String[]args) {
//  int n=20;
//    int i;
//    for(i=1;i<=n;i++){
//   	if(i%2==1)
//	 	System.out.println(i);	
//	}	
//  } 
//}
//_____________________________________________________

//class Factors{
//	 public static void main(String[]args) {
//	 	int i,n=10;
//	for(i=1;i<=n/2;i++)
//	 	{
//	 		if(n%i==0)
//	 		System.out.println(i);}		
//	}
//}
//_______________________________________________________

//class Max{
//	 public static void main(String[]args) {
//		int n=583921;
//        int r,m=0;
//        while(n!=0)
//        {
//        	r=n%10;
//       	n=n/10;
//        	if(r>m)
//        	m=r;
//        }	
//        System.out.println(m);
//	}
//}
//_______________________________________________________

//class Table{
//	 public static void main(String[]args) {
//	 	int i;
//	 	int s=5,r;
//	 	for(i=1;i<=10;i++)
//	 	{
//	 	  r=s*i;
//	 	System.out.println(r);}		
//	}
//}
//_______________________________________________________

//class Small{
//	 public static void main(String[]args) { 
//	 int n=57389;
//	 int s,r;
//	 s=n%10;
//	 n=n/10;
//	 while(n!=0)
//	 {
//	 	r=n%10;
//	 	n=n/10;
//	 	if(r<s)
//	 		s=r;
//	 }
//	 	System.out.println(s);		
//	}
//}
//_______________________________________________________

//class Digit{
//	 public static void main(String args []) {
//	 int r,n=12345,s=0;
//	 while(n!=0)
//	 {
//	 	r=n%10;
//	 	n=n%10;
//	 	s=s+r;
//	 }
//	System.out.println(s);		
//	}
//}
//________________________________________________________

//class Revers{
//	 public static void main(String args []) {
//	 int r,s=0;
//	 int n=123456789;
//	 while(n!=0)
//	 {
//	 	r=n%10;
//	 	n=n/10;
//	 	s=s*10+r;
//	 } 
//	 	System.out.println(s);		
//	}
//}
//_________________________________________________________

//class Evenadd{ 
// public static void main(String args []) { 
//	 	int i,s=0;
//	 	int n=12345678;
//	 	while(n!=0)
//	 	{
//	 		i=n%10;
//	 		n=n/10;
//	 		if(i%2==0){
//	 			s=s+i;
//	 		}
//	 	}
//	 	System.out.println(s);		
//	}
//}
//__________________________________________________________

//class Oddadd{
//       public static void main(String args []) { 
//	 	int i,s=0;
//	 	int n=12345678;
//	while(n!=0)
//	 	{
//	 		i=n%10;
//	 		n=n/10;
//	 		if(i%2==1){
//	 			s=s+i;
//	 		}
//  	}
//	 	System.out.println(s);		
//	}
//}
//__________________________________________________________

//class Palindrome{
//	 public static void main(String args []) {
//	 int i,r=0,t;
//	 int n=121;
//	 t=n;
//	 while(n!=0)
//	 {
//	 	i=n%10;
//	 	n=n/10;
//	 	r=r*10+i;
//	 }  
//	 if(t==r)
//	 	System.out.println("Palindrome");
//	 	else 
//	 	System.out.println("not Palindrome");		
//	}
//}
//___________________________________________________________

//class Perfect{
//	 public static void main(String args []) {
//	 	int i,s=0;
//	 	int n=28;
//	 	for(i=1;i<n;i++)
//	 	{
//	 		if(n%i==0)
//	 		s=s+i;
//	 	}
//	 	if(s==n)
//	 	System.out.println("is perfect");
//	 	else
//	 	System.out.println("not perfect");		
//	}
//}
//______________________________________________________________

//class Prime{
//	 public static void main(String args []) {
//	 	int i,s=0,r=1;
//	 	int n=19;
//	 	for(i=2;i<n;i++)
//	 	{
//	 		if(n%i==0) 
//	 		{ 
//	 		s=1;
//	 	   break;}
//	 	}
//	 	if(s==r)
//	 	System.out.println("is not prime");
//	 	else
//	 	System.out.println("is prime");		
//	}
//}
//______________________________________________________________

//class Greater{
//	 public static void main(String args []) { 
//	 	int a=10;
//	 	int b=20;
//	 	System.out.println(a<b);		
//	}
//}
//_____________________________________________________________

//class Small{
//	 public static void main(String[]args) {
//	 	int s=100;
//	 	int t=20;
//	 	System.out.println(s>t);		
//	}
//}
//______________________________________________________________

//class Character{
//	 public static void main(String args []) {  
//	String s=" hello hi how are you? ";
//	 	char ch =s.charAt(11);
//	 	System.out.println(ch);
// 	}
//  }
//_____________________________________________________________
// class Number{
//	 public static  void main(String args []) { 
//	 	int i;
//	 	for(i=1;i<=10;i++){ 
//	 	System.out.println(i);	}	
//	}
//}
//_____________________________________________________________

// class Revers{
//	 public static void main(String args []) { 
//	 	int i;
//	 	for(i=10;i>=1;i--){ 
//	 	System.out.println(i);}		
//	}
//}
//______________________________________________________________

//class Word{
//	    public static void main(String[] args) {
//	 	String s = "hello hi how are you? ";
//	 	String s2=revWord(s);	 
//	 	System.out.println(s2);	 	
//	}
//	public static String revWord(String str){
//		String s[]=str.split(" ");

//         int si=0,li=s.length-1; 
//		while(si<li)
//		{
//			String c=s[si];
//			s[si]=c;			
//			si++;
//			li--;
//		}
//		String s1="";
//		for(int i=0;i<s.length;i++)
//		{
//			s1=s[i]+" "+s1;
//		}
//		//System.out.println("solved");
//		return s1;		
//	} 
//}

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
         al.add(1,60);
   System.out.println(al);
	
	}
}








