package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] polyArr;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.polyArr = new double[1];
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.polyArr = coefficients.clone();
		this.degree = 0;
		for(int i=this.polyArr.length-1; i>=0; i--) {
			if(this.polyArr[i] != 0.0) {
				this.degree = i;
				break;
			}
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if(n > this.degree) {
			return 0.0;
		}
		return this.polyArr[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if( n> this.degree && c == 0.0) {
			return;
		}
		if(n > this.degree){
			double[] tmp_polyArr = new double[n+1];
			for(int i=0; i<=this.degree; i++) {
				tmp_polyArr[i] = this.polyArr[i];
			}
			for(int j=this.degree+1; j<n ;j++) {
				tmp_polyArr[j] = 0.0;
			}
			tmp_polyArr[n] = c;
			this.polyArr = tmp_polyArr;
			this.degree = n;
		}
		else {
			if(n==this.degree && c==0.0) {
				this.polyArr[n] = c; 
				for(int i=this.degree;i>=0;i--) {
					if(this.polyArr[i] != 0) {
						this.degree = i;
						return;
					}
				}
				this.degree = 0;
			}
			this.polyArr[n] = c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int bigger_deg;
		Polynomial smaller;
		Polynomial bigger;
		if(this.degree >= polynomial.degree) {
			bigger_deg = this.degree;
			smaller = polynomial;
			bigger = this;
		}
		else {
			bigger_deg = polynomial.degree;
			smaller = this;
			bigger = polynomial;
		}
		double[] res = new double[bigger_deg + 1];
		double[] small_poly = new double[bigger_deg + 1];
		for(int i=0;i<=smaller.degree;i++) {
			small_poly[i] = smaller.polyArr[i];
		}
		for(int i=0; i< res.length;i++) {
			res[i] = small_poly[i] + bigger.polyArr[i];
		}
		Polynomial res_polly = new Polynomial(res);
		return res_polly;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] res = new double[this.degree + 1];
		for(int i = 0; i<res.length;i++) {
			res[i] = a*this.polyArr[i];
		}
		Polynomial res_poly = new Polynomial(res);
		return res_poly;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0;
		for(int i=0;i<=this.degree; i++) {
			res += this.polyArr[i]*(Math.pow(x, i));
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if(this.degree == 0) {
			Polynomial res_polly = new Polynomial();
			return res_polly;
		}
		double[] res = new double[this.degree];
		for(int i=0;i<this.degree;i++) {
			res[i] = this.polyArr[i+1]*(i+1);
		}
		Polynomial res_polly = new Polynomial(res);
		return res_polly;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_der = this.getFirstDerivation();
		if(first_der.computePolynomial(x) != 0) {
			return false;
		}
		Polynomial second_der = first_der.getFirstDerivation();
		if(second_der.computePolynomial(x) == 0) {
			return false;
		}
		return true;
	}
}
