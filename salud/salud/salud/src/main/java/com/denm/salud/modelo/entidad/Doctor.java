package com.denm.salud.modelo.entidad;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Doctor implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDoctor;

    private String nombreDoctor;
    private String apellidosDoctor;
    private String emailDoctor;
    private int edadDoctor;
    private String estadoDoctor;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "fkIdEspecialidad")
    @JsonManagedReference  // 👈 Evita bucle de serialización
    private Especialidad fkIdEspecialidad;
}
