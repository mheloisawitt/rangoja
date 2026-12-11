package rangoja.config;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIdPedido {

    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();

    private final AtomicLong proximo = new AtomicLong(1); // incremento seguro com várias threads

    private GeradorIdPedido() { }

    public static GeradorIdPedido getInstance() {
        return INSTANCIA;
    }

    public String proximoId() {
        return String.format("PED-%06d", proximo.getAndIncrement()); // PED-000001
    }
}