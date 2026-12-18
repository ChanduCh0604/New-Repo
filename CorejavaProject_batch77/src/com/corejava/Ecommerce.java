package com.corejava;
import java.util.*;

public class Ecommerce {

	static int x =2;
	int y=3 ;
	static {
		x*=4;
	}
	{
		y+=x;
		x++;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Ecommerce e = new Ecommerce();
		Ecommerce e1 = new Ecommerce();
		System.out.println(x+" "+e.y+" "+e1.y);
		
	}

}

// prices = [8 4 6 2 3]
//otuput = [4 2 4 2 3]