import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class FileListMaker {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        boolean done = false;
        boolean needsToBeSaved = false;
        String fileName = "";

        System.out.println("Welcome to File ListMaker!");

        while (!done) {

            displayList(list);
            displayMenu();

            String choice = SafeInput.getRegExString(
                    in, "Enter your choice", "[AaDdIiMmOoSsCcVvQq]"
            ).toUpperCase();

            try {
                switch (choice) {

                    case "A":
                        addItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "D":
                        if (deleteItem(in, list)) {
                            needsToBeSaved = true;
                        }
                        break;

                    case "I":
                        insertItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "M":
                        if (moveItem(in, list)) {
                            needsToBeSaved = true;
                        }
                        break;

                    case "V":
                        displayList(list);
                        break;

                    case "C":
                        if (!list.isEmpty()) {
                            if (SafeInput.getYNConfirm(
                                    in, "Clear the current list?")) {
                                list.clear();
                                needsToBeSaved = true;
                                System.out.println("List cleared.");
                            }
                        }
                        else {
                            System.out.println("List is already empty.");
                        }
                        break;

                    case "S":
                        fileName = saveFile(in, list, fileName);
                        needsToBeSaved = false;
                        break;

                    case "O":
                        if (needsToBeSaved) {

                            boolean saveFirst = SafeInput.getYNConfirm(
                                    in, "Unsaved changes! Save before opening?"
                            );

                            if (saveFirst) {
                                fileName = saveFile(in, list, fileName);
                                needsToBeSaved = false;
                            }
                            else {
                                boolean discard = SafeInput.getYNConfirm(
                                        in, "Discard unsaved changes?"
                                );

                                if (!discard) {
                                    break;
                                }
                            }
                        }

                        String openName = SafeInput.getNonZeroLenString(
                                in, "Enter file name to open (without .txt)"
                        );

                        Path openPath = getFilePath(openName);

                        ArrayList<String> loadedList = loadFile(openPath);

                        list = loadedList;
                        fileName = openName;
                        needsToBeSaved = false;

                        System.out.println("File loaded successfully!");
                        break;

                    case "Q":
                        if (needsToBeSaved) {

                            boolean saveBeforeQuit = SafeInput.getYNConfirm(
                                    in, "Unsaved changes! Save before quitting?"
                            );

                            if (saveBeforeQuit) {
                                fileName = saveFile(in, list, fileName);
                                needsToBeSaved = false;
                            }
                            else {
                                boolean discard = SafeInput.getYNConfirm(
                                        in, "Quit without saving?"
                                );

                                if (!discard) {
                                    break;
                                }
                            }
                        }

                        if (SafeInput.getYNConfirm(
                                in, "Are you sure you want to quit?")) {
                            done = true;
                        }
                        break;
                }
            }
            catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
                System.out.println("Your current list is still in memory.");
            }
        }

        System.out.println("Thanks for using File ListMaker!");
        in.close();
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n=== File ListMaker Menu ===");
        System.out.println("A - Add");
        System.out.println("D - Delete");
        System.out.println("I - Insert");
        System.out.println("M - Move");
        System.out.println("O - Open");
        System.out.println("S - Save");
        System.out.println("C - Clear");
        System.out.println("V - View");
        System.out.println("Q - Quit");
    }

    // Display numbered list
    private static void displayList(ArrayList<String> list) {

        System.out.println("\n=== Current List ===");

        if (list.isEmpty()) {
            System.out.println("The list is empty.");
        }
        else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Add item
    private static void addItem(Scanner in, ArrayList<String> list) {

        String item = SafeInput.getNonZeroLenString(
                in, "Enter item to add"
        );

        list.add(item);
        System.out.println("Item added!");
    }

    // Delete item
    private static boolean deleteItem(
            Scanner in, ArrayList<String> list) {

        if (list.isEmpty()) {
            System.out.println("Nothing to delete.");
            return false;
        }

        displayList(list);

        int number = SafeInput.getRangedInt(
                in, 1, list.size(), "Enter item number to delete"
        );

        list.remove(number - 1);
        System.out.println("Item deleted!");
        return true;
    }

    // Insert item
    private static void insertItem(
            Scanner in, ArrayList<String> list) {

        int position = SafeInput.getRangedInt(
                in, 1, list.size() + 1, "Enter insert position"
        );

        String item = SafeInput.getNonZeroLenString(
                in, "Enter item"
        );

        list.add(position - 1, item);
        System.out.println("Item inserted!");
    }

    // Move item
    private static boolean moveItem(
            Scanner in, ArrayList<String> list) {

        if (list.size() < 2) {
            System.out.println("Need at least two items to move.");
            return false;
        }

        displayList(list);

        int from = SafeInput.getRangedInt(
                in, 1, list.size(), "Move which item number?"
        );

        int to = SafeInput.getRangedInt(
                in, 1, list.size(), "Move to which position?"
        );

        String item = list.remove(from - 1);
        list.add(to - 1, item);

        System.out.println("Item moved!");
        return from != to;
    }

    // Create path in src directory
    private static Path getFilePath(String name) {

        if (!name.toLowerCase().endsWith(".txt")) {
            name += ".txt";
        }

        return Paths.get(
                System.getProperty("user.dir"), "src", name
        );
    }

    // Save list to file
    private static String saveFile(
            Scanner in, ArrayList<String> list, String fileName)
            throws IOException {

        if (fileName.isEmpty()) {
            fileName = SafeInput.getNonZeroLenString(
                    in, "Enter file name (without .txt)"
            );
        }

        Path file = getFilePath(fileName);

        Files.write(file, list);

        System.out.println("File saved: " + file.getFileName());

        return fileName;
    }

    // Load list from file
    private static ArrayList<String> loadFile(Path file)
            throws IOException {

        return new ArrayList<>(Files.readAllLines(file));
    }
}