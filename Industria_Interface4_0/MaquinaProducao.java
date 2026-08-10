package Industria_Interface4_0;

public abstract class MaquinaProducao extends Equipamento {
    public MaquinaProducao(String codigo, String nome) {
        super(codigo, nome);
    }

    public abstract String produzir();
}