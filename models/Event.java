package models;

// كلاس يمثل الفعالية
public class Event {
    private int id;              // رقم الفعالية
    private String name;         // اسم الفعالية
    private String description;  // وصف الفعالية

    public Event(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // getters و setters للوصول للخصائص
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // لطباعة بيانات الفعالية بشكل مرتب
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Description: " + description;
    }
}
