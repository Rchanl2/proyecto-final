package umg.edu.proyectofinaltaller.controlador;

import umg.edu.proyectofinaltaller.modelo.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import umg.edu.proyectofinaltaller.servicio.ClienteServicio;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clienteServicio.listarTodos();
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return (Cliente) clienteServicio.guardar(cliente);
    }

    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable Long id) {
        return (Cliente) clienteServicio.buscarPorId(id);
    }
}