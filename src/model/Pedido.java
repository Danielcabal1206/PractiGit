package model;

import java.util.ArrayList;
import java.util.Date;

public class Pedido {

    ArrayList<Productos> items= new ArrayList<>();
    Date dia;
    String id;
    int total;

    public Pedido(ArrayList<Productos> items, Date dia, String id, int total) {
        this.items = items;
        this.dia = dia;
        this.id = id;
        this.total = total;
    }

    public ArrayList<Productos> getItems() {
        return items;
    }

    public void setItems(ArrayList<Productos> items) {
        this.items = items;
    }

    public Date getDia() {
        return dia;
    }

    public void setDia(Date dia) {
        this.dia = dia;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}