package main;

import models.Event;
import services.EventService;
import services.EventServiceImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // كائن لإدارة الفعاليات
        try ( // لإدخال بيانات المستخدم
                Scanner sc = new Scanner(System.in)) {
            // كائن لإدارة الفعاليات
            EventService service = new EventServiceImpl();
            boolean running = true; // للتحكم في استمرار البرنامج
            while (running) {
                // عرض القائمة
                System.out.println("\n===== Event Management System =====");
                System.out.println("1. Add Event");
                System.out.println("2. Update Event");
                System.out.println("3. Delete Event");
                System.out.println("4. Search Event");
                System.out.println("5. List All Events");
                System.out.println("0. Exit");
                System.out.print("Choose: ");
                
                int choice = Integer.parseInt(sc.nextLine()); // قراءة اختيار المستخدم
                
                switch (choice) {
                    
                    case 1:
                        // إضافة فعالية جديدة
                        System.out.print("Event name: ");
                        String name = sc.nextLine();
                        
                        System.out.print("Description: ");
                        String desc = sc.nextLine();
                        
                        service.addEvent(new Event(0, name, desc));
                        System.out.println("Event added.");
                        break;
                        
                    case 2:
                        // تحديث بيانات فعالية
                        System.out.print("Enter ID to update: ");
                        int id = Integer.parseInt(sc.nextLine());
                        
                        System.out.print("New name: ");
                        String newName = sc.nextLine();
                        
                        System.out.print("New description: ");
                        String newDesc = sc.nextLine();
                        
                        if (service.updateEvent(id, newName, newDesc)) {
                            System.out.println("Updated.");
                        } else {
                            System.out.println("ID not found.");
                        }
                        break;
                        
                    case 3:
                        // حذف فعالية
                        System.out.print("Enter ID to delete: ");
                        int delId = Integer.parseInt(sc.nextLine());
                        
                        if (service.deleteEvent(delId)) {
                            System.out.println("Deleted.");
                        } else {
                            System.out.println("ID not found.");
                        }
                        break;
                        
                    case 4:
                        // البحث عن فعالية بالاسم
                        System.out.print("Search by name: ");
                        String searchName = sc.nextLine();
                        
                        Event result = service.searchByName(searchName);
                        System.out.println(result != null ? result : "No event found.");
                        break;
                        
                    case 5:
                        // عرض جميع الفعاليات
                        service.listAll().forEach((e) -> {
                            System.out.println(e);
                        });
                        break;
                        
                    case 0:
                        // خروج من البرنامج
                        running = false;
                        break;
                        
                    default:
                        // اختيار خاطئ
                        System.out.println("Invalid choice!");
                }
            }
            // إغلاق الإدخال
        }
    }
}
