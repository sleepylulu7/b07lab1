import java.io.File;

public class Driver {
	
	public static void main(String [] args) {
		
		double[] p1coeffs = {2,-3,1};
		int[] p1powers = {2,1,0};
		double[] p2coeffs = {3.2,5,4,8};
		int[] p2powers = {0,4,2,3};
		
		Polynomial p1 = new Polynomial(p1coeffs, p1powers);
		System.out.println(p1.evaluate(2)); // Expected: 3
		
		Polynomial p2 = new Polynomial(p2coeffs, p2powers);
		Polynomial sum = p2.add(p1);
		System.out.println(sum.evaluate(3)); // Expected: 670.2
		
		double[] p3coeffs = {3,1};
		int[] p3powers = {1,0};
		double[] p4coeffs = {4,-1};
		int[] p4powers = {2,1};
		
		Polynomial p3 = new Polynomial(p3coeffs, p3powers);
		Polynomial p4 = new Polynomial(p4coeffs, p4powers);
		Polynomial product = p3.multiply(p4);
		
		double[] p5coeffs = {1,1};
		int[] p5powers = {1,0};
		double[] p6coeffs = {1,-1};
		int[] p6powers = {1,0};
		
		Polynomial p5 = new Polynomial(p5coeffs, p5powers);
		Polynomial p6 = new Polynomial(p6coeffs, p6powers);
		Polynomial dos = p6.multiply(p5);
		
		double[] p7coeffs = {6,0,0,5};
		int[] p7powers = {0,1,2,3};
		double[] p8coeffs = {0,-2,0,0,-9};
		int[] p8powers = {0,1,2,3,4};
		Polynomial p7 = new Polynomial(p7coeffs, p7powers);
		Polynomial p8 = new Polynomial(p8coeffs, p8powers);
		Polynomial s = p7.add(p8);
		
		File file = new File("file.txt");
		Polynomial filePoly = new Polynomial(file);
		
		p1.saveToFile("gg.txt");
	}
	
}