package br.com.dougssdev.noc_printers.model;


import br.com.dougssdev.noc_printers.model.enums.SupplyState;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Table
public class SupplyStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "supply_id", nullable = false)
    private Supply supply;

    private Integer currentLevel;

    private Double percentage;

    @Enumerated(EnumType.STRING)
    private SupplyState status;

    private LocalDateTime updateAt;

}
