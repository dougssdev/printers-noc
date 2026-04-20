package br.com.dougssdev.noc_printers.model;

import br.com.dougssdev.noc_printers.model.enums.PrinterState;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.format.Printer;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Table
public class PrinterStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name="printer_id", nullable = false)
    private Printers printer_id;

    @Enumerated(EnumType.STRING)
    private PrinterState status;

    private LocalDateTime lastSeen;

    private LocalDateTime updatedAt;
}
