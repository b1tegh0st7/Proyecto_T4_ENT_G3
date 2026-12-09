package codigoOriginal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		ArrayList<Cuenta> lista = new ArrayList<Cuenta>();

		int op = 0;
		int num;
		int num2;
		float x;
		String n;
		String d;
		String f;
		boolean e;
		Cuenta c;
		Cuenta c2;

		System.out.println("===== BANCO IAC =====");

		do {
			System.out.println();
			System.out.println("1. Crear cuenta");
			System.out.println("2. Ingresar dinero");
			System.out.println("3. Retirar dinero");
			System.out.println("4. Consultar cuenta");
			System.out.println("5. Hacer transferencia");
			System.out.println("6. Listar cuentas");
			System.out.println("7. Aplicar intereses");
			System.out.println("0. Salir");
			System.out.print("Elige una opcion: ");
			op = Integer.parseInt(br.readLine());
			System.out.println();

			switch (op) {

			case 1:
				System.out.print("Nombre y apellidos: ");
				n = br.readLine();
				System.out.print("DNI: ");
				d = br.readLine();
				System.out.print("Fecha de nacimiento (dd/mm/aaaa): ");
				f = br.readLine();
				e = false;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getDni().equals(d)) {
						e = true;
					}
				}
				if (e == true) {
					System.out.println("Ya existe una cuenta con ese DNI.");
				} else {
					c = new Cuenta(n, d, f);
					c.setInteresAnual(2.5f);
					lista.add(c);
					System.out.println("Cuenta creada. Su numero de cuenta es " + c.getNumeroCuenta());
				}
				break;

			case 2:
				System.out.print("Numero de cuenta: ");
				num = Integer.parseInt(br.readLine());
				c = null;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getNumeroCuenta() == num) {
						c = lista.get(i);
					}
				}
				if (c == null) {
					System.out.println("No existe esa cuenta.");
				} else {
					System.out.print("Cantidad a ingresar: ");
					x = Float.parseFloat(br.readLine());
					if (x <= 0) {
						System.out.println("La cantidad debe ser mayor que 0.");
					} else {
						c.ingresar(x);
						System.out.println("Ingreso realizado. Nuevo saldo: " + c.getSaldo() + " euros");
					}
				}
				break;

			case 3:
				System.out.print("Numero de cuenta: ");
				num = Integer.parseInt(br.readLine());
				c = null;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getNumeroCuenta() == num) {
						c = lista.get(i);
					}
				}
				if (c == null) {
					System.out.println("No existe esa cuenta.");
				} else {
					System.out.print("Cantidad a retirar: ");
					x = Float.parseFloat(br.readLine());
					if (x <= 0) {
						System.out.println("La cantidad debe ser mayor que 0.");
					} else if (x > 600) {
						System.out.println("No se puede retirar mas de 600 euros de una vez.");
					} else if (c.retirar(x) == false) {
						System.out.println("Saldo insuficiente.");
					} else {
						System.out.println("Retirada realizada. Nuevo saldo: " + c.getSaldo() + " euros");
					}
				}
				break;

			case 4:
				System.out.print("Numero de cuenta: ");
				num = Integer.parseInt(br.readLine());
				c = null;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getNumeroCuenta() == num) {
						c = lista.get(i);
					}
				}
				if (c == null) {
					System.out.println("No existe esa cuenta.");
				} else {
					c.mostrarDatos();
				}
				break;

			case 5:
				System.out.print("Numero de cuenta de origen: ");
				num = Integer.parseInt(br.readLine());
				System.out.print("Numero de cuenta de destino: ");
				num2 = Integer.parseInt(br.readLine());
				c = null;
				c2 = null;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getNumeroCuenta() == num) {
						c = lista.get(i);
					}
					if (lista.get(i).getNumeroCuenta() == num2) {
						c2 = lista.get(i);
					}
				}
				if (c == null || c2 == null) {
					System.out.println("Alguna de las cuentas no existe.");
				} else if (num == num2) {
					System.out.println("La cuenta de origen y la de destino son la misma.");
				} else {
					System.out.print("Cantidad a transferir: ");
					x = Float.parseFloat(br.readLine());
					if (x <= 0) {
						System.out.println("La cantidad debe ser mayor que 0.");
					} else if (x + 1.5f > c.getSaldo()) {
						System.out.println("Saldo insuficiente (la transferencia tiene una comision de 1.5 euros).");
					} else {
						c.retirar(x + 1.5f);
						c2.ingresar(x);
						System.out.println("Transferencia realizada.");
						System.out.println("Saldo de la cuenta de origen: " + c.getSaldo() + " euros");
						System.out.println("Saldo de la cuenta de destino: " + c2.getSaldo() + " euros");
					}
				}
				break;

			case 6:
				if (lista.size() == 0) {
					System.out.println("Todavia no hay cuentas creadas.");
				} else {
					for (int i = 0; i < lista.size(); i++) {
						lista.get(i).mostrarDatos();
						System.out.println("-----------------------");
					}
				}
				break;

			case 7:
				System.out.print("Numero de cuenta: ");
				num = Integer.parseInt(br.readLine());
				c = null;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getNumeroCuenta() == num) {
						c = lista.get(i);
					}
				}
				if (c == null) {
					System.out.println("No existe esa cuenta.");
				} else {
					x = c.getSaldo() * c.getInteresAnual() / 100;
					c.setSaldo(c.getSaldo() + x);
					System.out.println("Intereses aplicados: " + x + " euros");
					System.out.println("Nuevo saldo: " + c.getSaldo() + " euros");
				}
				break;

			case 0:
				System.out.println("Gracias por usar Banco IAC.");
				break;

			default:
				System.out.println("Opcion no valida.");
			}

		} while (op != 0);
	}
}
