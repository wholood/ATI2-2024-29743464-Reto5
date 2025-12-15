package com.lab4.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data // Genera getters, setters, toString, etc. automáticamente
@NoArgsConstructor // Genera el constructor vacío
@AllArgsConstructor // Genera el constructor con todos los argumentos
public class Category {
    private Long id;
    private String name;
    private String description;
}