package co.taquilla.taquilla_api.pagos;

import org.springframework.stereotype.Component;

@Component
public class PasarelaPagoSimulada implements PasarelaPago {

    private static final int CUPO_TARJETA_DE_PRUEBA = 1000000;

    @Override
    public boolean cobrar(int valor) {
        System.out.println("Cobrando $" + valor + " en la pasarela de pagos...");
        return valor <= CUPO_TARJETA_DE_PRUEBA;
    }
}
