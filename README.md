# Proyecto_T4_ENT_G3 · Banco IAC

Proyecto en equipo del módulo **Entornos de Desarrollo** (1º DAW). Consiste en una aplicación bancaria de consola en Java y una página web en HTML y CSS que la presenta, gestionadas con **Git** y **GitHub**. Sobre ambas partes se ha realizado un proceso de **refactorización** para mejorar la calidad del código.

Enlace Vercel: https://proyectoentt4g3.vercel.app/

## Equipo

| Integrante | Tarea principal |
|-----------|-----------------|
| Aarón | Web (HTML y CSS) |
| Marcos | Programa Java |

## Tecnologías

- **Java** (Eclipse) para el programa de consola
- **HTML y CSS** (Visual Studio Code) para la web
- **Git y GitHub** para el control de versiones, con autenticación mediante claves SSH Ed25519
- Sistema operativo: Debian

## Estructura del repositorio

```
Proyecto_T4_ENT_G3/
├── java/
│   ├── Cuenta.java                 # Código original (package codigoOriginal)
│   ├── Main.java                   # Código original (package codigoOriginal)
│   ├── CuentaRefactorizado.java    # Código refactorizado (package codigoRefactorizado)
│   └── MainRefactorizado.java      # Código refactorizado (package codigoRefactorizado)
├── web/
│   ├── index.html
│   └── style.css
└── README.md
```

## Banco IAC: el programa Java

Banco IAC es un banco de consola sencillo hecho con clases, objetos y `BufferedReader` para la lectura por teclado. Las cuentas se guardan en un `ArrayList` mientras el programa está en ejecución.

### Funcionalidades

1. **Crear cuenta**: pide titular, DNI y fecha de nacimiento. No permite dos cuentas con el mismo DNI. Los números de cuenta se asignan automáticamente empezando por el 1001.
2. **Ingresar dinero** en una cuenta (la cantidad debe ser mayor que 0).
3. **Retirar dinero**, con un límite de 600 € por operación y comprobación de saldo.
4. **Consultar cuenta**: muestra todos los datos de una cuenta.
5. **Hacer transferencia** entre dos cuentas distintas, con una comisión de 1,5 €.
6. **Listar cuentas**: muestra todas las cuentas creadas.
7. **Aplicar intereses**: suma al saldo el interés anual (2,5 % por defecto).
0. **Salir**.

### Cómo ejecutarlo

Desde Eclipse, importar el proyecto y ejecutar `Main.java` (versión original) o `MainRefactorizado.java` (versión refactorizada).

Desde terminal, situándose en la carpeta que contiene los packages:

```bash
javac codigoRefactorizado/*.java
java codigoRefactorizado.MainRefactorizado
```

## La web

La carpeta `web/` contiene una página sencilla en HTML y CSS que presenta el proyecto Banco IAC: sus funcionalidades, el equipo y las mejoras realizadas en la refactorización. Para verla basta con abrir `web/index.html` en el navegador.

## Refactorización

Partiendo del código original se han aplicado técnicas de refactorización sin cambiar el comportamiento del programa:

- **Nombres descriptivos**: variables como `op`, `num`, `x`, `n` o `c` pasan a llamarse `opcion`, `numeroCuenta`, `cantidad`, `titular` o `cuenta`.
- **Extracción de métodos**: el `main`, que lo hacía todo, se divide en métodos con una única responsabilidad (`crearCuenta`, `ingresarDinero`, `hacerTransferencia`…).
- **Eliminación de código duplicado**: la búsqueda de cuentas y la lectura de datos se centralizan en `buscarCuenta`, `pedirCuenta`, `leerTexto`, `leerEntero` y `leerDecimal`.
- **Constantes en lugar de números mágicos**: `LIMITE_RETIRADA`, `COMISION_TRANSFERENCIA`, `PRIMER_NUMERO_CUENTA` e `INTERES_POR_DEFECTO`.
- **Encapsulación**: la lógica de ingresar, retirar y aplicar intereses pasa a la clase `CuentaRefactorizado`.
- **Comentarios y organización** del código por secciones.

En la web también se ha refactorizado el HTML y el CSS para que sean más limpios y fáciles de mantener.

## Flujo de trabajo con Git

| Rama | Uso |
|------|-----|
| `main` | Versión final del proyecto |
| `rama-web` | Desarrollo y refactorización de la web |
| `rama-java` | Desarrollo y refactorización del programa Java |

Cada integrante trabaja en su rama, hace commits frecuentes y sube los cambios con `push`. Para traer el trabajo del compañero se usa `pull`, y al terminar las ramas se fusionan en `main` mediante **Pull Request**. Durante el proyecto también se han hecho pruebas de recuperación de versiones anteriores con `git restore`.

```bash
git clone git@github.com:b1tegh0st7/Proyecto_T4_ENT_G3.git
git switch rama-java
```

---

Proyecto académico · 1º DAW · Entornos de Desarrollo
