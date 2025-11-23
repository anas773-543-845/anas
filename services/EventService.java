package services;

import models.Event;
import java.util.List;

// واجهة تحتوي دوال إدارة الفعاليات
public interface EventService {

    // إضافة فعالية جديدة
    void addEvent(Event event);

    // تحديث بيانات فعالية
    boolean updateEvent(int id, String name, String desc);

    // حذف فعالية
    boolean deleteEvent(int id);

    // البحث عن فعالية بالاسم
    Event searchByName(String name);

    // إرجاع كل الفعاليات
    List<Event> listAll();
}
