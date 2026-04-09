package abanobsaid.u5_w1_d1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Table {
    private int numeroTavolo;
    private int numeroMassimoCoperti;
    private TableState stato;
    private double costoCoperto;

    public String dettagliTavolo() {
        return "Tavolo{" +
                "numeroTavolo=" + numeroTavolo +
                ", numeroMassimoCoperti=" + numeroMassimoCoperti +
                ", stato=" + stato +
                ", costoCoperto=" + costoCoperto +
                '}';
    }
}