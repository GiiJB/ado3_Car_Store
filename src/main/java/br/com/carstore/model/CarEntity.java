package br.com.carstore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cars")
public class CarEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "A cor é obrigatória")
    @Column(nullable = false)
    private String color;

    @NotBlank(message = "A marca é obrigatória")
    @Column(nullable = false)
    private String brand;

    @NotBlank(message = "O modelo é obrigatório")
    @Column(nullable = false)
    private String model;

    @NotBlank(message = "O ano é obrigatório")
    @Column(nullable = false)
    private String year;

    @NotBlank(message = "O ano do modelo é obrigatório")
    @Column(nullable = false)
    private String modelYear;

    public CarEntity() {
    }

    public CarEntity(String name, String color, String brand, String model, String year, String modelYear) {
        this.name = name;
        this.color = color;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.modelYear = modelYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getModelYear() {
        return modelYear;
    }

    public void setModelYear(String modelYear) {
        this.modelYear = modelYear;
    }
}
