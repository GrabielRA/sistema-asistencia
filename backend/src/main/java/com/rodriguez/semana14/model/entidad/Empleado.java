package com.rodriguez.semana14.model.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor           //con esto ya no es necesario crear getters y setters 
public class Empleado {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;    //id

    //nombre
    @Column(name = "nombre", nullable = false)    //Si ponemos nombre igual a la tabla ya no es necesario el columnname solo se podria usar el null
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 40, message = "El nombre debe tener  entre 2 y 0 caracteres")
    private String nombre; 


    //apellido
    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 40, message = "El apellido debe tener  entre 2 y 40 caracteres")
    @Column( nullable = false) 
    private String apellido;

    //email
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "el email debe ser valido")
    @Column( nullable = false, unique = true) 
    private String email;

    //cargo
    @Column( nullable = false) 
    private String cargo;

    //salario
    @Column( nullable = false) 
    private Double salario;

    //area
    @Column( nullable = false) 
    private String area;


    //lombok ya interpreta por ello ya no es necesario getters ni setters

}
