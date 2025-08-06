package model;
import java.util.Date;
import java.util.ArrayList;

public class Controller {

    ArrayList<Cajero> cajeros= new ArrayList<>();
    ArrayList<Pedido> pedidos=new ArrayList<>();

    public Controller() {
    }

    public boolean validateCashier(String nombre){
        boolean melo=false;
       for(int i=0;i< cajeros.size();i++){
           if (cajeros.get(i).getNombre().equals(nombre)){
               melo=true;
           }else{
                melo=false;
           }
       }
       return melo;
    }

    public void registerCashier(Date fecha,String nombre ,int edad,String relacion){
        Cajero c=new Cajero(fecha,nombre,edad,relacion);
        cajeros.add(c);
    }

    public void registerOrder(ArrayList<Productos> items, Date dia, String id, int total){
        Pedido p=new Pedido(items, dia, id, total);
        pedidos.add(p);
    }

    public void printFactura(){

    }





}
