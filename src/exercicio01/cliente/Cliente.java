package exercicio01.cliente;


public class Cliente {
    private int cnpj;
    private String cliente;

    public Cliente(String cliente, int cnpj) {
        this.cliente = cliente;
        this.cnpj = cnpj;
    }

    public String getDados(){
        String aux = "";
        aux += "CNPJ" + cnpj + "\n";
        aux += "Cliente" + cliente + "\n";
        return aux;
    }

    public int getCnpj(){
        return cnpj;

    }
}
