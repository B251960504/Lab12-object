package TaskC;

public class ProgramC {
    public static void main(String[] args) {
        // 1. Билгээ гэдэг оюутан үүсгэж, эхний шалгалтын дүнг 95 гэж өгөх (Энэ нь эх объект)
        UnderGraduateStudent student1 = new UnderGraduateStudent("Bilgee");
        student1.setTestScore(0, 95);

        // 2. Билгээгийн бүх мэдээллийг (дүнтэй нь хамт) шууд хуулбарлан авч, нэрийг нь Бат болгож өөрчлөх (Энэ нь хуулбар объект)
        UnderGraduateStudent student2 = (UnderGraduateStudent) student1.clone();
        student2.setName("Bat"); 

        // Үр дүнг хэвлэж харах
        System.out.println("Ehnii oyutan: " + student1.getName());
        System.out.println("Huulbarlasan oyutan: " + student2.getName());
    }
}