package br.com.dougssdev.noc_printers.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Table
public class Printers {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String name;
    private String ipAddress;
    private String location;
    private String snmpCommunity;

    @OneToMany(mappedBy = "printer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Supply> supplies;

    @OneToOne(mappedBy = "printer_id", cascade = CascadeType.ALL)
    private PrinterStatus status;

    private LocalDateTime createdAt = LocalDateTime.now();

}
