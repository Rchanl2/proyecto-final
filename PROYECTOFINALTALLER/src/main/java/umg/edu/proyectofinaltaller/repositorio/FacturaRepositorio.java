package umg.edu.proyectofinaltaller.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.proyectofinaltaller.modelo.Factura;

@Repository
public interface FacturaRepositorio extends JpaRepository<Factura, Long> {}
