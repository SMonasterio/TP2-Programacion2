/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp2;

/**
 *
 * @author sofim
 */

import java.util.Scanner;
public class TP2 {

    /**
     * @param args the command line arguments
     */
    
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        double precioFinal = precioBase + (precioBase * (impuesto / 100)) - (precioBase * (descuento / 100));
        return precioFinal;
    }
    
    public static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        } else {
            System.out.println("Zona inválida. Se asumirá costo de envío 0.");
            return 0;
        }
    }

    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }
    
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
        return nuevoStock;
    }
    
    public static void mostrarPrecios(double[] precios, int indice) {
        if (indice < precios.length) {
            System.out.println("Precio: $" + precios[indice]);
            mostrarPrecios(precios, indice + 1);
        }
    }
    
    static double DESCUENTO_ESPECIAL = 0.10;

    public static void calcularDescuentoEspecial(double precio) {

        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;

        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
    
    public static void main(String[] args) {
        //Estructuras Condicionales
        
        /*
        1. Verificación de Año Bisiesto.
           Escribe un programa en Java que solicite al usuario un año y determine si es
           bisiesto. Un año es bisiesto si es divisible por 4, pero no por 100, salvo que sea
           divisible por 400.
           Ejemplo de entrada/salida:
           Ingrese un año: 2024
           El año 2024 es bisiesto.
           Ingrese un año: 1900
           El año 1900 no es bisiesto.
        */
        
        /*Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un año: ");
        int anio = sc.nextInt();

        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            System.out.println("El año " + anio + " es bisiesto.");
        } else {
            System.out.println("El año " + anio + " no es bisiesto.");
        }

        sc.close();*/
        
        /*2. Determinar el Mayor de Tres Números.
            Escribe un programa en Java que pida al usuario tres números enteros y
            determine cuál es el mayor.
            Ejemplo de entrada/salida:
            Ingrese el primer número: 8
            Ingrese el segundo número: 12
            Ingrese el tercer número: 5
            El mayor es: 12*/
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();

        System.out.print("Ingrese el tercer número: ");
        int num3 = scanner.nextInt();
        int mayor = num1;

        if (num2 > mayor) {
            mayor = num2;
        }

        if (num3 > mayor) {
            mayor = num3;
        }

        System.out.println("El mayor es: " + mayor);

        scanner.close();
        */
        
        /*3. Clasificación de Edad.
            Escribe un programa en Java que solicite al usuario su edad y clasifique su
            etapa de vida según la siguiente tabla:
            Menor de 12 años: "Niño"
            Entre 12 y 17 años: "Adolescente"
            Entre 18 y 59 años: "Adulto"
            60 años o más: "Adulto mayor"
            Ejemplo de entrada/salida:
            Ingrese su edad: 25
            Eres un Adulto.
            Ingrese su edad: 10
            Eres un Niño.*/
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        if (edad < 12) {
            System.out.println("Eres un Niño.");
        } else if (edad >= 12 && edad <= 17) {
            System.out.println("Eres un Adolescente.");
        } else if (edad >= 18 && edad <= 59) {
            System.out.println("Eres un Adulto.");
        } else {
            System.out.println("Eres un Adulto mayor.");
        }

        scanner.close();*/
        
        /*
        4. Calculadora de Descuento según categoría.
            Escribe un programa que solicite al usuario el precio de un producto y
            su categoría (A, B o C).
            Luego, aplique los siguientes descuentos:
            Categoría A: 10% de descuento
            Categoría B: 15% de descuento
            Categoría C: 20% de descuento
            El programa debe mostrar el precio original, el descuento aplicado y el
            precio final
            Ejemplo de entrada/salida:
            Ingrese el precio del producto: 1000
            Ingrese la categoría del producto (A, B o C): B
            Descuento aplicado: 15%
            Precio final: 850.0
        */
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();

        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        char categoria = scanner.next().charAt(0);

        double descuento = 0;

        switch (categoria) {
            case 'A':
                descuento = 0.10;
                break;
            case 'B':
                descuento = 0.15;
                break;
            case 'C':
                descuento = 0.20;
                break;
            default:
                System.out.println("Categoría inválida. Debe ser A, B o C.");
                scanner.close();
                return;
        }

        double montoDescuento = precio * descuento;
        double precioFinal = precio - montoDescuento;

        System.out.println("Precio original: " + precio);
        System.out.println("Descuento aplicado: " + (int)(descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);

        scanner.close();*/
        
        //Estructuras de Repetición

        /*
        5. Suma de Números Pares (while).
            Escribe un programa que solicite números al usuario y sume solo los
            números pares. El ciclo debe continuar hasta que el usuario ingrese el número
            0, momento en el que se debe mostrar la suma total de los pares ingresados.
        */
        
        /*Scanner scanner = new Scanner(System.in);

        int numero;
        int sumaPares = 0;

        while (true) {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();

            if (numero == 0) {
                break;
            }

            if (numero % 2 == 0) {
                sumaPares += numero;
            }
        }

        System.out.println("La suma de los números pares es: " + sumaPares);

        scanner.close();*/
        
        /*
        6. Contador de Positivos, Negativos y Ceros (for).
            Escribe un programa que pida al usuario ingresar 10 números enteros y
            cuente cuántos son positivos, negativos y cuántos son ceros.*/
        
        /*Scanner scanner = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = scanner.nextInt();

            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else {
                ceros++;
            }
        }

        System.out.println("Resultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);

        scanner.close();*/
        
        /*7. Validación de Nota entre 0 y 10 (do-while).
            Escribe un programa que solicite al usuario una nota entre 0 y 10. Si el
            usuario ingresa un número fuera de este rango, debe seguir pidiéndole la nota
            hasta que ingrese un valor válido.*/
        
        /*Scanner scanner = new Scanner(System.in);
        int nota;

        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scanner.nextInt();

            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
        } while (nota < 0 || nota > 10);

        System.out.println("Nota guardada correctamente: " + nota);

        scanner.close();*/
        
        /*8. Cálculo del Precio Final con impuesto y descuento.
            Crea un método calcularPrecioFinal(double impuesto, double
            descuento) que calcule el precio final de un producto en un e-commerce. La
            fórmula es:
            PrecioFinal = PrecioBase + (PrecioBase×Impuesto) − (PrecioBase×Descuento)
            PrecioFinal = PrecioBase + (PrecioBase \times Impuesto) - (PrecioBase \times
            Descuento)
            Desde main(), solicita el precio base del producto, el porcentaje de
            impuesto y el porcentaje de descuento, llama al método y muestra el precio
            final. */
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scanner.nextDouble();

        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        double impuesto = scanner.nextDouble();

        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        double descuento = scanner.nextDouble();

        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);

        System.out.println("El precio final del producto es: " + precioFinal);

        scanner.close();*/
        
        /*Composición de funciones para calcular costo de envío y total de compra.
            a. calcularCostoEnvio(double peso, String zona): Calcula el costo de
                envío basado en la zona de envío (Nacional o Internacional) y el peso del
                paquete.
                Nacional: $5 por kg
                Internacional: $10 por kg
            b. calcularTotalCompra(double precioProducto, double
                costoEnvio): Usa calcularCostoEnvio para sumar el costo del producto con
                el costo de envío.
                Desde main(), solicita el peso del paquete, la zona de envío y el precio
                del producto. Luego, muestra el total a pagar.
        */
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scanner.nextDouble();

        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();

        double costoEnvio = calcularCostoEnvio(peso, zona);
        double total = calcularTotalCompra(precioProducto, costoEnvio);

        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + total);

        scanner.close();*/
        
        /*
        10. Actualización de stock a partir de venta y recepción de productos.
            Crea un método actualizarStock(int stockActual, int cantidadVendida,
            int cantidadRecibida), que calcule el nuevo stock después de una venta y
            recepción de productos:
            NuevoStock = StockActual − CantidadVendida + CantidadRecibida
            NuevoStock = CantidadVendida + CantidadRecibida
            Desde main(), solicita al usuario el stock actual, la cantidad vendida y la
            cantidad recibida, y muestra el stock actualizado.*/
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scanner.nextInt();

        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = scanner.nextInt();

        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = scanner.nextInt();

        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);

        System.out.println("El nuevo stock del producto es: " + nuevoStock);

        scanner.close();*/
        
        /*11. Cálculo de descuento especial usando variable global.
            Declara una variable global Ejemplo de entrada/salida: = 0.10. Luego, crea un
            método calcularDescuentoEspecial(double precio) que use la variable global para
            calcular el descuento especial del 10%.
            Dentro del método, declara una variable local descuentoAplicado, almacena
            el valor del descuento y muestra el precio final con descuento.
            */
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();

        calcularDescuentoEspecial(precio);

        scanner.close();*/
        
        //Arrays y Recursividad
        
        /*12. Modificación de un array de precios y visualización de resultados.
            Crea un programa que:
                a. Declare e inicialice un array con los precios de algunos productos.
                b. Muestre los valores originales de los precios.
                c. Modifique el precio de un producto específico.
                d. Muestre los valores modificados.        */
        
        /*double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }

        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }*/
        
        /*13. Impresión recursiva de arrays antes y después de modificar un elemento.
        Crea un programa que:
            a. Declare e inicialice un array con los precios de algunos productos.
            b. Use una función recursiva para mostrar los precios originales.
            c. Modifique el precio de un producto específico.
            d. Use otra función recursiva para mostrar los valores modificados.
        */

        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        mostrarPrecios(precios, 0);

        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        mostrarPrecios(precios, 0);
    }
}
