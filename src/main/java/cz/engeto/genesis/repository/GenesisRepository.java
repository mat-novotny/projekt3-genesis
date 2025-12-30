package cz.engeto.genesis.repository;

import cz.engeto.genesis.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenesisRepository extends JpaRepository<User, Integer>{
    @NativeQuery("select personID from users")
    List<String> findAllpersonIDs();

}
