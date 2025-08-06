package ui;

import model.Controller;

import java.util.Scanner;

public class Main {
    Controller con= new Controller();
    Scanner sc= new Scanner(System.in);
    public static void main(String[] args) {




    }



    public void run(){
        System.out.println("Bienvenido que quieres hacer?");
        menu();
        int op=sc.nextInt();
        sc.nextLine();
        switch (op) {
            case 1:
                break;
        }
    }

    public void menu(){
        System.out.println("[1]Registrar pedido\n[2]Buscar pedido\n[3]Ver Stock\n[4]Actualizar Stock[5]Añadir cajero");
    }

    public void registrarPedido(){

    }
    public void ValidarCajero(){
        try{
            String nombre=sc.nextLine();
            con.validateCashier(nombre);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void melo(){}

}
