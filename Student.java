public class Student {
    private String name = "John";
    private String classes = "C02";

    // Hàm không tạo tham số
    public Student() {
    }
    // Phương thức setName
    public void setName(String name) {
        this.name = name;
    }
    //phương thức setClasses
    public void setClasses(String classes) {
        this.classes = classes;
    }
    public String toString() {
        return "Name: " + name + ", Class: " + classes;
    }
}
