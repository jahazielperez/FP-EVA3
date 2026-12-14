/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_de_programacion;

import java.util.Scanner;

/**
 *
 * @author jahaziel
 */
public class Proyecto_de_programacion {

    static final int MAX_PRODUCTOS = 25;
    static final int MAX_VENTAS = 150;
    static final int UMBRAL_STOCK_BAJO = 4;
    static final double TASA_IVA = 0.16;

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int opcion = 0;

        // Arreglos paralelos del catalogo (capacidad maxima = MAX_PRODUCTOS)
        String[] nombres = new String[MAX_PRODUCTOS];
        int[] stock = new int[MAX_PRODUCTOS];
        double[] precios = new double[MAX_PRODUCTOS];
        int[] piezasVendidasProd = new int[MAX_PRODUCTOS];
        double[] ingresosProd = new double[MAX_PRODUCTOS];

        // Carga inicial de 5 productos
        nombres[0] = "Producto 1";
        nombres[1] = "Producto 2";
        nombres[2] = "Producto 3";
        nombres[3] = "Producto 4";
        nombres[4] = "Producto 5";

        stock[0] = 12;
        stock[1] = 20;
        stock[2] = 8;
        stock[3] = 15;
        stock[4] = 10;

        precios[0] = 35.00;
        precios[1] = 85.50;
        precios[2] = 150.00;
        precios[3] = 220.00;
        precios[4] = 500.00;

        int totalProductos = 5;

        // Matriz de historial:
        // Columna 0: numero de ticket
        // Columna 1: indice del producto
        // Columna 2: cantidad de piezas
        // Columna 3: subtotal sin IVA (ya con descuento)
        // Columna 4: descuento aplicado en pesos
        // Columna 5: total final cobrado (con IVA)
        double[][] historialVentas = new double[MAX_VENTAS][6];
        boolean[] ticketCancelado = new boolean[MAX_VENTAS];

        int totalTickets = 0;
        int totalTicketsActivos = 0;
        int totalPiezasVendidas = 0;
        double totalDineroCaja = 0.0;
        double totalDescuentosDia = 0.0;
        double totalIvaDia = 0.0;

        do {
            mostrarMenuPrincipal();

            if (captu.hasNextInt()) {
                opcion = captu.nextInt();
                captu.nextLine();

                switch (opcion) {
                    case 1:
                        if (totalTickets >= MAX_VENTAS) {
                            System.out.println("[Error] Se alcanzo el limite maximo de ventas en el dia.");
                            pausarConsola(captu);
                            break;
                        }
                        double[] resultadoVenta = registrarVenta(
                                captu, nombres, precios, stock, totalProductos,
                                piezasVendidasProd, ingresosProd, historialVentas,
                                totalTickets, totalPiezasVendidas
                        );
                        if ((int) resultadoVenta[0] == 1) {
                            totalPiezasVendidas = (int) resultadoVenta[1];
                            totalDescuentosDia += resultadoVenta[2];
                            totalIvaDia += resultadoVenta[3];
                            totalTickets++;
                            totalTicketsActivos++;
                            totalDineroCaja = sumarIngresos(ingresosProd, totalProductos);
                        }
                        pausarConsola(captu);
                        break;

                    case 2:
                        consultarInventario(nombres, precios, stock, piezasVendidasProd, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 3:
                        corteDeCaja(
                                nombres, stock, precios, piezasVendidasProd, ingresosProd,
                                totalProductos, totalDineroCaja, totalDescuentosDia,
                                totalIvaDia, totalPiezasVendidas, totalTickets, totalTicketsActivos
                        );
                        pausarConsola(captu);
                        break;

                    case 4:
                        reabastecerStock(captu, nombres, stock, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 5:
                        totalProductos = agregarProductoNuevo(
                                captu, nombres, precios, stock,
                                piezasVendidasProd, ingresosProd, totalProductos
                        );
                        pausarConsola(captu);
                        break;

                    case 6:
                        buscarProducto(captu, nombres, precios, stock, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 7:
                        buscarPorRangoPrecio(captu, nombres, precios, stock, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 8:
                        mostrarHistorialVentas(historialVentas, ticketCancelado, totalTickets, nombres);
                        pausarConsola(captu);
                        break;

                    case 9:
                        editarProducto(captu, nombres, precios, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 10:
                        double[] resultadoCancelacion = cancelarVenta(
                                captu, nombres, stock, piezasVendidasProd, ingresosProd,
                                historialVentas, ticketCancelado, totalTickets,
                                totalPiezasVendidas, totalTicketsActivos
                        );
                        if ((int) resultadoCancelacion[0] == 1) {
                            totalPiezasVendidas = (int) resultadoCancelacion[1];
                            totalTicketsActivos = (int) resultadoCancelacion[2];
                            totalDescuentosDia -= resultadoCancelacion[3];
                            totalIvaDia -= resultadoCancelacion[4];
                            totalDineroCaja = sumarIngresos(ingresosProd, totalProductos);
                        }
                        pausarConsola(captu);
                        break;

                    case 11:
                        mostrarAlertasYValorInventario(nombres, precios, stock, totalProductos);
                        pausarConsola(captu);
                        break;

                    case 12:
                        menuReportes(
                                captu, nombres, precios, stock, piezasVendidasProd,
                                ingresosProd, historialVentas, ticketCancelado,
                                totalProductos, totalTickets, totalTicketsActivos,
                                totalDineroCaja, totalDescuentosDia, totalIvaDia
                        );
                        break;

                    case 13:
                        ordenarProductos(
                                captu, nombres, precios, stock,
                                piezasVendidasProd, ingresosProd,
                                historialVentas, totalTickets, totalProductos
                        );
                        pausarConsola(captu);
                        break;

                    case 14:
                        boolean reiniciado = reiniciarTurno(
                                captu, piezasVendidasProd, ingresosProd,
                                ticketCancelado, totalProductos, totalTickets
                        );
                        if (reiniciado) {
                            totalTickets = 0;
                            totalTicketsActivos = 0;
                            totalPiezasVendidas = 0;
                            totalDineroCaja = 0.0;
                            totalDescuentosDia = 0.0;
                            totalIvaDia = 0.0;
                        }
                        pausarConsola(captu);
                        break;

                    case 15:
                        mostrarCierreFinal(totalTicketsActivos, totalPiezasVendidas, totalDineroCaja);
                        break;

                    default:
                        System.out.println("[Error] Opcion no valida. Introduce un numero del 1 al 15.");
                }
            } else {
                System.out.println("[Error] Entrada invalida. Por favor ingresa un numero entero.");
                captu.nextLine();
            }

        } while (opcion != 15);

        captu.close();
    }

    static void pausarConsola(Scanner captu) {
        System.out.print("Presiona ENTER para volver al menu principal...");
        captu.nextLine();
    }

    static void mostrarMenuPrincipal() {
        System.out.println("==================================================");
        System.out.println("            SISTEMA PUNTO DE VENTA                ");
        System.out.println("==================================================");
        System.out.println("1.  Registrar Venta (con Descuento e IVA)");
        System.out.println("2.  Consultar Inventario y Stock Disponible");
        System.out.println("3.  Corte de Caja y Reporte General del Dia");
        System.out.println("4.  Reabastecer / Agregar Stock a Existente");
        System.out.println("5.  Registrar Producto Nuevo");
        System.out.println("6.  Buscar Producto (por nombre)");
        System.out.println("7.  Buscar Productos por Rango de Precio");
        System.out.println("8.  Ver Historial de Ventas (Matriz)");
        System.out.println("9.  Editar Producto Existente");
        System.out.println("10. Cancelar / Devolver Venta por Ticket");
        System.out.println("11. Alertas de Stock y Estado del Inventario");
        System.out.println("12. Submenu de Estadisticas y Reportes");
        System.out.println("13. Ordenar Catalogo de Productos");
        System.out.println("14. Reiniciar Turno / Limpiar Caja");
        System.out.println("15. Salir del Sistema");
        System.out.println("--------------------------------------------------");
        System.out.print("Introduce el numero de la opcion deseada (1 - 15): ");
    }

    static void mostrarCatalogo(String[] nombres, double[] precios, int[] stock, int totalProductos) {
        System.out.println("---------------- CATALOGO DE PRODUCTOS ---------------");
        for (int i = 0; i < totalProductos; i++) {
            String estado = (stock[i] == 0) ? " [AGOTADO]" : "";
            System.out.println((i + 1) + ". " + nombres[i]
                    + " -> Precio: $" + precios[i]
                    + " | Stock: " + stock[i] + estado);
        }
        System.out.println("------------------------------------------------------");
    }

    // Devuelve arreglo: [0]=exito(1/0), [1]=totalPiezasVendidas, [2]=descuentoAplicado, [3]=ivaCobrado
    static double[] registrarVenta(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int totalProductos,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            double[][] historialVentas,
            int totalTickets,
            int totalPiezasVendidas
    ) {
        mostrarCatalogo(nombres, precios, stock, totalProductos);
        System.out.print("Elige el numero del producto a vender (1 - " + totalProductos + "): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        int productoElegido = captu.nextInt();
        captu.nextLine();

        if (productoElegido < 1 || productoElegido > totalProductos) {
            System.out.println("[Error] El numero de producto seleccionado no existe.");
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        int indice = productoElegido - 1;
        if (stock[indice] == 0) {
            System.out.println("[Error] Este producto esta agotado. Usa la opcion 4 para reabastecer.");
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        System.out.print("Introduce la cantidad de piezas que el cliente desea comprar: ");
        if (!captu.hasNextInt()) {
            System.out.println("[Error] Cantidad invalida.");
            captu.nextLine();
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        int cantidad = captu.nextInt();
        captu.nextLine();

        if (cantidad <= 0 || cantidad > stock[indice]) {
            System.out.println("[Error] Cantidad no valida o stock insuficiente para " + nombres[indice] + ".");
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        double subtotalBruto = cantidad * precios[indice];
        double descuento = calcularDescuentoVenta(captu, subtotalBruto);
        if (descuento < 0) {
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        double subtotalNeto = subtotalBruto - descuento;
        double iva = subtotalNeto * TASA_IVA;
        double totalPagar = subtotalNeto + iva;

        System.out.println("Subtotal: $" + subtotalBruto
                + " | Descuento: $" + descuento
                + " | IVA (16%): $" + iva);
        System.out.print("El TOTAL a pagar es: $" + totalPagar + ". Ingresa con cuanto paga el cliente: $");

        if (!captu.hasNextDouble()) {
            System.out.println("[Error] Monto invalido.");
            captu.nextLine();
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        double dineroRecibido = captu.nextDouble();
        captu.nextLine();

        if (dineroRecibido < totalPagar) {
            System.out.println("[Error] El dinero recibido es menor al total a pagar. Venta cancelada.");
            return new double[]{0, totalPiezasVendidas, 0, 0};
        }

        double cambio = dineroRecibido - totalPagar;
        stock[indice] -= cantidad;
        piezasVendidasProd[indice] += cantidad;
        ingresosProd[indice] += totalPagar;
        totalPiezasVendidas += cantidad;

        historialVentas[totalTickets][0] = totalTickets + 1;
        historialVentas[totalTickets][1] = indice;
        historialVentas[totalTickets][2] = cantidad;
        historialVentas[totalTickets][3] = subtotalNeto;
        historialVentas[totalTickets][4] = descuento;
        historialVentas[totalTickets][5] = totalPagar;

        System.out.println("================ TICKET DE VENTA ================");
        System.out.println("Ticket #:        " + (totalTickets + 1));
        System.out.println("Articulo:        " + nombres[indice]);
        System.out.println("Piezas:          " + cantidad);
        System.out.println("Subtotal bruto:  $" + subtotalBruto);
        System.out.println("Descuento:      -$" + descuento);
        System.out.println("Subtotal neto:   $" + subtotalNeto);
        System.out.println("IVA (16%):      +$" + iva);
        System.out.println("TOTAL COBRADO:   $" + totalPagar);
        System.out.println("Pago recibido:   $" + dineroRecibido);
        System.out.println("Cambio cliente:  $" + cambio);
        System.out.println("=================================================");

        return new double[]{1, totalPiezasVendidas, descuento, iva};
    }

    static double calcularDescuentoVenta(Scanner captu, double subtotalBruto) {
        System.out.println("¿Deseas aplicar descuento a esta venta?");
        System.out.println("1. Sin descuento");
        System.out.println("2. Descuento por porcentaje (%)");
        System.out.println("3. Descuento por monto fijo ($)");
        System.out.print("Elige una opcion (1 - 3): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Opcion invalida. Venta cancelada.");
            captu.nextLine();
            return -1;
        }
        int tipoDesc = captu.nextInt();
        captu.nextLine();

        if (tipoDesc == 1) {
            return 0.0;
        } else if (tipoDesc == 2) {
            System.out.print("Ingresa el porcentaje de descuento (1 - 50): ");
            if (!captu.hasNextDouble()) {
                System.out.println("[Error] Porcentaje invalido.");
                captu.nextLine();
                return -1;
            }
            double porcentaje = captu.nextDouble();
            captu.nextLine();
            if (porcentaje <= 0 || porcentaje > 50) {
                System.out.println("[Error] El porcentaje debe estar entre 1% y 50%.");
                return -1;
            }
            return subtotalBruto * (porcentaje / 100.0);
        } else if (tipoDesc == 3) {
            System.out.print("Ingresa el monto de descuento en pesos ($): ");
            if (!captu.hasNextDouble()) {
                System.out.println("[Error] Monto invalido.");
                captu.nextLine();
                return -1;
            }
            double monto = captu.nextDouble();
            captu.nextLine();
            if (monto <= 0 || monto >= subtotalBruto) {
                System.out.println("[Error] El descuento debe ser mayor a 0 y menor al subtotal.");
                return -1;
            }
            return monto;
        } else {
            System.out.println("[Error] Opcion de descuento no valida.");
            return -1;
        }
    }

    static void consultarInventario(
            String[] nombres,
            double[] precios,
            int[] stock,
            int[] piezasVendidasProd,
            int totalProductos
    ) {
        System.out.println("----------------- INVENTARIO DETALLADO -----------------");
        for (int i = 0; i < totalProductos; i++) {
            String estado = "";
            if (stock[i] == 0) {
                estado = " <- AGOTADO";
            } else if (stock[i] <= UMBRAL_STOCK_BAJO) {
                estado = " <- STOCK BAJO";
            }
            double valorLinea = precios[i] * stock[i];
            System.out.println((i + 1) + ". " + nombres[i]
                    + " | Precio: $" + precios[i]
                    + " | Stock: " + stock[i] + " piezas"
                    + " | Valor stock: $" + valorLinea
                    + " | Vendidas hoy: " + piezasVendidasProd[i] + estado);
        }
        System.out.println("Precio promedio del catalogo: $" + calcularPromedioPrecios(precios, totalProductos));
        System.out.println("Valor total del inventario:   $" + calcularValorInventario(precios, stock, totalProductos));
        System.out.println("--------------------------------------------------------");
    }

    static void reabastecerStock(Scanner captu, String[] nombres, int[] stock, int totalProductos) {
        System.out.println("--------------- REABASTECER INVENTARIO ---------------");
        for (int i = 0; i < totalProductos; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " | Stock actual: " + stock[i]);
        }
        System.out.print("Elige el numero del producto a reabastecer (1 - " + totalProductos + "): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return;
        }

        int prodElegido = captu.nextInt();
        captu.nextLine();

        if (prodElegido < 1 || prodElegido > totalProductos) {
            System.out.println("[Error] Numero de producto no valido.");
            return;
        }

        System.out.print("Cuantas piezas deseas agregar al stock?: ");
        if (!captu.hasNextInt()) {
            System.out.println("[Error] Cantidad invalida.");
            captu.nextLine();
            return;
        }

        int piezasAgregar = captu.nextInt();
        captu.nextLine();

        if (piezasAgregar <= 0) {
            System.out.println("[Error] Debes ingresar una cantidad mayor a 0.");
            return;
        }

        int indice = prodElegido - 1;
        stock[indice] += piezasAgregar;
        System.out.println("Stock actualizado. " + nombres[indice] + " ahora tiene " + stock[indice] + " piezas.");
    }

    static int agregarProductoNuevo(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            int totalProductos
    ) {
        if (totalProductos >= MAX_PRODUCTOS) {
            System.out.println("[Error] Ya se alcanzo el limite maximo de " + MAX_PRODUCTOS + " productos.");
            return totalProductos;
        }

        System.out.println("--------------- REGISTRAR PRODUCTO NUEVO ---------------");
        System.out.print("Ingresa el nombre del nuevo producto: ");
        String nombreNuevo = captu.nextLine().trim();

        if (nombreNuevo.isEmpty()) {
            System.out.println("[Error] El nombre no puede estar vacio.");
            return totalProductos;
        }

        System.out.print("Ingresa el precio unitario ($): ");
        if (!captu.hasNextDouble()) {
            System.out.println("[Error] Precio invalido.");
            captu.nextLine();
            return totalProductos;
        }
        double precioNuevo = captu.nextDouble();
        captu.nextLine();

        if (precioNuevo <= 0) {
            System.out.println("[Error] El precio debe ser mayor a 0.");
            return totalProductos;
        }

        System.out.print("Ingresa el stock inicial (piezas): ");
        if (!captu.hasNextInt()) {
            System.out.println("[Error] Stock invalido.");
            captu.nextLine();
            return totalProductos;
        }
        int stockInicial = captu.nextInt();
        captu.nextLine();

        if (stockInicial < 0) {
            System.out.println("[Error] El stock inicial no puede ser negativo.");
            return totalProductos;
        }

        nombres[totalProductos] = nombreNuevo;
        precios[totalProductos] = precioNuevo;
        stock[totalProductos] = stockInicial;
        piezasVendidasProd[totalProductos] = 0;
        ingresosProd[totalProductos] = 0.0;
        totalProductos++;

        System.out.println("Producto '" + nombreNuevo + "' agregado con exito. Total de productos: " + totalProductos);
        return totalProductos;
    }

    static void buscarProducto(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int totalProductos
    ) {
        System.out.println("----------------- BUSCAR PRODUCTO -----------------");
        System.out.print("Escribe el nombre o palabra clave a buscar: ");
        String termino = captu.nextLine().trim().toLowerCase();

        if (termino.isEmpty()) {
            System.out.println("[Error] Debes escribir algo para buscar.");
            return;
        }

        boolean encontrado = false;
        for (int i = 0; i < totalProductos; i++) {
            if (nombres[i].toLowerCase().contains(termino)) {
                String estado = (stock[i] == 0) ? " [AGOTADO]" : "";
                System.out.println((i + 1) + ". " + nombres[i]
                        + " | Precio: $" + precios[i]
                        + " | Stock: " + stock[i] + estado);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron productos que coincidan con '" + termino + "'.");
        }
        System.out.println("---------------------------------------------------");
    }

    static void buscarPorRangoPrecio(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int totalProductos
    ) {
        System.out.println("----------- BUSCAR POR RANGO DE PRECIO -----------");
        System.out.print("Ingresa el precio minimo ($): ");
        if (!captu.hasNextDouble()) {
            System.out.println("[Error] Precio minimo invalido.");
            captu.nextLine();
            return;
        }
        double precioMin = captu.nextDouble();
        captu.nextLine();

        System.out.print("Ingresa el precio maximo ($): ");
        if (!captu.hasNextDouble()) {
            System.out.println("[Error] Precio maximo invalido.");
            captu.nextLine();
            return;
        }
        double precioMax = captu.nextDouble();
        captu.nextLine();

        if (precioMin < 0 || precioMax < precioMin) {
            System.out.println("[Error] Rango de precios no valido.");
            return;
        }

        int encontrados = 0;
        for (int i = 0; i < totalProductos; i++) {
            if (precios[i] >= precioMin && precios[i] <= precioMax) {
                String estado = (stock[i] == 0) ? " [AGOTADO]" : "";
                System.out.println((i + 1) + ". " + nombres[i]
                        + " | Precio: $" + precios[i]
                        + " | Stock: " + stock[i] + estado);
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("No hay productos entre $" + precioMin + " y $" + precioMax + ".");
        } else {
            System.out.println("Total de productos encontrados: " + encontrados);
        }
        System.out.println("--------------------------------------------------");
    }

    static void mostrarHistorialVentas(
            double[][] historialVentas,
            boolean[] ticketCancelado,
            int totalTickets,
            String[] nombres
    ) {
        System.out.println("-------------- HISTORIAL DE VENTAS DEL DIA --------------");
        if (totalTickets == 0) {
            System.out.println("Aun no se han registrado ventas hoy.");
            System.out.println("---------------------------------------------------------");
            return;
        }

        for (int i = 0; i < totalTickets; i++) {
            int ticket = (int) historialVentas[i][0];
            int idxProd = (int) historialVentas[i][1];
            int cant = (int) historialVentas[i][2];
            double desc = historialVentas[i][4];
            double total = historialVentas[i][5];
            String estado = ticketCancelado[i] ? " [CANCELADO]" : " [ACTIVO]";

            System.out.println("Ticket #" + ticket
                    + " | Producto: " + nombres[idxProd]
                    + " | Piezas: " + cant
                    + " | Desc: $" + desc
                    + " | Total c/IVA: $" + total + estado);
        }
        System.out.println("---------------------------------------------------------");
    }

    static void editarProducto(Scanner captu, String[] nombres, double[] precios, int totalProductos) {
        System.out.println("----------------- EDITAR PRODUCTO -----------------");
        for (int i = 0; i < totalProductos; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " | Precio actual: $" + precios[i]);
        }
        System.out.print("Elige el numero del producto a editar (1 - " + totalProductos + "): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return;
        }
        int prodElegido = captu.nextInt();
        captu.nextLine();

        if (prodElegido < 1 || prodElegido > totalProductos) {
            System.out.println("[Error] Numero de producto no valido.");
            return;
        }

        int indice = prodElegido - 1;
        System.out.println("1. Cambiar solo nombre");
        System.out.println("2. Cambiar solo precio");
        System.out.println("3. Cambiar nombre y precio");
        System.out.print("Elige una opcion (1 - 3): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Opcion invalida.");
            captu.nextLine();
            return;
        }
        int tipoEdicion = captu.nextInt();
        captu.nextLine();

        if (tipoEdicion == 1 || tipoEdicion == 3) {
            System.out.print("Ingresa el nuevo nombre: ");
            String nuevoNombre = captu.nextLine().trim();
            if (nuevoNombre.isEmpty()) {
                System.out.println("[Error] El nombre no puede quedar vacio.");
                return;
            }
            nombres[indice] = nuevoNombre;
        }

        if (tipoEdicion == 2 || tipoEdicion == 3) {
            System.out.print("Ingresa el nuevo precio ($): ");
            if (!captu.hasNextDouble()) {
                System.out.println("[Error] Precio invalido.");
                captu.nextLine();
                return;
            }
            double nuevoPrecio = captu.nextDouble();
            captu.nextLine();
            if (nuevoPrecio <= 0) {
                System.out.println("[Error] El precio debe ser mayor a 0.");
                return;
            }
            precios[indice] = nuevoPrecio;
        }

        if (tipoEdicion < 1 || tipoEdicion > 3) {
            System.out.println("[Error] Opcion de edicion no valida.");
            return;
        }

        System.out.println("Producto actualizado: " + nombres[indice] + " -> $" + precios[indice]);
    }

    // Devuelve: [0]=exito(1/0), [1]=totalPiezasVendidas, [2]=totalTicketsActivos, [3]=descuentoDevuelto, [4]=ivaDevuelto
    static double[] cancelarVenta(
            Scanner captu,
            String[] nombres,
            int[] stock,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            double[][] historialVentas,
            boolean[] ticketCancelado,
            int totalTickets,
            int totalPiezasVendidas,
            int totalTicketsActivos
    ) {
        if (totalTickets == 0) {
            System.out.println("[Aviso] No hay ventas registradas para cancelar.");
            return new double[]{0, totalPiezasVendidas, totalTicketsActivos, 0, 0};
        }

        mostrarHistorialVentas(historialVentas, ticketCancelado, totalTickets, nombres);
        System.out.print("Ingresa el numero de ticket a cancelar (1 - " + totalTickets + "): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return new double[]{0, totalPiezasVendidas, totalTicketsActivos, 0, 0};
        }

        int numTicket = captu.nextInt();
        captu.nextLine();

        if (numTicket < 1 || numTicket > totalTickets) {
            System.out.println("[Error] Numero de ticket fuera de rango.");
            return new double[]{0, totalPiezasVendidas, totalTicketsActivos, 0, 0};
        }

        int idxVenta = numTicket - 1;
        if (ticketCancelado[idxVenta]) {
            System.out.println("[Error] Ese ticket ya fue cancelado anteriormente.");
            return new double[]{0, totalPiezasVendidas, totalTicketsActivos, 0, 0};
        }

        int idxProd = (int) historialVentas[idxVenta][1];
        int cant = (int) historialVentas[idxVenta][2];
        double subNeto = historialVentas[idxVenta][3];
        double desc = historialVentas[idxVenta][4];
        double total = historialVentas[idxVenta][5];
        double ivaDevuelto = total - subNeto;

        stock[idxProd] += cant;
        piezasVendidasProd[idxProd] -= cant;
        ingresosProd[idxProd] -= total;
        totalPiezasVendidas -= cant;
        totalTicketsActivos--;
        ticketCancelado[idxVenta] = true;

        System.out.println("Ticket #" + numTicket + " cancelado. Se devolvieron " + cant
                + " piezas de " + nombres[idxProd] + " al stock.");

        return new double[]{1, totalPiezasVendidas, totalTicketsActivos, desc, ivaDevuelto};
    }

    static double calcularValorInventario(double[] precios, int[] stock, int totalProductos) {
        double valorTotal = 0.0;
        for (int i = 0; i < totalProductos; i++) {
            valorTotal += precios[i] * stock[i];
        }
        return valorTotal;
    }

    static double calcularPromedioPrecios(double[] precios, int totalProductos) {
        if (totalProductos == 0) {
            return 0.0;
        }
        double sumaPrecios = 0.0;
        for (int i = 0; i < totalProductos; i++) {
            sumaPrecios += precios[i];
        }
        return sumaPrecios / totalProductos;
    }

    static void mostrarAlertasYValorInventario(
            String[] nombres,
            double[] precios,
            int[] stock,
            int totalProductos
    ) {
        int contAgotados = 0;
        int contStockBajo = 0;
        int contStockSano = 0;

        System.out.println("----------- ALERTAS DE STOCK Y VALOR DEL INVENTARIO -----------");
        System.out.println("Productos agotados (stock = 0):");
        for (int i = 0; i < totalProductos; i++) {
            if (stock[i] == 0) {
                System.out.println("  - " + nombres[i]);
                contAgotados++;
            }
        }
        if (contAgotados == 0) {
            System.out.println("  Ninguno.");
        }

        System.out.println("Productos con stock bajo (1 a " + UMBRAL_STOCK_BAJO + " piezas):");
        for (int i = 0; i < totalProductos; i++) {
            if (stock[i] > 0 && stock[i] <= UMBRAL_STOCK_BAJO) {
                System.out.println("  - " + nombres[i] + " (" + stock[i] + " piezas)");
                contStockBajo++;
            } else if (stock[i] > UMBRAL_STOCK_BAJO) {
                contStockSano++;
            }
        }
        if (contStockBajo == 0) {
            System.out.println("  Ninguno.");
        }

        System.out.println("--- Resumen de estado del catalogo ---");
        System.out.println("Agotados: " + contAgotados
                + " | Stock bajo: " + contStockBajo
                + " | Stock normal: " + contStockSano);
        System.out.println("Precio promedio del catalogo:     $"
                + calcularPromedioPrecios(precios, totalProductos));
        System.out.println("Valor total del inventario actual: $"
                + calcularValorInventario(precios, stock, totalProductos));
        System.out.println("---------------------------------------------------------------");
    }

    static void menuReportes(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            double[][] historialVentas,
            boolean[] ticketCancelado,
            int totalProductos,
            int totalTickets,
            int totalTicketsActivos,
            double totalDineroCaja,
            double totalDescuentosDia,
            double totalIvaDia
    ) {
        int subOpcion = 0;
        do {
            System.out.println("------------- SUBMENU DE ESTADISTICAS Y REPORTES -------------");
            System.out.println("1. Producto mas vendido y menos vendido");
            System.out.println("2. Venta (ticket) mas alta del dia");
            System.out.println("3. Resumen financiero y ticket promedio");
            System.out.println("4. Volver al menu principal");
            System.out.print("Elige una opcion (1 - 4): ");

            if (!captu.hasNextInt()) {
                System.out.println("[Error] Entrada invalida.");
                captu.nextLine();
                continue;
            }
            subOpcion = captu.nextInt();
            captu.nextLine();

            switch (subOpcion) {
                case 1:
                    int idxMasVendido = 0;
                    int idxMenosVendido = 0;
                    for (int i = 1; i < totalProductos; i++) {
                        if (piezasVendidasProd[i] > piezasVendidasProd[idxMasVendido]) {
                            idxMasVendido = i;
                        }
                        if (piezasVendidasProd[i] < piezasVendidasProd[idxMenosVendido]) {
                            idxMenosVendido = i;
                        }
                    }
                    System.out.println("Producto MAS vendido: " + nombres[idxMasVendido]
                            + " (" + piezasVendidasProd[idxMasVendido] + " piezas | $"
                            + ingresosProd[idxMasVendido] + ")");
                    System.out.println("Producto MENOS vendido: " + nombres[idxMenosVendido]
                            + " (" + piezasVendidasProd[idxMenosVendido] + " piezas | $"
                            + ingresosProd[idxMenosVendido] + ")");
                    break;

                case 2:
                    int idxMejorTicket = -1;
                    for (int i = 0; i < totalTickets; i++) {
                        if (!ticketCancelado[i]) {
                            if (idxMejorTicket == -1 || historialVentas[i][5] > historialVentas[idxMejorTicket][5]) {
                                idxMejorTicket = i;
                            }
                        }
                    }
                    if (idxMejorTicket == -1) {
                        System.out.println("No hay ventas activas registradas hoy.");
                    } else {
                        int numTicket = (int) historialVentas[idxMejorTicket][0];
                        int idxProd = (int) historialVentas[idxMejorTicket][1];
                        int cant = (int) historialVentas[idxMejorTicket][2];
                        double total = historialVentas[idxMejorTicket][5];
                        System.out.println("Venta mas alta: Ticket #" + numTicket
                                + " | " + nombres[idxProd] + " (" + cant + " piezas)"
                                + " | Total: $" + total);
                    }
                    break;

                case 3:
                    double subtotalNetoTotal = totalDineroCaja - totalIvaDia;
                    double promedioPorVenta = (totalTicketsActivos > 0)
                            ? (totalDineroCaja / totalTicketsActivos)
                            : 0.0;
                    System.out.println("Descuentos otorgados hoy:  $" + totalDescuentosDia);
                    System.out.println("Ventas netas sin IVA:      $" + subtotalNetoTotal);
                    System.out.println("IVA recaudado (16%):       $" + totalIvaDia);
                    System.out.println("TOTAL NETO EN CAJA:        $" + totalDineroCaja);
                    System.out.println("Ticket promedio por venta: $" + promedioPorVenta);
                    break;

                case 4:
                    System.out.println("Regresando al menu principal...");
                    break;

                default:
                    System.out.println("[Error] Opcion no valida (1 - 4).");
            }
        } while (subOpcion != 4);
    }

    static void ordenarProductos(
            Scanner captu,
            String[] nombres,
            double[] precios,
            int[] stock,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            double[][] historialVentas,
            int totalTickets,
            int totalProductos
    ) {
        System.out.println("---------------- ORDENAR CATALOGO ----------------");
        System.out.println("1. Ordenar por precio (de menor a mayor)");
        System.out.println("2. Ordenar por stock (de menor a mayor)");
        System.out.print("Elige una opcion (1 - 2): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return;
        }
        int criterio = captu.nextInt();
        captu.nextLine();

        if (criterio != 1 && criterio != 2) {
            System.out.println("[Error] Opcion no valida.");
            return;
        }

        // Ordenamiento por intercambio (for anidados) manteniendo sincronizados los arreglos paralelos
        for (int i = 0; i < totalProductos - 1; i++) {
            for (int j = i + 1; j < totalProductos; j++) {
                boolean debeIntercambiar = false;
                if (criterio == 1 && precios[j] < precios[i]) {
                    debeIntercambiar = true;
                } else if (criterio == 2 && stock[j] < stock[i]) {
                    debeIntercambiar = true;
                }

                if (debeIntercambiar) {
                    String tempNombre = nombres[i];
                    nombres[i] = nombres[j];
                    nombres[j] = tempNombre;

                    double tempPrecio = precios[i];
                    precios[i] = precios[j];
                    precios[j] = tempPrecio;

                    int tempStock = stock[i];
                    stock[i] = stock[j];
                    stock[j] = tempStock;

                    int tempVendidas = piezasVendidasProd[i];
                    piezasVendidasProd[i] = piezasVendidasProd[j];
                    piezasVendidasProd[j] = tempVendidas;

                    double tempIngresos = ingresosProd[i];
                    ingresosProd[i] = ingresosProd[j];
                    ingresosProd[j] = tempIngresos;

                    // Actualiza tambien el indice guardado en el historial de ventas
                    for (int k = 0; k < totalTickets; k++) {
                        int idxActual = (int) historialVentas[k][1];
                        if (idxActual == i) {
                            historialVentas[k][1] = j;
                        } else if (idxActual == j) {
                            historialVentas[k][1] = i;
                        }
                    }
                }
            }
        }

        System.out.println("Catalogo ordenado correctamente.");
        mostrarCatalogo(nombres, precios, stock, totalProductos);
    }

    static boolean reiniciarTurno(
            Scanner captu,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            boolean[] ticketCancelado,
            int totalProductos,
            int totalTickets
    ) {
        System.out.println("-------------- REINICIAR TURNO / CAJA --------------");
        System.out.println("Esto pondra en cero las ventas del dia (mantiene productos y stock actual).");
        System.out.print("¿Seguro que deseas continuar? (1 = Si, 2 = No): ");

        if (!captu.hasNextInt()) {
            System.out.println("[Error] Entrada invalida.");
            captu.nextLine();
            return false;
        }
        int confirmacion = captu.nextInt();
        captu.nextLine();

        if (confirmacion != 1) {
            System.out.println("Operacion cancelada.");
            return false;
        }

        for (int i = 0; i < totalProductos; i++) {
            piezasVendidasProd[i] = 0;
            ingresosProd[i] = 0.0;
        }
        for (int i = 0; i < totalTickets; i++) {
            ticketCancelado[i] = false;
        }

        System.out.println("Turno reiniciado. Caja y estadisticas del dia en cero.");
        return true;
    }

    static void mostrarCierreFinal(int totalTicketsActivos, int totalPiezasVendidas, double totalDineroCaja) {
        System.out.println("==================================================");
        System.out.println("         RESUMEN DE CIERRE DEL SISTEMA            ");
        System.out.println("==================================================");
        System.out.println("Ventas activas en sesion:  " + totalTicketsActivos);
        System.out.println("Piezas vendidas en sesion: " + totalPiezasVendidas);
        System.out.println("Total acumulado en caja:   $" + totalDineroCaja);
        System.out.println("Saliendo del sistema de punto de venta... ¡Hasta luego!");
        System.out.println("==================================================");
    }

    static double sumarIngresos(double[] ingresosProd, int totalProductos) {
        double suma = 0.0;
        for (int i = 0; i < totalProductos; i++) {
            suma += ingresosProd[i];
        }
        return suma;
    }

    static void corteDeCaja(
            String[] nombres,
            int[] stock,
            double[] precios,
            int[] piezasVendidasProd,
            double[] ingresosProd,
            int totalProductos,
            double totalDineroCaja,
            double totalDescuentosDia,
            double totalIvaDia,
            int totalPiezasVendidas,
            int totalTickets,
            int totalTicketsActivos
    ) {
        System.out.println("------------------ CORTE DE CAJA ------------------");
        System.out.println("Tickets registrados en el dia: " + totalTickets
                + " (Activos: " + totalTicketsActivos
                + ", Cancelados: " + (totalTickets - totalTicketsActivos) + ")");
        System.out.println("Total de piezas vendidas netas: " + totalPiezasVendidas);
        System.out.println("Total descuentos aplicados:    $" + totalDescuentosDia);
        System.out.println("Total IVA recaudado (16%):     $" + totalIvaDia);
        System.out.println("Ingresos netos en caja:        $" + totalDineroCaja);
        System.out.println("Valor actual del inventario:   $"
                + calcularValorInventario(precios, stock, totalProductos));

        int idxMasVendido = 0;
        for (int i = 1; i < totalProductos; i++) {
            if (piezasVendidasProd[i] > piezasVendidasProd[idxMasVendido]) {
                idxMasVendido = i;
            }
        }
        if (piezasVendidasProd[idxMasVendido] > 0) {
            System.out.println("Producto mas vendido (piezas): " + nombres[idxMasVendido]
                    + " (" + piezasVendidasProd[idxMasVendido] + " piezas)");
        } else {
            System.out.println("Producto mas vendido (piezas): Ninguno con ventas activas");
        }

        System.out.println("--- Desglose por producto ---");
        for (int i = 0; i < totalProductos; i++) {
            System.out.println(nombres[i]
                    + " -> Vendidas: " + piezasVendidasProd[i]
                    + " | Ingresos c/IVA: $" + ingresosProd[i]
                    + " | Stock restante: " + stock[i]);
        }
        System.out.println("-----------------------------------------------------");
    }
}