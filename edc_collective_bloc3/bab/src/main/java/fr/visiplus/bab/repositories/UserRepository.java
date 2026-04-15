package fr.visiplus.bab.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.visiplus.bab.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsernameAndPassword(String username, String password);
	Optional<User> findByUsername(String username); // ajouté pour vérifier l'unicité du nom d'utilisateur lors de l'inscription, et éviter les doublons
	
}
