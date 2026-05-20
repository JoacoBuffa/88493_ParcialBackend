package org.example.service;

import org.example.model.*;
import org.example.repository.ConsumoRepository;

import java.util.List;
import java.util.stream.Stream;

public class ConsumoService {

    private final ConsumoRepository consumoRepository;

    private final TarjetaService tarjetaService;

    private final CotizacionService cotizacionService;

    public ConsumoService() {

        this.consumoRepository = new ConsumoRepository();

        this.tarjetaService = new TarjetaService();

        this.cotizacionService = new CotizacionService();
    }

    public Consumo registrarConsumo(Long idTarjeta,
                                    Float monto,
                                    Integer dia,
                                    Integer mes,
                                    Integer anio,
                                    String moneda) {

        Tarjeta tarjeta = tarjetaService.buscarPorId(idTarjeta);

        if (tarjeta == null) {
            throw new RuntimeException("La tarjeta no existe");
        }

        Cotizacion cotizacion = cotizacionService.getCotizacion(moneda);

        if (cotizacion == null) {
            throw new RuntimeException("Moneda inválida");
        }

        Float montoEnPesos = monto * cotizacion.getTasaCambio();

        Float consumido = calcularTotalConsumido(tarjeta.getId());

        if (consumido + montoEnPesos > tarjeta.getLimiteCredito()) {
            throw new RuntimeException("Límite de crédito excedido");
        }

        Consumo consumo = new Consumo();

        consumo.setTarjeta(tarjeta);
        consumo.setMonto(monto);
        consumo.setDia(dia);
        consumo.setMes(mes);
        consumo.setAnio(anio);
        consumo.setMoneda(cotizacion);

        consumoRepository.add(consumo);

        return consumo;
    }

    public Consumo actualizarConsumo(Long idConsumo,
                                     Float monto,
                                     Integer dia,
                                     Integer mes,
                                     Integer anio,
                                     String rubro) {

        Consumo consumo = consumoRepository.getById(idConsumo);

        if (consumo == null) {
            throw new RuntimeException("El consumo no existe");
        }

        consumo.setMonto(monto);
        consumo.setDia(dia);
        consumo.setMes(mes);
        consumo.setAnio(anio);
        consumo.setRubro(rubro);

        consumoRepository.update(consumo);

        return consumo;
    }
    public Float calcularTotalConsumido(Long idTarjeta) {

        List<Consumo> consumos = consumoRepository
                .findByTarjeta(
                        tarjetaService.buscarPorId(idTarjeta)
                );

        return consumos.stream()
                .map(consumo ->
                        consumo.getMonto() *
                                consumo.getMoneda().getTasaCambio()
                )
                .reduce(0f, Float::sum);
    }

    public List<Consumo> obtenerConsumosPorPeriodo(String nroTarjeta,
                                                   Integer mes,
                                                   Integer anio) {

        Long idTarjeta = tarjetaService.buscarIdPorNumero(nroTarjeta);

        return consumoRepository.findByTarjetaAndPeriodo(
                idTarjeta,
                mes,
                anio
        );
    }

    public List<Consumo> obtenerTodos() {
        return consumoRepository.getAll();
    }

    public Stream<Consumo> obtenerTodosStream() {
        return consumoRepository.getAllStream();
    }
    public Consumo eliminarConsumo(Long idConsumo) {

        Consumo consumo = consumoRepository.getById(idConsumo);

        if (consumo == null) {
            throw new RuntimeException("El consumo no existe");
        }
        System.out.println("Se elimino " + consumo);
        return consumoRepository.delete(idConsumo);

    }
}