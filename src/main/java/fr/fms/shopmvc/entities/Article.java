package fr.fms.shopmvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    private String name;
    @NotBlank(message = "Le marque est obligatoire")
    @Size(min = 1, max = 50, message = "Le nom doit contenir entre 1 et 100 caractères.")
    private String brand;
    private String description;
    @NotNull(message = "Le prix est obligatoire.")
    @DecimalMin(value = "0.0", inclusive = false, message = "La valeur doit être positif.")
    @Digits(integer = 8, fraction = 2, message = "La valeur maximale est 99999999,99 €")
    private BigDecimal price;
}
