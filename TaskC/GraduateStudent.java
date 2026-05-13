package TaskC;
public class GraduateStudent extends Student {
    public GraduateStudent(String name) { 
        super(name); 
    }
    
    @Override
    public String computeCourseGrade() { 
        return "Masteriin dun bodogdloo"; 
    }
}