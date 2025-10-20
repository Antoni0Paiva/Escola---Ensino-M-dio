public class Matricula {
    private int idEstudante;
    private String codigoDisciplina;
    private double nota;

    public Matricula( int idEstudante, String codigoDisciplina, double nota){
        this.idEstudante = idEstudante;
        setCodigoDisciplina(codigoDisciplina);
        setNota(nota);
    }

    public String getCodigoDisciplina(){
        return codigoDisciplina;
    }
    public void setCodigoDisciplina(String codigoDisciplina){
        if(codigoDisciplina == null || codigoDisciplina.trim().isEmpty()){
            throw new IllegalArgumentException("Este atributo não pode ser vazio.");
        }
        this.codigoDisciplina = codigoDisciplina;
    }
    public double getNota(){
        return nota;
    }
    public void setNota(double nota){
        if(nota < 0 || nota > 10){
            throw new IllegalArgumentException("A nota não pode ser menor que 0 e maior que 10.");
        }
        this.nota = nota;
    }

}
