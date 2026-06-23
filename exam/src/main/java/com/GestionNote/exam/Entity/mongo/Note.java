package com.GestionNote.exam.Entity.mongo;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "notes")
public class Note{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private Long etudiantId;
    private Long moduleId;

    private Double note;
    private String appreciation;

    private String session; // normale / rattrapage

    private Date dateSaisie;

    // sous-notes
    private Double tp;
    private Double controleContinu;
    private Double examen;
}