import java.util.*;

public class SpotifyPlaylistSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> playlist = new ArrayList<>();
        Stack<List<String>> undoStack = new Stack<>();
        Stack<List<String>> redoStack = new Stack<>();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Spotify Playlist Menu ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter song name to add: ");
                    String song = scanner.nextLine().trim();
                    if (!song.isEmpty()) {
                        undoStack.push(new ArrayList<>(playlist)); // Save current state
                        redoStack.clear(); // Clear redo stack
                        playlist.add(song);
                        System.out.println("Added: " + song);
                    } else {
                        System.out.println("Song name cannot be empty.");
                    }
                    break;

                case "2":
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty. Nothing to remove.");
                    } else {
                        undoStack.push(new ArrayList<>(playlist)); // Save current state
                        redoStack.clear(); // Clear redo stack
                        String removed = playlist.remove(playlist.size() - 1);
                        System.out.println("Removed: " + removed);
                    }
                    break;

                case "3":
                    if (undoStack.isEmpty()) {
                        System.out.println("Nothing to undo.");
                    } else {
                        redoStack.push(new ArrayList<>(playlist)); // Save current state
                        playlist = undoStack.pop(); // Restore previous state
                        System.out.println("Undo successful.");
                    }
                    break;

                case "4":
                    if (redoStack.isEmpty()) {
                        System.out.println("Nothing to redo.");
                    } else {
                        undoStack.push(new ArrayList<>(playlist)); // Save current state
                        playlist = redoStack.pop(); // Restore redo state
                        System.out.println("Redo successful.");
                    }
                    break;

                case "5":
                    System.out.println("\n--- Current Playlist ---");
                    if (playlist.isEmpty()) {
                        System.out.println("(empty)");
                    } else {
                        int index = 1;
                        for (String s : playlist) {
                            System.out.println(index++ + ". " + s);
                        }
                    }
                    break;

                case "6":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
        }

        scanner.close();
    }
}
