package br.edu.iftm.techfind.model;

import java.time.LocalDate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

public class Item {

        private Long id; // id BIGINT

    @NotNull(message = "Informe se você perdeu ou encontrou o item")
    private TipoItem tipo; // tipo VARCHAR(20)

    @NotBlank(message = "Informe o título")
    @Size(max = 100, message = "O título pode ter no máximo 100 caracteres")
    private String titulo; // titulo VARCHAR(100)

    @Size(max = 500, message = "A descrição pode ter no máximo 500 caracteres")
    private String descricao; // descricao VARCHAR(500)

    @NotBlank(message = "Escolha uma categoria")
    private String categoria; // categoria VARCHAR(50)

    @NotBlank(message = "Escolha o local")
    private String localizacao; // localizacao VARCHAR(50)

    @NotNull(message = "Informe a data")
    @PastOrPresent(message = "A data não pode estar no futuro")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataOcorrencia; // data_ocorrencia DATE

    @NotBlank(message = "Informe seu nome")
    @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres")
    private String nomeContato; // nome_contato VARCHAR(100)

    @NotBlank(message = "Informe seu e-mail")
    @Email(message = "Informe um e-mail válido")
    @Size(max = 100, message = "O e-mail pode ter no máximo 100 caracteres")
    private String emailContato; // email_contato VARCHAR(100)

    @Size(max = 20, message = "O telefone pode ter no máximo 20 caracteres")
    private String telefoneContato; // telefone_contato VARCHAR(20)

    private boolean devolvido; // devolvido BOOLEAN

    public Item() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoItem getTipo() { return tipo; }
    public void setTipo(TipoItem tipo) { this.tipo = tipo; }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public LocalDate getDataOcorrencia() {
        return dataOcorrencia;
    }

    public void setDataOcorrencia(LocalDate dataOcorrencia) {
        this.dataOcorrencia = dataOcorrencia;
    }

    public String getNomeContato() {
        return nomeContato;
    }

    public void setNomeContato(String nomeContato) {
        this.nomeContato = nomeContato;
    }

    public String getEmailContato() {
        return emailContato;
    }

    public void setEmailContato(String emailContato) {
        this.emailContato = emailContato;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void setDevolvido(boolean devolvido) {
        this.devolvido = devolvido;
    }
}
