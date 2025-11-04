package org.example.micoachat.repositories;


import org.example.micoachat.entities.Achat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AchatRepo extends JpaRepository<Achat, Long> {

}
