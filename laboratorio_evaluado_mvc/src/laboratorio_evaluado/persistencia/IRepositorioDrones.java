package laboratorio_evaluado.persistencia;

import java.io.IOException;
import java.util.List;
import laboratorio_evaluado.modelo.DronEntregaAutonoma;

public interface IRepositorioDrones {
    void guardarTodos(List<DronEntregaAutonoma> drones) throws IOException;
    List<DronEntregaAutonoma> cargarTodos() throws IOException;
}
