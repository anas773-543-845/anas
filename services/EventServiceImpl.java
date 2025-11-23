package services;

import models.Event;
import java.util.ArrayList;
import java.util.List;

// الكلاس الذي ينفذ عمليات إدارة الفعاليات
public class EventServiceImpl implements EventService {

    // قائمة لحفظ الفعاليات
    private List<Event> events = new ArrayList<>();
    private int nextId = 1; // لعمل IDs تلقائية

    @Override
    public void addEvent(Event event) {
        // تعيين رقم ID تلقائي
        event.setId(nextId++);
        events.add(event); // إضافة الفعالية
    }

    @Override
    public boolean updateEvent(int id, String name, String desc) {
        // البحث عن الفعالية
        for (Event e : events) {
            if (e.getId() == id) {

                // تحديث الاسم إذا لم يكن فارغ
                if (!name.isEmpty()) {
                    e.setName(name);
                }

                // تحديث الوصف إذا لم يكن فارغ
                if (!desc.isEmpty()) {
                    e.setDescription(desc);
                }

                return true; // تم التحديث
            }
        }
        return false; // لم يتم العثور على ID
    }

    @Override
    public boolean deleteEvent(int id) {
        // حذف فعالية عن طريق ID
        return events.removeIf(e -> e.getId() == id);
    }

    @Override
    public Event searchByName(String name) {
        // البحث عن فعالية حسب الاسم
        for (Event e : events) {
            if (e.getName().equalsIgnoreCase(name)) {
                return e;
            }
        }
        return null; // لم نجد شيء
    }

    @Override
    public List<Event> listAll() {
        // إرجاع كل الفعاليات
        return events;
    }
}
