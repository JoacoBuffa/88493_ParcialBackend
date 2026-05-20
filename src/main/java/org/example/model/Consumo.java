package org.example.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "CONSUMOS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"tarjeta"})

public class Consumo {
    //Aca declaro el Id Autogenerado
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    // Aca declaro la foreign key con joinColumn, el manyToOne false es para hibernate, el nullable = false es para la bda
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_TARJETA", nullable = false, foreignKey = @ForeignKey(name = "fk_consumo_tarjeta"), referencedColumnName = "ID")
    private Tarjeta tarjeta;

    @Column(name = "MONTO", nullable = false)
    private Float monto;

    @Column(name = "DIA", nullable = false)
    private Integer dia;

    @Column(name = "MES", nullable = false)
    private Integer mes;

    @Column(name = "ANIO", nullable = false)
    private Integer anio;

    @Column(name = "RUBRO", nullable = false, length = 20)
    private String rubro;

    @ManyToOne(optional = false)
    @JoinColumn(name = "MONEDA", referencedColumnName = "MONEDA")
    private Cotizacion moneda;
}
