import java.lang.Math;
public class Polynomial {
	private double[] coeffs;

	public Polynomial() {
		coeffs = new double[1];
		coeffs[0] = 0;
	}

	public Polynomial(double[] coeffs) {
		int len = coeffs.length;
		this.coeffs = new double[len];
		for (int i = 0; i < len; i++) {
			this.coeffs[i] = coeffs[i];	
		}
	}

	public Polynomial add(Polynomial second) {
		int len = Math.max(coeffs.length, second.coeffs.length);
		double[] sum_coeffs = new double[len];

		for (int i = 0; i < len; i++) {
			if (i < coeffs.length && i < second.coeffs.length) {
				sum_coeffs[i] = coeffs[i] + second.coeffs[i];
			} else if (i < coeffs.length) {
				sum_coeffs[i] = coeffs[i];
			} else { // i < second.coeffs.length
				sum_coeffs[i] = second.coeffs[i];
			}
		}

		Polynomial sum = new Polynomial(sum_coeffs);
		return sum;
	}

	public double evaluate(double input) {
		double output = 0;

		for (int i = 0; i < coeffs.length; i++) {
			output += coeffs[i] * Math.pow(input, i);
		}

		return output;
	}

	public boolean hasRoot(double input) {
		return this.evaluate(input) == 0;	
	}
}