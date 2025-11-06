package umg.edu.proyectofinaltaller.repositorio;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.proyectofinaltaller.modelo.Cliente;
import umg.edu.proyectofinaltaller.modelo.Factura;
import umg.edu.proyectofinaltaller.modelo.Servicio;
import umg.edu.proyectofinaltaller.modelo.Vehiculo;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {}

