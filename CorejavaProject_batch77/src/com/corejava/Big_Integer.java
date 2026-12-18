package com.corejava;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Big_Integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BigInteger bi =  new BigInteger("12365478652587412698745874587");
		BigInteger bi1 = new BigInteger("148742874126984298");
		
		BigInteger x= bi1.add(bi);
		System.out.println(" BIG INTEGER : "+x);
		
		BigDecimal bc = new BigDecimal("7415698741287416984568.247851258");
		BigDecimal bc1 = new BigDecimal("7426985269.358741258745");
		
		BigDecimal y= bc.multiply(bc1);
		System.out.println("BIG DECIMAL : "+y);
		
	}

}
