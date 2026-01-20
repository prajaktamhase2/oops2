package oops;

public class WrapperClass {

	public static void main(String[] args) {
		int a =10;
		System.out.println("a" +a);
		
		//Integer i=new Integer(10);
		Integer i =Integer.valueOf(10);
        System.out.println("i "+i);
        
        //bOXING - CONVERTING PRIMITIVE DATA TYPE INTO ITS CORRESPONDING WRAPPER CLASS OBJECT
        // AUTO BOXING - AUTOMATICALLY CONVERTING PRIMITIVE DATA TYPE INTO ITS CORRESPONDING WRAPPER CLASS OBJECT BY JAVA COMPILER
         int n1=14;
         Integer n2=n1;
        
        
        
        //UNBOXING - CONVERTING WRAPPER CLASS OBJECT BACK TO ITS CORRESPONDING PRIMITIVE DATA TYPES
        // AUTO UNBOXING-AUTOMATICALLY converting WRAPPER CLASS OBJECT BACK TO ITS CORRESPONDING PRIMITIVE DATA TYPES BY JAVA COMPILER.
         Integer n3=Integer.valueOf(44);
         int n4=n3;//auto unboxing
         
         int n5=n3.intValue();//unboxing
	}

}
