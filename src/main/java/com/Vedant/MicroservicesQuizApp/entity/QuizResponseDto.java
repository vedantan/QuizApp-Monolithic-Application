package com.Vedant.MicroservicesQuizApp.entity;


public class QuizResponseDto {

    private Integer id;
    private String Response;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getResponse() {
        return Response;
    }

    public void setResponse(String response) {
        Response = response;
    }

    public QuizResponseDto() {

    }

    public QuizResponseDto(Integer id, String response) {
        this.id = id;
        Response = response;
    }
}
