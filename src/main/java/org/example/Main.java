package org.example;

import org.example.menu.Menu;
import org.example.model.Liquidacion;
import org.example.model.Tarjeta;
import org.example.service.ConsumoService;
import org.example.service.LiquidacionService;
import org.example.service.TarjetaService;

import java.util.Scanner;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ConsumoService consumoService = new ConsumoService();
        TarjetaService tarjetaService = new TarjetaService();
        LiquidacionService liquidacionService =
                new LiquidacionService();

        Menu menu = new Menu("PARCIAL BACKEND 2026");

        // =====================================================
        // 1) LISTAR CONSUMOS
        // =====================================================

        menu.addOpcion(1, "Listar consumos", () -> {

            consumoService
                    .obtenerTodosStream()
                    .forEach(System.out::println);
        });

        // =====================================================
        // 2) LISTAR TARJETAS
        // =====================================================

        menu.addOpcion(2, "Listar tarjetas", () -> {

            tarjetaService
                    .obtenerTodasStream()
                    .forEach(System.out::println);
        });

        // =====================================================
        // 3) CONSUMOS DE TARJETA EN MES/AÑO
        // =====================================================

        menu.addOpcion(3,
                "Consumos de tarjeta por mes/año",
                () -> {

                    System.out.print("Número tarjeta: ");
                    String numero = sc.nextLine();

                    System.out.print("Mes: ");
                    Integer mes =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Año: ");
                    Integer anio =
                            Integer.parseInt(sc.nextLine());



                    consumoService
                            .obtenerConsumosPorPeriodo(numero, mes, anio)
                            .forEach(System.out::println);
                });

        // =====================================================
        // 4) TARJETAS SIN LIQUIDACIÓN
        // =====================================================

        menu.addOpcion(4,
                "Tarjetas sin liquidación",
                () -> {

                    System.out.print("Mes: ");
                    Integer mes =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Año: ");
                    Integer anio =
                            Integer.parseInt(sc.nextLine());

                    tarjetaService
                            .obtenerTodasStream()

                            .filter(tarjeta ->

                                    liquidacionService
                                            .obtenerTodasStream()

                                            .noneMatch(liquidacion ->

                                                    liquidacion.getTarjeta()
                                                            .getId()
                                                            .equals(tarjeta.getId())

                                                            &&

                                                            liquidacion.getMes()
                                                                    .equals(mes)

                                                            &&

                                                            liquidacion.getAnio()
                                                                    .equals(anio)
                                            )
                            )

                            .forEach(System.out::println);
                });

        // =====================================================
        // 5) BUSCAR LIQUIDACIÓN
        // =====================================================

        menu.addOpcion(5, "Liquidacion de una tarjeta por mes/anio",() -> {
        System.out.print("Numero de tarjeta: ");
        String numeroTarjeta = sc.nextLine();

        System.out.print("Mes: ");
        Integer mes = Integer.parseInt(sc.nextLine());

        System.out.print("Año: ");
        Integer anio = Integer.parseInt(sc.nextLine());


        System.out.println(liquidacionService.obtenerLiquidacion(numeroTarjeta, mes, anio));
        });
        // =====================================================

        menu.addOpcion(6, "Liquidaciones",() -> {
            liquidacionService.obtenerTodas().forEach(System.out::print);


        });

        menu.ejecutar();
    }
}