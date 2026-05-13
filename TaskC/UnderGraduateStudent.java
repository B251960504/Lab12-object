package TaskC;
public class UnderGraduateStudent extends Student {
    public UnderGraduateStudent(String name) { 
        super(name); 
    }
    
    @Override
    public String computeCourseGrade() { 
        return "Bacheloriin dun bodogdloo"; 
    }
}