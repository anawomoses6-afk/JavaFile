import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String ownerName;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;
    private int idCounter;

    public Diary(String ownerName, String password) {
        this.ownerName = ownerName;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
        this.idCounter = 1;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            isLocked = false;
        }
    }

    public void lockDiary() {
        isLocked = true;
    }

    public Entry createEntry(String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        Entry entry = new Entry(idCounter, title, body);

        entries.add(entry);

        idCounter++;

        return entry;
    }

    public Entry findEntryById(int id) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }

        return null;
    }

    public void updateEntry(int id, String newTitle, String newBody) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        Entry entry = findEntryById(id);

        if (entry == null) {
            throw new IllegalArgumentException("Entry not found");
        }

        entry.updateEntry(newTitle, newBody);
    }

    public void deleteEntry(int id) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        Entry entry = findEntryById(id);

        if (entry == null) {
            throw new IllegalArgumentException("Entry not found");
        }

        entries.remove(entry);
    }
}