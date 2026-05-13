package TaskC;
public abstract class Student implements Cloneable {
    public static final int NUM_OF_TESTS = 3;
    protected String name;
    protected int[] test;
    protected String courseGrade;

    public Student(String name) {
        this.name = name;
        this.test = new int[NUM_OF_TESTS];
    }
    
    public void setTestScore(int index, int score) { 
        this.test[index] = score; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public abstract String computeCourseGrade();

    @Override
    public Student clone() {
        try {
            Student cloned = (Student) super.clone();
            cloned.test = this.test.clone(); 
            return cloned;
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}