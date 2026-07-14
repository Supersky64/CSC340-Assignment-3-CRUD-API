package com.csc340.crud_api.characters;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonPropertyOrder({
    "id",
    "name",
    "universe",
    "role",
    "description",
    "createdAt"
})
@Entity
@Table(name = "characters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Character {
    @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String universe;

  @Column(nullable = false)
  private String role;

  private String imageUrl;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String description;

  @Column(columnDefinition = "TEXT")
  private String background;

  @Column(columnDefinition = "TEXT")
  private String abilities;

  @Column(columnDefinition = "TEXT")
  private String personality;

  @Column(columnDefinition = "TEXT")
  private String firstAppearance;

  @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
  private LocalDateTime createdAt;

  public Character(String name, String universe, String role, String imageUrl, 
    String description, String background, String abilities, String personality, String firstAppearance) {
    
    this.name = name;
    this.role = role;
    this.universe = universe;
    this.imageUrl = imageUrl;
    this.description = description;
    this.background = background;
    this.abilities = abilities;
    this.personality = personality;
    this.firstAppearance = firstAppearance;
  }

  @PrePersist
  @PreUpdate
  protected void onUpdate() {
    this.createdAt = LocalDateTime.now();
  }

}
