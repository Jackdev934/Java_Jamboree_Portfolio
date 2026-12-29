package com.model;


/**
 * represents the type or category of a question 
 * 
 * enum defines the differnt classifications a question 
 * can belong to. catigories help organize questions and allow 
 * users to filter or search based on specific topics or skills 
 * 
 * Algorithm Design - questions focused on creating or analyinf algorithms
 * Data Structure - questions related to data structure and their usage 
 * Behavioral - questions assessing soft skills, experiences and communication 
 * Conceptual - questions testing theoretical understanding of computer science concepts
 */
public enum QuestionType {
    ALGORITHM_DESIGN,
    DATA_STRUCTURE,
    BEHAVIORAL,
    CONCEPTUAL;
    public String toString() {
        switch (this) {
            case ALGORITHM_DESIGN:
                return "Algorithm_Design";
            case DATA_STRUCTURE:
                return "Data_Structure";
            case BEHAVIORAL:
                return "Behavioral";
            case CONCEPTUAL:
                return "Conceptual";
            default:
                return super.toString();
        }
    }
}
