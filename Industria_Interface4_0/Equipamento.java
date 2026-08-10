package Industria_Interface4_0;

public abstract class Equipamento {
    protected String codigo;
    protected String nome;

    public Equipamento(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public abstract String status();
}
