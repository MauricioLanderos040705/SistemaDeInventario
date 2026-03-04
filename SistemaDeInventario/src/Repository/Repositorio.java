package Repository;

import java.util.List;

public interface Repositorio<T> {

    void agregar(T objeto);
    void eliminar(int indice);
    List<T> obtenerTodos();
}

