package com.company.io;

import com.company.domain.Department;
import com.company.domain.Employee;
import com.company.domain.OrgUnit;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Logger;

public class FileStorage {

    private static final Logger logger = Logger.getLogger(FileStorage.class.getName());

    public void save(Department root, Path path) {
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            try (BufferedWriter writer = Files.newBufferedWriter(path)) {
                writeDepartment(writer, root);
            }

            logger.info("Salvataggio completato su: " + path);

        } catch (IOException e) {
            logger.severe("Errore durante il salvataggio: " + e.getMessage());
            throw new RuntimeException("Impossibile salvare su file.", e);
        }
    }

    private void writeDepartment(BufferedWriter writer, Department dept) throws IOException {
        writer.write("DEPT;" + dept.getName());
        writer.newLine();

        for (OrgUnit child : dept.getChildren()) {
            if (child instanceof Employee emp) {
                writer.write("EMP;" + emp.getName() + ";" + emp.getRole());
                writer.newLine();
            } else if (child instanceof Department d) {
                writeDepartment(writer, d);
            }
        }

        writer.write("END");
        writer.newLine();
    }

    public Department load(Path path) {
        try (BufferedReader reader = Files.newBufferedReader(path)) {

            Deque<Department> stack = new ArrayDeque<>();
            Department root = null;

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(";", -1);
                String type = parts[0].trim();

                switch (type) {
                    case "DEPT" -> {
                        if (parts.length < 2 || parts[1].trim().isEmpty()) {
                            throw new IllegalArgumentException("Riga DEPT malformata: " + line);
                        }

                        Department dept = new Department(parts[1].trim());

                        if (stack.isEmpty()) root = dept;
                        else stack.peek().add(dept);

                        stack.push(dept);
                    }

                    case "EMP" -> {
                        if (parts.length < 3 || parts[1].trim().isEmpty() || parts[2].trim().isEmpty()) {
                            throw new IllegalArgumentException("Riga EMP malformata: " + line);
                        }
                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("EMP fuori da un reparto: " + line);
                        }

                        stack.peek().add(new Employee(parts[1].trim(), parts[2].trim()));
                    }

                    case "END" -> {
                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("END senza reparto aperto: " + line);
                        }
                        stack.pop();
                    }

                    default -> throw new IllegalArgumentException("Tipo riga sconosciuto: " + line);
                }
            }

            if (root == null) {
                throw new IllegalArgumentException("File vuoto o senza DEPT iniziale.");
            }
            if (!stack.isEmpty()) {
                throw new IllegalArgumentException("File malformato: mancano END finali.");
            }

            logger.info("Caricamento completato da: " + path);
            return root;

        } catch (Exception e) {
            logger.severe("Errore durante il caricamento: " + e.getMessage());
            throw new RuntimeException("Impossibile caricare da file.", e);
        }
    }
}