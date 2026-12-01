package br.edu.insper.desagil.pi.camelo;

public class Data {
    int ano;
    int mes;
    int dia;

    public Data(int ano, int mes, int dia) {
        if (ano < 1970) {
            this.ano = 1970;
        } else {
            this.ano = ano;
        }

        if (mes < 1) {
            this.mes = 1;
        }else if (mes > 12) {
            this.mes = 12;
        } else {
            this.mes = mes;
        }

        if (dia < 1) {
            this.dia = 1;
        } else if (dia > maximoDias(mes,ano)){
            this.dia = maximoDias(mes, ano);
        } else {
            this.dia = dia;
        }
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    private int maximoDias(int mes, int ano) {
        switch (mes) {
            case 1: // janeiro
            case 3: // março
            case 5: // maio
            case 7: // julho
            case 8: // agosto
            case 10: // outubro
            case 12: // dezembro
                return 31;
            case 4: // abril
            case 6: // junho
            case 9: // setembro
            case 11: // novembro
                return 30;
        }
        // fevereiro
        if (bissexto(ano)) {
            return 29;
        }
        return 28;
    }

    private boolean bissexto(int ano) {
        if ((ano % 400 == 0) || ((ano % 4 == 0) && (ano % 100 != 0))) {
            return true;
        } else {
            return false;
        }
    }

    public int timestamp() {
        int mes = getMes();
        int ano = getAno();
        int dia = getDia();
        int count = 0;
        int ano_stamp = 1970;
        int mes_stamp = 1;

        while (ano_stamp < ano) {
            if (bissexto(ano_stamp)) {
                count += 366;
            } else {
                count += 365;
            }
            ano_stamp ++;
        }

        while (mes_stamp <= mes - 1) {
            count += maximoDias(mes_stamp, ano);
            mes_stamp ++;
        }

        count += dia - 1;
        return count;
    }
}
