package org.example.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "LIQUIDACIONES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"tarjeta"})

public class Liquidacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_TARJETA", nullable = false, foreignKey = @ForeignKey(name = "fk_liquidacion_tarjeta"), referencedColumnName = "ID")
    private Tarjeta tarjeta;

    @Column(name = "MES", nullable = false)
    private Integer mes;

    @Column(name = "ANIO", nullable = false)
    private Integer anio;

    @Column(name = "TOTAL_A_PAGAR", nullable = false)
    private Float totalAPagar;

    @Column(name = "TOTAL_CONSUMOS", nullable = false)
    private Float totalConsumos;

    @Column(name = "TOTAL_IMPUESTOS", nullable = false)
    private Float totalImpuestos;

    @Column(name = "TOTAL_DESCUENTOS", nullable = false)
    private Float totalDescuentos;
}
