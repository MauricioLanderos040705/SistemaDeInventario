package Repository;

import java.util.ArrayList;
import java.util.List;

public class RepositorioEnMemoria<T> implements Repositorio<T> {

    private List<T> lista = new ArrayList<>();

    @Override
    public void agregar(T objeto) {
        lista.add(objeto);
    }

    @Override
    public void eliminar(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
        }
    }

    @Override
    public List<T> obtenerTodos() {
        return lista;
    }
}