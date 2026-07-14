package com.csc340.crud_api.characters;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {
    List<Character> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String nameKeyword,
            String descriptionKeyword);

    List<Character> findByRoleContainingIgnoreCase(String role);

    List<Character> findByUniverseContainingIgnoreCase(String universe);

    List<Character> findByBackgroundContainingIgnoreCase(String background);

    List<Character> findByAbilitiesContainingIgnoreCase(String abilities);


    List<Character> findByPersonalityContainingIgnoreCase(String personality);

    List<Character> findByFirstAppearanceContainingIgnoreCase(String firstAppearance);

}
