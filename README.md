# Лаборатори 12: Зохиомжийн загвар (Design Patterns)

**Гүйцэтгэсэн:** Б.Билэгсайхан

Энэхүү репозиторид Лаборатори 12-ын даалгаврууд болох Singleton, Simple Factory болон Prototype паттернуудыг хэрэгжүүлсэн кодууд орсон болно.

---

## Б Даалгавар: Simple Factory Паттерн (Pet класс)

Энд `PetFactory` класс нь обьект үүсгэх логикийг өөртөө агуулж, `ProgramB` нь үйлдвэрээс бэлэн обьект дуудаж авч ашиглаж байна.

```mermaid
classDiagram
    class ProgramB {
        +main(args: String[])
    }

    class PetFactory {
        +createPet(petType: String, name: String) Pet
    }

    class Pet {
        <<abstract>>
        -String name
        +Pet(name: String)
        +getName() String
        +setName(name: String) void
        +speak() String
    }

    class Dog {
        +Dog(name: String)
        +speak() String
    }

    class Cat {
        +Cat(name: String)
        +speak() String
    }

    class Bird {
        +Bird(name: String)
        +speak() String
    }

    Pet <|-- Dog
    Pet <|-- Cat
    Pet <|-- Bird
    PetFactory ..> Pet : creates
    ProgramB ..> PetFactory : uses
```

classDiagram
class Cloneable {
<<interface>>
}

    class Student {
        <<abstract>>
        +int NUM_OF_TESTS
        #String name
        #int[] test
        #String courseGrade
        +Student(name: String)
        +setTestScore(index: int, score: int) void
        +getName() String
        +setName(name: String) void
        +computeCourseGrade() String
        +clone() Student
    }

    class UnderGraduateStudent {
        +UnderGraduateStudent(name: String)
        +computeCourseGrade() String
    }

    class GraduateStudent {
        +GraduateStudent(name: String)
        +computeCourseGrade() String
    }

    class ProgramC {
        +main(args: String[])
    }

    Cloneable <|.. Student
    Student <|-- UnderGraduateStudent
    Student <|-- GraduateStudent
    ProgramC ..> Student : clones / uses
