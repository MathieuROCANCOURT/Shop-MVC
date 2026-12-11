package fr.fms.shopmvc.dao;

import fr.fms.shopmvc.entities.Command;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandRepository extends JpaRepository<Command, Long> {
}
