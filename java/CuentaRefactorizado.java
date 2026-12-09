package codigoRefactorizado;

public class CuentaRefactorizado {

	// Constantes
	private static final int PRIMER_NUMERO_CUENTA = 1001;
	private static final float INTERES_POR_DEFECTO = 2.5f;

	// Atributos
	private static int contadorCuentas = PRIMER_NUMERO_CUENTA;

	private int numeroCuenta;
	private String titular;
	private String dni;
	private String fechaNacimiento;
	private float saldo;
	private float interesAnual;

	// Constructores
	public CuentaRefactorizado() {
	}

	public CuentaRefactorizado(String titular, String dni, String fechaNacimiento) {
		this.numeroCuenta = contadorCuentas++;
		this.titular = titular;
		this.dni = dni;
		this.fechaNacimiento = fechaNacimiento;
		this.interesAnual = INTERES_POR_DEFECTO;
	}

	// Getters y setters
	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public float getInteresAnual() {
		return interesAnual;
	}

	public void setInteresAnual(float interesAnual) {
		this.interesAnual = interesAnual;
	}

	// Metodos
	public void ingresar(float cantidad) {
		saldo += cantidad;
	}

	public boolean retirar(float cantidad) {
		if (cantidad > saldo) {
			return false;
		}
		saldo -= cantidad;
		return true;
	}

	/**
	 * Calcula los intereses anuales sobre el saldo actual, los suma al saldo y
	 * devuelve la cantidad ingresada.
	 */
	public float aplicarIntereses() {
		float intereses = saldo * interesAnual / 100;
		saldo += intereses;
		return intereses;
	}

	public void mostrarDatos() {
		System.out.println("Numero de cuenta: " + numeroCuenta);
		System.out.println("Titular: " + titular);
		System.out.println("DNI: " + dni);
		System.out.println("Fecha de nacimiento: " + fechaNacimiento);
		System.out.println("Saldo: " + saldo + " euros");
		System.out.println("Interes anual: " + interesAnual + " %");
	}
}
