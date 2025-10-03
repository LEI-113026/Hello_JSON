package iscte.ista;

public class Student {
    private int numero;
    private String nome;

    public Student(int _numero, String _nome){
        numero = _numero;
        nome = _nome;
    }

    public String toCSV(){
        return numero + "," + nome;
    }
}
