package com.nobitha.Quiz_Micro_Service.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizDto {

    @JsonProperty("categoryName")
    private String categoryName;
    @JsonProperty("noOfQuestions")
    private int noOfQuestions;
    @JsonProperty("title")
    private String title;
}
