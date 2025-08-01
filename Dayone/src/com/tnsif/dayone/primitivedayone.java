package com.tnsif.dayone;

public class primitivedayone {
	public static void main(String[]args) {
		//byte takes 1 bytes
		byte byteMax=126;
		byte byteMin=-128;
				System.out.println("Min range of byte is :"+byteMin);
				System.out.println("Max range of byte is :"+byteMax);
				
				//short 2 byte
				short shortMax= 32767;
		        short shortMin= -32768;
		        System.out.println("Min range of short is :"+shortMin);
				System.out.println("Max range of short is :"+shortMax);
				
		        //int 4 bytes
		        
		        int intMax=2147483647;
		        int intMin=	-2147483648;
		        System.out.println("Min range of int is :"+intMin);
				System.out.println("Max range of int is :"+intMax);
		        
		        
		        //long 8 bytes
		        long longMax=9223372036854775807L;
		        long longMin=-9223372036854775808L;
		        System.out.println("Min range of long is :"+longMin);
				System.out.println("Max range of long is :"+longMax);
	}


}
