package com.example.artistas.model;

public class CostoFunciones {
    private double familiar = 7.000;    // 20%
    private double empresarial = 4.000; // 30%
    private double infantil = 2.000;    // 50%

    public CostoFunciones() {}

    public CostoFunciones(double familiar, double empresarial, double infantil) {
        this.familiar = familiar;
        this.empresarial = empresarial;
        this.infantil = infantil;
    }

    public double getFamiliar() {
        return familiar;
    }

    public void setFamiliar(double familiar) {
        this.familiar = familiar;
    }

    public double getEmpresarial() {
        return empresarial;
    }

    public void setEmpresarial(double empresarial) {
        this.empresarial = empresarial;
    }

    public double getInfantil() {
        return infantil;
    }

    public void setInfantil(double infantil) {
        this.infantil = infantil;
    };

}
