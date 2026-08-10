package Industria_Interface4_0;

public abstract class DispositivoIoT extends Equipamento {
    public DispositivoIoT(String codigo, String nome) {
        super(codigo, nome);
    }

    public abstract String coletarDado();
}