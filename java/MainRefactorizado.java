package codigoRefactorizado;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainRefactorizado {

	private static final float COMISION_TRANSFERENCIA = 1.5f;
	private static final float LIMITE_RETIRADA = 600;

	private static final BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
	private static final ArrayList<CuentaRefactorizado> cuentas = new ArrayList<CuentaRefactorizado>();

	public static void main(String[] args) throws IOException {
		int opcion;

		System.out.println("===== BANCO IAC =====");

		do {
			mostrarMenu();
			opcion = leerEntero("Elige una opcion: ");
			System.out.println();

			switch (opcion) {
			case 1:
				crearCuenta();
				break;
			case 2:
				ingresarDinero();
				break;
			case 3:
				retirarDinero();
				break;
			case 4:
				consultarCuenta();
				break;
			case 5:
				hacerTransferencia();
				break;
			case 6:
				listarCuentas();
				break;
			case 7:
				aplicarIntereses();
				break;
			case 0:
				System.out.println("Gracias por usar Banco IAC.");
				break;
			default:
				System.out.println("Opcion no valida.");
			}
		} while (opcion != 0);
	}

	// ---------- Menu ----------

	private static void mostrarMenu() {
		System.out.println();
		System.out.println("1. Crear cuenta");
		System.out.println("2. Ingresar dinero");
		System.out.println("3. Retirar dinero");
		System.out.println("4. Consultar cuenta");
		System.out.println("5. Hacer transferencia");
		System.out.println("6. Listar cuentas");
		System.out.println("7. Aplicar intereses");
		System.out.println("0. Salir");
	}

	// ---------- Opciones del menu ----------

	private static void crearCuenta() throws IOException {
		String titular = leerTexto("Nombre y apellidos: ");
		String dni = leerTexto("DNI: ");
		String fechaNacimiento = leerTexto("Fecha de nacimiento (dd/mm/aaaa): ");

		if (existeDni(dni)) {
			System.out.println("Ya existe una cuenta con ese DNI.");
			return;
		}

		CuentaRefactorizado cuenta = new CuentaRefactorizado(titular, dni, fechaNacimiento);
		cuentas.add(cuenta);
		System.out.println("Cuenta creada. Su numero de cuenta es " + cuenta.getNumeroCuenta());
	}

	private static void ingresarDinero() throws IOException {
		CuentaRefactorizado cuenta = pedirCuenta("Numero de cuenta: ");
		if (cuenta == null) {
			System.out.println("No existe esa cuenta.");
			return;
		}

		float cantidad = leerDecimal("Cantidad a ingresar: ");
		if (cantidad <= 0) {
			System.out.println("La cantidad debe ser mayor que 0.");
			return;
		}

		cuenta.ingresar(cantidad);
		System.out.println("Ingreso realizado. Nuevo saldo: " + cuenta.getSaldo() + " euros");
	}

	private static void retirarDinero() throws IOException {
		CuentaRefactorizado cuenta = pedirCuenta("Numero de cuenta: ");
		if (cuenta == null) {
			System.out.println("No existe esa cuenta.");
			return;
		}

		float cantidad = leerDecimal("Cantidad a retirar: ");
		if (cantidad <= 0) {
			System.out.println("La cantidad debe ser mayor que 0.");
		} else if (cantidad > LIMITE_RETIRADA) {
			System.out.println("No se puede retirar mas de " + (int) LIMITE_RETIRADA + " euros de una vez.");
		} else if (!cuenta.retirar(cantidad)) {
			System.out.println("Saldo insuficiente.");
		} else {
			System.out.println("Retirada realizada. Nuevo saldo: " + cuenta.getSaldo() + " euros");
		}
	}

	private static void consultarCuenta() throws IOException {
		CuentaRefactorizado cuenta = pedirCuenta("Numero de cuenta: ");
		if (cuenta == null) {
			System.out.println("No existe esa cuenta.");
			return;
		}

		cuenta.mostrarDatos();
	}

	private static void hacerTransferencia() throws IOException {
		int numeroOrigen = leerEntero("Numero de cuenta de origen: ");
		int numeroDestino = leerEntero("Numero de cuenta de destino: ");
		CuentaRefactorizado origen = buscarCuenta(numeroOrigen);
		CuentaRefactorizado destino = buscarCuenta(numeroDestino);

		if (origen == null || destino == null) {
			System.out.println("Alguna de las cuentas no existe.");
			return;
		}
		if (numeroOrigen == numeroDestino) {
			System.out.println("La cuenta de origen y la de destino son la misma.");
			return;
		}

		float cantidad = leerDecimal("Cantidad a transferir: ");
		if (cantidad <= 0) {
			System.out.println("La cantidad debe ser mayor que 0.");
		} else if (cantidad + COMISION_TRANSFERENCIA > origen.getSaldo()) {
			System.out.println("Saldo insuficiente (la transferencia tiene una comision de "
					+ COMISION_TRANSFERENCIA + " euros).");
		} else {
			origen.retirar(cantidad + COMISION_TRANSFERENCIA);
			destino.ingresar(cantidad);
			System.out.println("Transferencia realizada.");
			System.out.println("Saldo de la cuenta de origen: " + origen.getSaldo() + " euros");
			System.out.println("Saldo de la cuenta de destino: " + destino.getSaldo() + " euros");
		}
	}

	private static void listarCuentas() {
		if (cuentas.isEmpty()) {
			System.out.println("Todavia no hay cuentas creadas.");
			return;
		}

		for (CuentaRefactorizado cuenta : cuentas) {
			cuenta.mostrarDatos();
			System.out.println("-----------------------");
		}
	}

	private static void aplicarIntereses() throws IOException {
		CuentaRefactorizado cuenta = pedirCuenta("Numero de cuenta: ");
		if (cuenta == null) {
			System.out.println("No existe esa cuenta.");
			return;
		}

		float intereses = cuenta.aplicarIntereses();
		System.out.println("Intereses aplicados: " + intereses + " euros");
		System.out.println("Nuevo saldo: " + cuenta.getSaldo() + " euros");
	}

	// ---------- Busqueda de cuentas ----------

	private static CuentaRefactorizado buscarCuenta(int numeroCuenta) {
		for (CuentaRefactorizado cuenta : cuentas) {
			if (cuenta.getNumeroCuenta() == numeroCuenta) {
				return cuenta;
			}
		}
		return null;
	}

	private static CuentaRefactorizado pedirCuenta(String mensaje) throws IOException {
		return buscarCuenta(leerEntero(mensaje));
	}

	private static boolean existeDni(String dni) {
		for (CuentaRefactorizado cuenta : cuentas) {
			if (cuenta.getDni().equals(dni)) {
				return true;
			}
		}
		return false;
	}

	// ---------- Lectura por teclado ----------

	private static String leerTexto(String mensaje) throws IOException {
		System.out.print(mensaje);
		return lector.readLine();
	}

	private static int leerEntero(String mensaje) throws IOException {
		return Integer.parseInt(leerTexto(mensaje));
	}

	private static float leerDecimal(String mensaje) throws IOException {
		return Float.parseFloat(leerTexto(mensaje));
	}
}
