package br.com.dougssdev.noc_printers.model;

import br.com.dougssdev.noc_printers.model.enums.SupplyColor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.format.Printer;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Table
public class Supply {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="printer_id", nullable = false)
    private Printers printer;

    @Enumerated(EnumType.STRING)
    private SupplyColor color;

    private String description;

    private Integer maxCapacity;

    @OneToOne(mappedBy = "supply", cascade = CascadeType.ALL)
    private SupplyStatus status;

    @OneToMany(mappedBy = "supply", cascade = CascadeType.ALL)
    private List<SupplyHistory> history;
}
