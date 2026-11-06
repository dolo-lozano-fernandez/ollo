package com.ollo.api.dto;


/** Cuerpo de la petición de 
 * {@code POST /api/alarms/{id}/acknowledge}: comentario opcional del operador. */
 
public class AcknowledgeAlarmRequestDto {
    private String comment;

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    
    
}
