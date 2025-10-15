package co.edu.uniquindio.fx10.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio Singleton para gestionar las motos
 */
public class MotoRepository {
    private static MotoRepository instancia;
    private List<Moto> motos;

    private MotoRepository() {
        motos = new ArrayList<>();
        // Datos de ejemplo
        motos.add(new Moto("ABC123", "Yamaha", 2023));
        motos.add(new Moto("DEF456", "Honda", 2022));
    }

    public static MotoRepository getInstancia() {
        if (instancia == null) {
            instancia = new MotoRepository();
        }
        return instancia;
    }

    public void agregarMoto(Moto moto) {
        motos.add(moto);
    }

    public List<Moto> getMotos() {
        return new ArrayList<>(motos);
    }

    public Moto buscarPorPlaca(String placa) {
        return motos.stream()
                .filter(m -> m.getPlaca().equalsIgnoreCase(placa))
                .findFirst()
                .orElse(null);
    }

    public void eliminarMoto(Moto moto) {
        motos.remove(moto);
    }
}