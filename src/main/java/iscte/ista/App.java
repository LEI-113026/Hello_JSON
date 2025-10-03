package iscte.ista;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;

public class App {
    private static final String FIRSTNAMES_F_FILE = "data/firstnames_f.json";
    private static final String FIRSTNAMES_M_FILE = "data/firstnames_m.json";
    private static final String SURNAMES_FILE = "data/surnames.json";
    private static final String STUDENTS_CVS_FILE = "data/students.cvs";
    private static final int INITIAL_NUMBER = 21000;

    public static void main(String[] args) {
        Gson gson = new Gson();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        try {
            // Ler os ficheiros JSON
            Type listType = new TypeToken<List<String>>() {}.getType();
            List<String> femaleFirstnames = gson.fromJson(new FileReader(FIRSTNAMES_F_FILE), listType);
            List<String> maleFirstnames = gson.fromJson(new FileReader(FIRSTNAMES_M_FILE), listType);
            List<String> surnames = gson.fromJson(new FileReader(SURNAMES_FILE), listType);

            // Juntar todos os nomes próprios
            List<String> allFirstnames = new ArrayList<>();
            allFirstnames.addAll(femaleFirstnames);
            allFirstnames.addAll(maleFirstnames);

            System.out.print("Quantos alunos deseja gerar? ");
            int totalStudents = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            int maxPossibleNames = allFirstnames.size() * surnames.size();
            if (totalStudents > maxPossibleNames) {
                System.out.println("Erro: Não há combinações suficientes únicas de nomes.");
                return;
            }

            Set<String> usedNames = new HashSet<>();
            List<Student> students = new ArrayList<>();

            int currentNumber = INITIAL_NUMBER;

            while (students.size() < totalStudents) {
                String firstName = allFirstnames.get(random.nextInt(allFirstnames.size()));
                String surname = surnames.get(random.nextInt(surnames.size()));
                String fullName = firstName + " " + surname;

                if (usedNames.contains(fullName)) continue;

                usedNames.add(fullName);
                students.add(new Student(currentNumber++, fullName));
            }

            // Escrever no ficheiro CSV
            try (FileWriter writer = new FileWriter(STUDENTS_CVS_FILE)) {
                for (Student s : students) {
                    writer.write(s.toCSV() + "\n");
                }
            }

            System.out.println("Ficheiro CSV gerado com sucesso em: " + STUDENTS_CVS_FILE);

        } catch (IOException e) {
            System.out.println("Erro ao ler ficheiros JSON: " + e.getMessage());
        }
    }
}
