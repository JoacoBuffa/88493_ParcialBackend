package org.example.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "TARJETAS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"consumos", "liquidaciones"})
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NUMERO", nullable = false, unique = true, length = 16)
    private String numero;

    @Column(name = "TITULAR", nullable = false, length = 100)
    private String titular;

    @Column(name = "LIMITE_CREDITO", nullable = false)
    private Float limiteCredito;

    //{*@OneToMany(mappedBy = "tarjeta")
    //private List<Consumo> consumos;

    //@OneToMany(mappedBy = "tarjeta")
    //private List<Liquidacion> liquidaciones;

}