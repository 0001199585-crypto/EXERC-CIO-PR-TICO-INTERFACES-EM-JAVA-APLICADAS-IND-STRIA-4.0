package Industria_Interface4_0;

public class Robo extends MaquinaProducao implements Contratos_de_Comportamentos, ConectavelIoT {
    public Robo(String codigo, String nome) {
        super(codigo, nome);
    }

    @Override
    public String status() {
        return "Robô " + nome + " [" + codigo + "] operando normalmente.";
    }

    @Override
    public String produzir() {
        return "Robô soldando peças.";
    }

    @Override
    public void agendarManutencao() {
        System.out.println("-> Manutenção do Robô agendada.");
    }

    @Override
    public void registrarFalha(String descricao) {
        System.out.println("-> Falha no Robô: " + descricao);
    }

    @Override
    public void diagnosticar() {
        System.out.println("-> Diagnóstico do Robô: Eixos OK.");
    }

    @Override
    public void enviarDadosNuvem() {
        System.out.println("-> Robô enviando telemetria para a nuvem.");
    }

    @Override
    public void receberComando(String comando) {
        System.out.println("-> Robô recebeu comando: " + comando);
    }
}