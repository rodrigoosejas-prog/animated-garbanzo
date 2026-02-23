package com.seuapp.models;

import java.util.Date;

public class Feedback {
    private String id;
    private String avaliadoId; // ID do enfermeiro que está sendo avaliado
    private String avaliadorId; // ID de quem deu o feedback (pode ser anônimo)
    private String categoria; // Ex: "Comunicação", "Habilidade Técnica", "Liderança"
    private int pontuacao; // Ex: 1-5
    private String comentario;
    private Date dataFeedback;
    private String tipoAvaliador; // Ex: "Colega", "Preceptor", "Paciente"

    public Feedback() {
        // Construtor vazio para Firebase ou outras libs
    }

    public Feedback(String id, String avaliadoId, String avaliadorId, String categoria, int pontuacao, String comentario, Date dataFeedback, String tipoAvaliador) {
        this.id = id;
        this.avaliadoId = avaliadoId;
        this.avaliadorId = avaliadorId;
        this.categoria = categoria;
        this.pontuacao = pontuacao;
        this.comentario = comentario;
        this.dataFeedback = dataFeedback;
        this.tipoAvaliador = tipoAvaliador;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAvaliadoId() { return avaliadoId; }
    public void setAvaliadoId(String avaliadoId) { this.avaliadoId = avaliadoId; }
    public String getAvaliadorId() { return avaliadorId; }
    public void setAvaliadorId(String avaliadorId) { this.avaliadorId = avaliadorId; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int pontuacao) { this.pontuacao = pontuacao; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public Date getDataFeedback() { return dataFeedback; }
    public void setDataFeedback(Date dataFeedback) { this.dataFeedback = dataFeedback; }
    public String getTipoAvaliador() { return tipoAvaliador; }
    public void setTipoAvaliador(String tipoAvaliador) { this.tipoAvaliador = tipoAvaliador; }
}