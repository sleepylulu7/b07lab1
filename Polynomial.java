import java.lang.Math;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.HashMap;

public class Polynomial {
	private static double epsilon = 0.001; // For imprecise floating-point arithmetic
	
	private double[] coeffs;
	private int[] powers;

	public Polynomial() {
		coeffs = new double[0];
		powers = new int[0];
	}

	public Polynomial(double[] coeffs, int[] powers) {
		int len = 0;
		for (int i = 0; i < coeffs.length; i++) { // Count num of nonzero coeffs
			if (Math.abs(coeffs[i]) >= epsilon) {
				len += 1;
			}
		}
		
		this.coeffs = new double[len];
		this.powers = new int[len];
		
		int j = 0;
		for (int i = 0; i < coeffs.length; i++) {
			if (Math.abs(coeffs[i]) >= epsilon) { // If nonzero coeff
				this.coeffs[j] = coeffs[i];
				this.powers[j] = powers[i];
				j += 1;
			}
		}
	}
	
	public Polynomial(File file) {
		try {
			Scanner input = new Scanner(file);
			String textPoly = input.nextLine().trim(); // Polynomial string without newline
			textPoly = textPoly.replaceAll("-","\\+-"); // Replace - with +- so we can split by +
			
			String[] terms = textPoly.split("\\+");
			
			HashMap<Integer, Double> powerToCoeff = new HashMap<Integer, Double>();
			
			for (String term : terms) {
				if (!term.contains("x")) { // Constant term
					if (powerToCoeff.get(0) == null) { // If power hasn't been seen yet
						powerToCoeff.put(0, Double.parseDouble(term));
					} else { // Power has been seen already
						powerToCoeff.put(0, powerToCoeff.get(0) + Double.parseDouble(term));
					}
				} else { // x power term
					String[] components = term.split("x");
					int power = Integer.parseInt(components[1]);
					double coeff;
					
					if (components[0].equals("")) { // No coefficient
						coeff = 1;
					} else {
						coeff = Double.parseDouble(components[0]);
					}
					
					if (powerToCoeff.get(power) == null) { // If power hasn't been seen yet
						powerToCoeff.put(power, coeff);
					} else { // Power has been seen already
						powerToCoeff.put(power, powerToCoeff.get(power) + coeff);
					}
				}
			}
			
			int len = 0; // Length of polynomial
			for (int power : powerToCoeff.keySet()) {
				if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
					len += 1;
				}
			}
			
			if (len == 0) {
				// Empty polynomial
				this.coeffs = new double[0];
				this.powers = new int[0];
			} else {
				// Coeffs and power arrays for polynomial
				this.coeffs = new double[len];
				this.powers = new int[len];
				
				// Initialize coeffs and powers
				int i = 0;
				for (int power : powerToCoeff.keySet()) {
					if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
						this.coeffs[i] = powerToCoeff.get(power);
						this.powers[i] = power;
						i += 1;
					}
				}
			}
		} catch (IOException e) {
			System.out.println("Failed to read file.");
		}
	}
	
	public void saveToFile(String path) {
		String textPoly = "";
		
		for (int i = 0; i < coeffs.length; i++) {
			
			if (textPoly.equals("")) { // First term of polynomial
				if (coeffs[i] == 1) {
					; // Do nothing (coeff 1 is implicit)
				} else if (coeffs[i] == -1) {
					textPoly += "-";
				} else {
					textPoly += coeffs[i];
				}
			} else { // Non-first term of polynomial
				if (coeffs[i] == -1) {
					textPoly += "-";
				} else if (coeffs[i] == 1) {
					textPoly += "+";
				} else if (coeffs[i] < 0) {
					textPoly += coeffs[i];
				} else if (coeffs[i] > 0) {
					textPoly += "+" + coeffs[i];
				} else {
					continue; // Zero coefficient
				}
			}
			
			if (powers[i] == 0) { // Constant term
				if (coeffs[i] == 1 || coeffs[i] == -1) {
					textPoly += "1";
				}
			} else { // Variable term
				textPoly += "x";
				if (powers[i] != 1) {
					textPoly += powers[i];
				}
			}
			
		}
		
		try {
			FileWriter writer = new FileWriter(path);
			writer.write(textPoly);
			writer.close();
		} catch (IOException e) {
			System.out.println("Failed to write to file.");
		}
	}
	
	public void print() {
		for (int i = 0; i < coeffs.length; i++) {
			System.out.print(coeffs[i]+ "x" + powers[i] + " ");
		}
		System.out.println();
	}

	public Polynomial add(Polynomial second) {
		// For the sum polynomial
		HashMap<Integer, Double> powerToCoeff = new HashMap<Integer, Double>();
		
		for (int i = 0; i < coeffs.length; i++) { // Go thru first polynomial
			if (powerToCoeff.get(powers[i]) == null) { // If power hasn't been seen yet
				powerToCoeff.put(powers[i], coeffs[i]);
			} else { // Power has been seen already
				powerToCoeff.put(powers[i], powerToCoeff.get(powers[i]) + coeffs[i]);
			}
		}
		
		for (int i = 0; i < second.coeffs.length; i++) { // Go thru second polynomial
			if (powerToCoeff.get(second.powers[i]) == null) { // If power hasn't been seen yet
				powerToCoeff.put(second.powers[i], second.coeffs[i]);
			} else { // Power has been seen already
				powerToCoeff.put(second.powers[i], powerToCoeff.get(second.powers[i]) + second.coeffs[i]);
			}
		}
		
		int len = 0; // Length of sum polynomial
		for (int power : powerToCoeff.keySet()) {
			if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
				len += 1;
			}
		}
		
		if (len == 0) {
			Polynomial sum = new Polynomial(); // Empty polynomial
			return sum;
		}
		
		// Coeffs and power arrays for sum polynomial
		double[] sumCoeffs = new double[len];
		int[] sumPowers = new int[len];
		
		// Initialize sumCoeffs and sumPowers
		int i = 0;
		for (int power : powerToCoeff.keySet()) {
			if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
				sumCoeffs[i] = powerToCoeff.get(power);
				sumPowers[i] = power;
				i += 1;
			}
		}
		
		Polynomial sum = new Polynomial(sumCoeffs, sumPowers);
		return sum;
	}
	
	public Polynomial multiply(Polynomial second) {
		// For the product polynomial
		HashMap<Integer, Double> powerToCoeff = new HashMap<Integer, Double>();
		
		// i = this polynomial, j = second polynomial
		for (int i = 0; i < coeffs.length; i++) {
			for (int j = 0; j < second.coeffs.length; j++) {
				double productCoeff = coeffs[i] * second.coeffs[j];
				int productPower = powers[i] + second.powers[j];
				
				if (powerToCoeff.get(productPower) == null) { // If power hasn't been seen yet
					powerToCoeff.put(productPower, productCoeff);
				} else { // Power has been seen already
					powerToCoeff.put(productPower, powerToCoeff.get(productPower) + productCoeff);
				}
			}
		}
		
		int len = 0; // Length of product polynomial
		for (int power : powerToCoeff.keySet()) {
			if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
				len += 1;
			}
		}
		
		if (len == 0) {
			Polynomial product = new Polynomial(); // Empty polynomial
			return product;
		}
		
		// Coeffs and power arrays for product polynomial
		double[] productCoeffs = new double[len];
		int[] productPowers = new int[len];
				
		// Initialize productCoeffs and productPowers
		int i = 0;
		for (int power : powerToCoeff.keySet()) {
			if (Math.abs(powerToCoeff.get(power)) >= epsilon) { // If coeff is nonzero
				productCoeffs[i] = powerToCoeff.get(power);
				productPowers[i] = power;
				i += 1;
			}
		}
		
		Polynomial product = new Polynomial(productCoeffs, productPowers);
		return product;
	}

	public double evaluate(double input) {
		double output = 0;

		for (int i = 0; i < coeffs.length; i++) {
			output += coeffs[i] * Math.pow(input, powers[i]);
		}

		return output;
	}

	public boolean hasRoot(double input) {
		return this.evaluate(input) < epsilon; // Floating-point number imprecise
	}
}