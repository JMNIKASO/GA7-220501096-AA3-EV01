package com.fundusuario.api.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "usuariosbd", indexes = {
        @Index(name = "idx_identificacion", columnList = "IDENTIFICACION"),
        @Index(name = "idx_apellido_nombre", columnList = "PRIMERAPELLIDO,PRIMERNOMBRE")
})
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USUCONSECUTIVO")
    private Integer usuConsecutivo;

    @Column(name = "TPD", nullable = false)
    private Integer tpd = 0;

    @Column(name = "IDENTIFICACION", length = 20, nullable = false, unique = true)
    private String identificacion;

    @Column(name = "PRIMERAPELLIDO", length = 100, nullable = false)
    private String primerApellido;

    @Column(name = "SEGUNDOAPELLIDO", length = 100)
    private String segundoApellido;

    @Column(name = "PRIMERNOMBRE", length = 100, nullable = false)
    private String primerNombre;

    @Column(name = "SEGUNDONOMBRE", length = 100)
    private String segundoNombre;

    @Column(name = "FECHANACIMIENTO")
    private LocalDate fechaNacimiento;

    @Column(name = "SEXO", length = 3)
    private String sexo;

    @Column(name = "ACTIVO", length = 1, nullable = false)
    private String activo;

    public Usuario() {
    }

    // Getters and setters

    public Integer getUsuConsecutivo() {
        return usuConsecutivo;
    }

    public void setUsuConsecutivo(Integer usuConsecutivo) {
        this.usuConsecutivo = usuConsecutivo;
    }

    public Integer getTpd() {
        return tpd;
    }

    public void setTpd(Integer tpd) {
        this.tpd = tpd;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }
}
