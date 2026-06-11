package com.nobitha.Quiz_Micro_Service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;

//    @ManyToMany
//    private List<Question> questions;
    @ElementCollection
    private List<Integer> questionIds;// we are getting the question id s from the question DB so we are changing it to integerlist

}
