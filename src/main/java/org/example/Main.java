import java.util.*;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Sistema de cajero automático simple");
            System.out.println("2. Juego de adivinanza con pistas");
            System.out.println("3. Analizador de números");
            System.out.println("4. Gestor de contraseñas");
            System.out.println("5. Simulador de dados con estadísticas");
            System.out.println("0. Salir");
            System.out.print("Seleccione un ejercicio: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    cajeroAutomatico();
                    break;
                case 2:
                    juegoAdivinanza();
                    break;
                case 3:
                    analizadorNumeros();
                    break;
                case 4:
                    gestorContrasenas();
                    break;
                case 5:
                    simuladorDados();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);
    }

                          // Ejercicio 1: Sistema de cajero automático simple
    public static void cajeroAutomatico() {
        double saldo = 1000.0;
        int transacciones = 0;
        int opcion;

        System.out.println("\n=== CAJERO AUTOMÁTICO ===");

        do {
            System.out.println("\n1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: $" + saldo);
                    transacciones++;
                    break;
                case 2:
                    System.out.print("Ingrese cantidad a depositar: $");
                    double deposito = scanner.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        transacciones++;
                        System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
                    } else {
                        System.out.println("Cantidad no válida.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese cantidad a retirar: $");
                    double retiro = scanner.nextDouble();
                    if (retiro > 0 && retiro <= saldo) {
                        saldo -= retiro;
                        transacciones++;
                        System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
                    } else if (retiro > saldo) {
                        System.out.println("Fondos insuficientes.");
                    } else {
                        System.out.println("Cantidad no válida.");
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del cajero...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        System.out.println("\n=== RESUMEN ===");
        System.out.println("Transacciones realizadas: " + transacciones);
        System.out.println("Saldo final: $" + saldo);
    }

                    // Ejercicio 2: Juego de adivinanza con pistas
    public static void juegoAdivinanza() {
        Random random = new Random();//0 1
        int numeroSecreto = random.nextInt(100) + 1;
        int intentosMaximos = 8;
        int intentoActual = 0;
        boolean adivinado = false;

        System.out.println("\n=== JUEGO DE ADIVINANZA ===");
        System.out.println("Adivina el número entre 1 y 100. Tienes " + intentosMaximos + " intentos.");

        while (intentoActual < intentosMaximos && !adivinado) {
            System.out.print("Intento " + (intentoActual + 1) + ": ");
            int guess = scanner.nextInt();
            intentoActual++;

            if (guess == numeroSecreto) {
                adivinado = true;
                System.out.println("¡Felicidades! Adivinaste el número en " + intentoActual + " intentos.");
            } else if (guess < numeroSecreto) {
                System.out.println("El número es MAYOR");
            } else {
                System.out.println("El número es MENOR");
            }
        }

        if (!adivinado) {
            System.out.println("Lo siento, no adivinaste. El número era: " + numeroSecreto);
        }
    }

                             // Ejercicio 3: Analizador de números
    public static void analizadorNumeros() {
        int cantidadNumeros = 0;
        int pares = 0, impares = 0, positivos = 0, negativos = 0;
        int suma = 0;
        int mayor = Integer.MIN_VALUE;//minimo valor disponible para un entero
        int menor = Integer.MAX_VALUE;//maximo valor disponible para un entero
        int numero;

        System.out.println("\n=== ANALIZADOR DE NÚMEROS ===");
        System.out.println("Ingrese números (0 para terminar):");

        while (true) {
            System.out.print("Número: ");
            numero = scanner.nextInt();

            if (numero == 0) break;

            // Contador total
            cantidadNumeros++;

            // Par/impar
            if (numero % 2 == 0) pares++;
            else impares++;

            // Positivo/negativo
            if (numero > 0) positivos++;
            else if (numero < 0) negativos++;

            // Suma
            suma += numero;

            // Mayor/menor
            if (numero > mayor) mayor = numero;
            if (numero < menor) menor = numero;
        }

        if (cantidadNumeros == 0) {
            System.out.println("No se ingresaron números.");
            return;
        }

        double promedio = (double) suma / cantidadNumeros;

        // Mostrar resultados
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Total de números: " + cantidadNumeros);
        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }

                            // Ejercicio 4: Gestor de contraseñas
    public static void gestorContrasenas() {
        System.out.println("\n=== GESTOR DE CONTRASEÑAS ===");

        // Crear contraseña
        String contrasena;
        boolean contrasenaValida = false;

        do {
            System.out.print("Cree una contraseña (mínimo 8 caracteres, con mayúsculas, minúsculas y números): ");
            contrasena = scanner.next();

            if (contrasena.length() < 8) {
                System.out.println("La contraseña debe tener al menos 8 caracteres.");
                continue;
            }

            boolean tieneMayuscula = false;
            boolean tieneMinuscula = false;
            boolean tieneNumero = false;

            for (char c : contrasena.toCharArray()) {
                if (Character.isUpperCase(c)) tieneMayuscula = true;
                if (Character.isLowerCase(c)) tieneMinuscula = true;
                if (Character.isDigit(c)) tieneNumero = true;
            }

            if (!tieneMayuscula) {
                System.out.println("La contraseña debe contener al menos una mayúscula.");
                continue;
            }

            if (!tieneMinuscula) {
                System.out.println("La contraseña debe contener al menos una minúscula.");
                continue;
            }

            if (!tieneNumero) {
                System.out.println("La contraseña debe contener al menos un número.");
                continue;
            }

            contrasenaValida = true;

            // Evaluar fortaleza
            String fortaleza;
            if (contrasena.length() >= 12 && tieneMayuscula && tieneMinuscula && tieneNumero) {
                fortaleza = "FUERTE";
            } else if (contrasena.length() >= 10) {
                fortaleza = "MEDIA";
            } else {
                fortaleza = "DÉBIL";
            }

            System.out.println("Contraseña creada exitosamente. Nivel de seguridad: " + fortaleza);

        } while (!contrasenaValida);

                                 // Verificar contraseña
        System.out.println("\nAhora ingrese su contraseña para verificar:");
        int intentos = 3;
        boolean accesoConcedido = false;

        while (intentos > 0) {
            System.out.print("Contraseña (" + intentos + " intentos restantes): ");
            String intento = scanner.next();

            if (intento.equals(contrasena)) {
                accesoConcedido = true;
                break;
            } else {
                System.out.println("Contraseña incorrecta.");
                intentos--;
            }
        }

        if (accesoConcedido) {
            System.out.println("¡Acceso concedido!");
        } else {
            System.out.println("¡Acceso bloqueado! Demasiados intentos fallidos.");
        }
    }

                            // Ejercicio 5: Simulador de dados con estadísticas (sin arrays y sin printf)
    public static void simuladorDados() {
        Random random = new Random();

        // Variables individuales para cada suma posible (2-12)
        int suma2 = 0, suma3 = 0, suma4 = 0, suma5 = 0, suma6 = 0;
        int suma7 = 0, suma8 = 0, suma9 = 0, suma10 = 0, suma11 = 0, suma12 = 0;

        System.out.println("\n=== SIMULADOR DE DADOS ===");
        System.out.println("Lanzando 2 dados 100 veces...");

        // Simular lanzamientos
        for (int i = 0; i < 100; i++) {
            int dado1 = random.nextInt(6) + 1;
            int dado2 = random.nextInt(6) + 1;
            int suma = dado1 + dado2;

            // Usar switch para contar cada suma
            switch (suma) {
                case 2: suma2++; break;
                case 3: suma3++; break;
                case 4: suma4++; break;
                case 5: suma5++; break;
                case 6: suma6++; break;
                case 7: suma7++; break;
                case 8: suma8++; break;
                case 9: suma9++; break;
                case 10: suma10++; break;
                case 11: suma11++; break;
                case 12: suma12++; break;
            }
        }

        // Encontrar suma más frecuente
        int maxFrecuencia = suma2;
        int sumaMasFrecuente = 2;

        if (suma3 > maxFrecuencia) { maxFrecuencia = suma3; sumaMasFrecuente = 3; }
        if (suma4 > maxFrecuencia) { maxFrecuencia = suma4; sumaMasFrecuente = 4; }
        if (suma5 > maxFrecuencia) { maxFrecuencia = suma5; sumaMasFrecuente = 5; }
        if (suma6 > maxFrecuencia) { maxFrecuencia = suma6; sumaMasFrecuente = 6; }
        if (suma7 > maxFrecuencia) { maxFrecuencia = suma7; sumaMasFrecuente = 7; }
        if (suma8 > maxFrecuencia) { maxFrecuencia = suma8; sumaMasFrecuente = 8; }
        if (suma9 > maxFrecuencia) { maxFrecuencia = suma9; sumaMasFrecuente = 9; }
        if (suma10 > maxFrecuencia) { maxFrecuencia = suma10; sumaMasFrecuente = 10; }
        if (suma11 > maxFrecuencia) { maxFrecuencia = suma11; sumaMasFrecuente = 11; }
        if (suma12 > maxFrecuencia) { maxFrecuencia = suma12; sumaMasFrecuente = 12; }

        // Mostrar resultados en tabla
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Suma | Frecuencia | Porcentaje");
        System.out.println("-----|------------|-----------");

        // Mostrar cada fila individualmente
        System.out.println("  2  |          " + suma2 + " |       " + (suma2 / 100.0) * 100 + "%");
        System.out.println("  3  |          " + suma3 + " |       " + (suma3 / 100.0) * 100 + "%");
        System.out.println("  4  |          " + suma4 + " |       " + (suma4 / 100.0) * 100 + "%");
        System.out.println("  5  |          " + suma5 + " |       " + (suma5 / 100.0) * 100 + "%");
        System.out.println("  6  |          " + suma6 + " |       " + (suma6 / 100.0) * 100 + "%");
        System.out.println("  7  |          " + suma7 + " |       " + (suma7 / 100.0) * 100 + "%");
        System.out.println("  8  |          " + suma8 + " |       " + (suma8 / 100.0) * 100 + "%");
        System.out.println("  9  |          " + suma9 + " |       " + (suma9 / 100.0) * 100 + "%");
        System.out.println(" 10  |          " + suma10 + " |       " + (suma10 / 100.0) * 100 + "%");
        System.out.println(" 11  |          " + suma11 + " |       " + (suma11 / 100.0) * 100 + "%");
        System.out.println(" 12  |          " + suma12 + " |       " + (suma12 / 100.0) * 100 + "%");

        System.out.println("\nSuma más frecuente: " + sumaMasFrecuente + " (apareció " + maxFrecuencia + " veces)");
    }
}