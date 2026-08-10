package Industria_Interface4_0;

public class EsteiraTransportadora extends MaquinaProducao implements Contratos_de_Comportamentos {
    public EsteiraTransportadora(String codigo, String nome) {
        super(codigo, nome);
    }

    @Override
    public String status() {
        return "Esteira " + nome + " [" + codigo + "] em movimento.";
    }

    @Override
    public String produzir() {
        return "Esteira movendo itens.";
    }

    @Override
    public void agendarManutencao() {
        System.out.println("-> Manutenção da Esteira agendada.");
    }

    @Override
    public void registrarFalha(String descricao) {
        System.out.println("-> Falha na Esteira: " + descricao);
    }

    @Override
    public void diagnosticar() {
        System.out.println("-> Diagnóstico da Esteira: Correia OK.");
    }
}

