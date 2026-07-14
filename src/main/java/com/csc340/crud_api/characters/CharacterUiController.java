package com.csc340.crud_api.characters;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/characters")
public class CharacterUiController {
    private final CharacterService characterService;

    public CharacterUiController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping
    public String getAllCharacters(Model model) {
        model.addAttribute("characters", characterService.getAllCharacters());
        return "character-list";
    }

    @GetMapping("/{id}")
    public String getCharacterById(@PathVariable Long id, Model model) {
        Character character = characterService.getCharacterById(id);
        if (character != null) {
            model.addAttribute("character", character);
            model.addAttribute("pageTitle", character.getName() + " Details");
            return "character-details";
        } else {
            return "character-not-found";
        }
    }

    @GetMapping("/new")
    public String createCharacterForm(Model model) {
        model.addAttribute("character", new Character());
        model.addAttribute("pageTitle", "Create New Character");
        return "new-character-form";
    }

    @PostMapping
    public String createCharacter(Character character, MultipartFile imageFile) {
        Character createdCharacter = characterService.createCharacter(character);
        if (createdCharacter != null) {
            if (imageFile != null && !imageFile.isEmpty()){
                characterService.saveCharacterImage(createdCharacter, imageFile);
            }
            return "redirect:/characters/" + createdCharacter.getId();
        } else {
            return "character-not-found";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteCharacter(@PathVariable Long id) {
        boolean isDeleted = characterService.deleteCharacter(id);
        if (isDeleted) {
            return "redirect:/characters";
        } else {
            return "character-not-found";
        }
    }

    @PostMapping("/update/{id}")
    public String updateCharacter(@PathVariable Long id, Character updatedCharacter, MultipartFile imageFile) {
        Character character = characterService.updateCharacter(id, updatedCharacter);
        if (character != null) {
            if (imageFile != null && !imageFile.isEmpty()) {
                characterService.saveCharacterImage(character, imageFile);
            }
            return "redirect:/characters/" + character.getId();
        } else {
            return "character-not-found";
        }
    }

    @GetMapping("/search")
    public String searchCharacters(@RequestParam String query, Model model) {
        model.addAttribute("charactersList", characterService.searchCharacters(query));
        model.addAttribute("pageTitle", "Search Results for: " + query);
        return "character-list";
    }
    
}
