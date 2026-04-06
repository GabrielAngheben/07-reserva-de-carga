package exercicio01.carga;

import exercicio01.cliente.Cliente;

import java.util.Random;

public class Carga {
private int id;
private String destino;
private double peso;
private Cliente cliente;

    public Carga(String destino, int id, double peso) {
        this.destino = destino;
        this.cliente = cliente;
        this.id = gerarId();
        this.peso = gerarPeso();
    }

    public String getDados(){
        String aux = " ";
        aux += "ID: " + id + "\n";
        aux += "Destino: " + destino + "\n";
        aux += "Peso: " + peso + "Kg\n";
        aux += cliente.getDados();
        return aux;
    }

    public int gerarId(){
        Random rd = new Random();
        return rd.nextInt(1000, 9999);
    }

    public double gerarPeso(){
        Random rd = new Random();
        return rd.nextDouble(50,200);
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getPeso() {
        return peso;
    }
}
