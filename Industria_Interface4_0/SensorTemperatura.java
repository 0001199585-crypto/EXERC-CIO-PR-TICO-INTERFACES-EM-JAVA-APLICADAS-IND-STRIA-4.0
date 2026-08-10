package Industria_Interface4_0;

public class SensorTemperatura extends DispositivoIoT implements ConectavelIoT {
    public SensorTemperatura(String codigo, String nome) {
        super(codigo, nome);
    }

    @Override
    public String status() {
        return "Sensor " + nome + " [" + codigo + "] medindo ambiente.";
    }

    @Override
    public String coletarDado() {
        return "Temperatura: 42°C";
    }

    @Override
    public void enviarDadosNuvem() {
        System.out.println("-> Sensor publicando temperatura via MQTT.");
    }

    @Override
    public void receberComando(String comando) {
        System.out.println("-> Sensor calibrando: " + comando);
    }
}