package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	double[] Coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		Coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		Coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		int i = this.Coefficients.length -1;
		while (this.Coefficients[i] == 0 && i > 0) {
			i--;
			
		}
		return i;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if (n >= this.Coefficients.length) {
    		return 0.0;
		}
		return this.Coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (n < this.Coefficients.length) {
    		this.Coefficients[n] = c;
		}
		else{
		int x = this.Coefficients.length;
		double[] new_Coefficients = new double[n+1];
		for(int i=0 ; i< x ; i++){
			new_Coefficients[i]= this.Coefficients[i];
		}
		this.Coefficients = new_Coefficients;
		this.Coefficients[n] = c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		
		int x = Math.max(this.getDegree(), polynomial.getDegree());
		double[] copy_Coefficients = new double[x+1];
		for(int i = 0 ; i <= x ; i++){
			copy_Coefficients[i] = polynomial.getCoefficient(i) + this.getCoefficient(i);
		}
		Polynomial new_poly = new Polynomial(copy_Coefficients);
		return new_poly;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		int x = this.Coefficients.length;
		Polynomial new_poly = new Polynomial(this.Coefficients);
		for(int i = 0 ; i < x ; i++){
			new_poly.Coefficients[i] *= a;
		}
		return new_poly;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		int L = this.Coefficients.length;
		double sum = 0;
		for( int i = 0 ; i < L ; i++){
			if (this.Coefficients[i] != 0)	
				sum += (this.Coefficients[i] * Math.pow(x,i));
			}
		
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		int x = this.Coefficients.length;
		double[] new_Coefficients = new double[x];
		for( int i = 1 ; i < x ; i++){
			if (this.Coefficients[i] != 0){
				new_Coefficients[i-1]= this.Coefficients[i]*i;
			}
		}
		Polynomial new_poly = new Polynomial(new_Coefficients);
		return new_poly;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial first_deriv = this.getFirstDerivation();
		Polynomial seconed_deriv = first_deriv.getFirstDerivation();
		if( first_deriv.computePolynomial(x) == 0 && seconed_deriv.computePolynomial(x) != 0){
			return true;
		}
		return false;
	}
}
