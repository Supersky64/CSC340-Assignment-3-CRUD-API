package com.csc340.crud_api.characters;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CharacterService {
    private final CharacterRepository characterRepository;

    private static final String UPLOAD_DIR = "src/main/resources/static/images/";

    public CharacterService(CharacterRepository characterRepository) {
    this.characterRepository = characterRepository;
  }

  public List<Character> getAllCharacters() {
    return characterRepository.findAll();
  }

  public Character getCharacterById(long id) {
    return characterRepository.findById(id).orElse(null);
  }

  public Character createCharacter(Character character) {
    return characterRepository.save(character);
  }

  public Character updateCharacter(long id, Character updatedCharacter) {
    Character existingCharacter = characterRepository.findById(id).orElse(null);
    if (existingCharacter != null) {
      existingCharacter.setName(updatedCharacter.getName());
      existingCharacter.setRole(updatedCharacter.getRole());
      existingCharacter.setUniverse(updatedCharacter.getUniverse());
      existingCharacter.setDescription(updatedCharacter.getDescription());
      existingCharacter.setBackground(updatedCharacter.getBackground());
      existingCharacter.setAbilities(updatedCharacter.getAbilities());
      existingCharacter.setPersonality(updatedCharacter.getPersonality());
      existingCharacter.setFirstAppearance(updatedCharacter.getFirstAppearance());
      return characterRepository.save(existingCharacter);
    }
    return null;
  }

  public boolean deleteCharacter(long id) {
    if (characterRepository.existsById(id)) {
      characterRepository.deleteById(id);
      return true;
    }
    return false;
  }

  public List<Character> searchCharacters(String keyword) {
    return characterRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
  }

  public List<Character> getCharactersByRole(String role) {
    return characterRepository.findByRoleContainingIgnoreCase(role);
  }

  public List<Character> getCharactersByUniverse(String universe) {
    return characterRepository.findByUniverseContainingIgnoreCase(universe);
  }

  public List<Character> getCharactersByBackground(String background) {
    return characterRepository.findByBackgroundContainingIgnoreCase(background);
  }

  public List<Character> getCharactersByAbilities(String abilities) {
    return characterRepository.findByAbilitiesContainingIgnoreCase(abilities);
  }

  public List<Character> getCharactersByDescription(String keyword) {
    return characterRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
  }

  public List<Character> getCharactersByPersonality(String personality) {
    return characterRepository.findByPersonalityContainingIgnoreCase(personality);
  }

  public List<Character> getCharactersByFirstAppearance(String firstAppearance) {
    return characterRepository.findByFirstAppearanceContainingIgnoreCase(firstAppearance);
  }

  public void saveCharacterImage(Character character, MultipartFile imageFile) {
    String originalFilename = imageFile.getOriginalFilename();

    try {
      String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
      String fileName = "character_" + character.getId() + "." + fileExtension;
      Path filePath = Paths.get(UPLOAD_DIR + fileName);
      InputStream inputStream = imageFile.getInputStream();

      Files.createDirectories(Paths.get(UPLOAD_DIR));
      Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

      character.setImageUrl(fileName);
      characterRepository.save(character);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
  
}
