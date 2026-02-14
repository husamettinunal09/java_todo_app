import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<Task> taskList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        while(true){
            showMenu();

            int seçim=scanner.nextInt();
            scanner.nextLine();

            switch(seçim){
                case 1:
                    addTask();
                    break;
                case 2:
                    listTasks();        
                    break;
                case 3:
                    completeTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Çıkış yapılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz işlem!");                
            }
        }
    }

    private static void showMenu(){
        System.out.println("\n--- TO DO LIST ---");
        System.out.println("1 - Görev Ekle");
        System.out.println("2 - Görevleri Listele");
        System.out.println("3 - Görevi Tamamla");
        System.out.println("4 - Görev Sil");
        System.out.println("5 - Çıkış");
        System.out.print("Seçim yap: ");
    }

    private static void addTask(){
        System.out.println("Görev ekleyiniz:");
        String title =scanner.nextLine();
        if(title.trim().isEmpty()){
            System.out.println("Boş görev eklenemez.");
            return;
        }
        taskList.add(new Task(title,false));
        System.out.println("Görev eklendi");
    }


    private static void listTasks(){
        if(taskList.isEmpty()){
        System.out.println("Henüz görev yok.");
        return;     
    }
    for(int i=0;i<taskList.size();i++){
        System.out.println(i+ "-" +taskList.get(i));
    }
    }

    private static void completeTask(){
        listTasks();
        System.out.println("Tamamlancak görev numarası: ");
        int index=scanner.nextInt();
        if(index>0 && taskList.size()>index){
            taskList.get(index).completedTask();
            System.out.println("Görev tamamlandı.");
        }else{
            System.out.println("Geçersi< numara!");
        }
    }

    private static void deleteTask(){
        listTasks();
        System.out.println("Silinecek görev numarasını giriniz:");
        int index=scanner.nextInt();
        if(index>0 && taskList.size()>index){
            taskList.remove(index);
            System.out.println("Görev silindi.");
        }else{
            System.out.println("Geçersiz numara!");
        }
                                            
    } 

}