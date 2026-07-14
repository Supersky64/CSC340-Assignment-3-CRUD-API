package com.csc340.crud_api.characters;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/characters")
public class CharacterApiController {
    private final CharacterService characterService;

  public CharacterApiController(CharacterService characterService) {
    this.characterService = characterService;
  }

  @GetMapping("/hello")
  public String hello() {
    return "Hello from CharacterController!";
  }

  @GetMapping
  public ResponseEntity<List<Character>> getAllCharacters() {
    List<Character> characters = characterService.getAllCharacters();
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Character> getCharacterById(@PathVariable long id) {
    Character character = characterService.getCharacterById(id);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PostMapping
  public ResponseEntity<Character> createCharacter(@RequestBody Character character) {
    Character createdCharacter = characterService.createCharacter(character);
    return ResponseEntity.ok(createdCharacter);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Character> updateCharacater(@PathVariable long id, @RequestBody Character updatedCharacter) {
    Character character = characterService.updateCharacter(id, updatedCharacter);
    if (character != null) {
      return ResponseEntity.ok(character);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCharacter(@PathVariable long id) {
    boolean deleted = characterService.deleteCharacter(id);
    if (deleted) {
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping("/search")
  public ResponseEntity<List<Character>> searchCharacter(@RequestParam String query) {
    List<Character> characters = characterService.searchCharacters(query);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/role")
  public ResponseEntity<List<Character>> getCharacterByRole(@RequestParam String role) {
    List<Character> characters = characterService.getCharactersByRole(role);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/universe")
  public ResponseEntity<List<Character>> getCharacterByUniverse(@RequestParam String universe) {
    List<Character> characters = characterService.getCharactersByUniverse(universe);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/description")
  public ResponseEntity<List<Character>> getCharacterByDescription(@RequestParam String description) {
    List<Character> characters = characterService.getCharactersByDescription(description);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/background")
  public ResponseEntity<List<Character>> getCharacterByBackground(@RequestParam String background) {
    List<Character> characters = characterService.getCharactersByBackground(background);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/abilities")
  public ResponseEntity<List<Character>> getCharacterByAbilities(@RequestParam String abilities) {
    List<Character> characters = characterService.getCharactersByAbilities(abilities);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/personality")
  public ResponseEntity<List<Character>> getCharacterByPersonality(@RequestParam String personality) {
    List<Character> characters = characterService.getCharactersByPersonality(personality);
    return ResponseEntity.ok(characters);
  }

  @GetMapping("/firstAppearance")
  public ResponseEntity<List<Character>> getCharacterByFirstAppearance(@RequestParam String firstAppearance) {
    List<Character> characters = characterService.getCharactersByFirstAppearance(firstAppearance);
    return ResponseEntity.ok(characters);
  }
  

}
