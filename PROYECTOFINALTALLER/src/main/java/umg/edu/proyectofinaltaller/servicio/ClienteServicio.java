package umg.edu.proyectofinaltaller.servicio;

import umg.edu.proyectofinaltaller.modelo.Cliente;
import umg.edu.proyectofinaltaller.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServicio<Cliente> {

    @Autowired
    private umg.edu.proyectofinaltaller.servicio.ClienteRepositorio clienteRepositorio;

    public List<Cliente> listarTodos() {
        return clienteRepositorio.findAll();
    }

    public Cliente guardar(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }
}