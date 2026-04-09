package abanobsaid.u5_w1_d1.entities;

import lombok.Getter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Order {
    private int numeroOrdine;
    private OrderState stato;
    private int numeroCoperti;
    private LocalTime oraAcquisizione;
    private List<Item> elementiOrdinati;
    private Table tavolo;

    public Order(int numeroOrdine, int numeroCoperti, Table tavolo) {
        if (numeroCoperti > tavolo.getNumeroMassimoCoperti()) {
            throw new IllegalArgumentException("Il numero di coperti supera i posti disponibili del tavolo");
        }

        this.numeroOrdine = numeroOrdine;
        this.stato = OrderState.IN_CORSO;
        this.numeroCoperti = numeroCoperti;
        this.oraAcquisizione = LocalTime.now();
        this.elementiOrdinati = new ArrayList<>();
        this.tavolo = tavolo;
        this.tavolo.setStato(TableState.OCCUPATO);
    }

    public void addItem(Item item) {
        this.elementiOrdinati.add(item);
    }

    public double getTotale() {
        double totaleElementi = elementiOrdinati.stream()
                .mapToDouble(Item::getPrice)
                .sum();

        return totaleElementi + (numeroCoperti * tavolo.getCostoCoperto());
    }

    public String dettagliOrdine() {
        StringBuilder sb = new StringBuilder();

        sb.append("********* DETTAGLIO ORDINE *********\n");
        sb.append("Numero ordine: ").append(numeroOrdine).append("\n");
        sb.append("Stato ordine: ").append(stato).append("\n");
        sb.append("Numero coperti: ").append(numeroCoperti).append("\n");
        sb.append("Ora acquisizione: ").append(oraAcquisizione).append("\n");
        sb.append("Numero tavolo: ").append(tavolo.getNumeroTavolo()).append("\n");
        sb.append("Stato tavolo: ").append(tavolo.getStato()).append("\n");
        sb.append("Elementi ordinati:\n");

        for (Item item : elementiOrdinati) {
            sb.append("- ").append(item).append("\n");
        }

        sb.append("Totale ordine: ").append(String.format("%.2f", getTotale()));

        return sb.toString();
    }
}