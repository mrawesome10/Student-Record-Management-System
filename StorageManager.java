import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class StorageManager {

    private static final String DIRECTORY = "records";
    private static final String TEXT_FILE = DIRECTORY + "/students.txt";
    private static final String BINARY_FILE = DIRECTORY + "/students.dat";
    private static final String SERIAL_FILE = DIRECTORY + "/students.ser";
    private static final String BACKUP_FILE = DIRECTORY + "/backup.ser";

    private ArrayList<Student> students = new ArrayList<>();

    public StorageManager() {
        initializeStorage();
    }

    private void initializeStorage() {
        try {
            File dir = new File(DIRECTORY);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            createFile(TEXT_FILE);
            createFile(BINARY_FILE);
            createFile(SERIAL_FILE);

        } catch (IOException e) {
            System.out.println("Storage initialization error: " + e.getMessage());
        }
    }

    private void createFile(String path) throws IOException {
        File file = new File(path);

        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public boolean addStudent(Student student) {
        if (studentExists(student.getStudentId())) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name,
                                 String department, double gpa) {

        Student s = searchStudent(id);

        if (s == null) {
            return false;
        }

        s.setName(name);
        s.setDepartment(department);
        s.setGpa(gpa);

        return true;
    }

    public boolean deleteStudent(int id) {
        Student s = searchStudent(id);

        if (s == null) {
            return false;
        }

        students.remove(s);
        return true;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public boolean studentExists(int id) {
        return searchStudent(id) != null;
    }

    public int getTotalStudents() {
        return students.size();
    }

    public double getAverageGPA() {

        if (students.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (Student s : students) {
            sum += s.getGpa();
        }

        return sum / students.size();
    }

    public Student getHighestGPAStudent() {

        if (students.isEmpty()) {
            return null;
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.getGpa() > highest.getGpa()) {
                highest = s;
            }
        }

        return highest;
    }

    public Student getLowestGPAStudent() {

        if (students.isEmpty()) {
            return null;
        }

        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.getGpa() < lowest.getGpa()) {
                lowest = s;
            }
        }

        return lowest;
    }

    public void saveToTextFile() {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(TEXT_FILE))) {

            for (Student s : students) {
                writer.println(s.toCSV());
            }

        } catch (IOException e) {
            System.out.println("Text save error: " + e.getMessage());
        }
    }

    public void loadFromTextFile() {

        students.clear();

        try (Scanner scanner =
                     new Scanner(new File(TEXT_FILE))) {

            while (scanner.hasNextLine()) {

                String[] parts =
                        scanner.nextLine().split(",");

                if (parts.length == 4) {

                    students.add(
                            new Student(
                                    Integer.parseInt(parts[0]),
                                    parts[1],
                                    parts[2],
                                    Double.parseDouble(parts[3])
                            )
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Text load error: " + e.getMessage());
        }
    }

    public void saveToBinaryFile() {

        try (DataOutputStream dos =
                     new DataOutputStream(
                             new FileOutputStream(BINARY_FILE))) {

            dos.writeInt(students.size());

            for (Student s : students) {

                dos.writeInt(s.getStudentId());
                dos.writeUTF(s.getName());
                dos.writeUTF(s.getDepartment());
                dos.writeDouble(s.getGpa());
            }

        } catch (IOException e) {
            System.out.println("Binary save error: " + e.getMessage());
        }
    }

    public void loadFromBinaryFile() {

        students.clear();

        try (DataInputStream dis =
                     new DataInputStream(
                             new FileInputStream(BINARY_FILE))) {

            int count = dis.readInt();

            for (int i = 0; i < count; i++) {

                students.add(
                        new Student(
                                dis.readInt(),
                                dis.readUTF(),
                                dis.readUTF(),
                                dis.readDouble()
                        )
                );
            }

        } catch (IOException e) {
            System.out.println("Binary load error: " + e.getMessage());
        }
    }

    public void saveToSerializedFile() {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(SERIAL_FILE))) {

            oos.writeObject(students);

        } catch (IOException e) {
            System.out.println("Serialization save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromSerializedFile() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(SERIAL_FILE))) {

            students = (ArrayList<Student>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Serialization load error: " + e.getMessage());
        }
    }

    public void createBackup() {

        try (
                BufferedInputStream bis =
                        new BufferedInputStream(
                                new FileInputStream(SERIAL_FILE));

                BufferedOutputStream bos =
                        new BufferedOutputStream(
                                new FileOutputStream(BACKUP_FILE))
        ) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }

        } catch (IOException e) {
            System.out.println("Backup error: " + e.getMessage());
        }
    }

    public void printFileInfo(String filePath) {

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("File not found.");
            return;
        }

        System.out.println("\nFile Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Size: " + file.length() + " bytes");

        SimpleDateFormat sdf =
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        System.out.println("Last Modified: " +
                sdf.format(new Date(file.lastModified())));
    }

    public String getTextFilePath() {
        return TEXT_FILE;
    }

    public String getBinaryFilePath() {
        return BINARY_FILE;
    }

    public String getSerialFilePath() {
        return SERIAL_FILE;
    }

    public void saveAll() {
        saveToTextFile();
        saveToBinaryFile();
        saveToSerializedFile();
    }
}