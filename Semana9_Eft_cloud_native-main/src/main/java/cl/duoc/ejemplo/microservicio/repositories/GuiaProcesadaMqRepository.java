package cl.duoc.ejemplo.microservicio.repositories;

import cl.duoc.ejemplo.microservicio.entities.GuiaProcesadaMq;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuiaProcesadaMqRepository extends JpaRepository<GuiaProcesadaMq, Long> {
}
