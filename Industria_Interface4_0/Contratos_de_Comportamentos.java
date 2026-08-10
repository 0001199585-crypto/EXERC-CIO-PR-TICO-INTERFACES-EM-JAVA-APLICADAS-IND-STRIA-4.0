package Industria_Interface4_0;

public interface Contratos_de_Comportamentos {
    void agendarManutencao();

    void registrarFalha(String descricao);

    void diagnosticar();

    public interface Manutenivel {
    void agendarManutencao();
    void registrarFalha(String descricao);
    void diagnosticar();
}

    public interface ConectavelIoT {
        void enviarDadosNuvem();
        void receberComando(String comando);
    }
}
