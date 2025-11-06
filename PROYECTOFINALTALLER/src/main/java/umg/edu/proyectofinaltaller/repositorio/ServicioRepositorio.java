package umg.edu.proyectofinaltaller.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.proyectofinaltaller.modelo.Servicio;

@Repository
public interface ServicioRepositorio extends JpaRepository<Servicio, Long> {}
