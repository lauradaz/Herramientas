package paquete;

import org.apache.commons.math3.util.CombinatoricsUtils;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   long combinaciones = CombinatoricsUtils.binomialCoefficient(5,2);
           System.out.println("5 sobre 2= "+ combinaciones);
       }

	}


