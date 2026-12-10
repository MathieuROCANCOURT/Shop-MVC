package fr.fms.shopmvc.dao;

import fr.fms.shopmvc.entities.Command;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandRepository extends JpaRepository<Command, Long> {
    List<Command> getAllById(Long id);
}
