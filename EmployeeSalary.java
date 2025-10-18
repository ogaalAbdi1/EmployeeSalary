public class EmployeeSalary{
    public static void main(String[] args) {
//        creagte abject
        Teacher t1=new Teacher();

        t1.printteacherinfo();
        System.out.println("-----------");
//        create anather object
        Teacher t2=new Teacher();
        t2.printteacherinfo();

    }
}
class Teacher{
    String name;
    String id_t;
    int salary_T;
    char gender_T;
    int ageT;

    //    constructor with no paramater
    Teacher(){
        name="mohamed mahamud";
        id_t="C12074";
        salary_T=100;
        gender_T='M';
        ageT=7;

    }
    //    parametrifed consrtuctor
    Teacher(String newNAME,String neid,int newsalary,char newgender_T,int newageT){
        name=newNAME;
        id_t=neid;
        salary_T=newsalary;
        gender_T=newgender_T;
        ageT=newageT;

    }


    void printteacherinfo(){
        System.out.println("the name of the teacher is: "+name);
        System.out.println("the id of the teacher is :" +id_t);
        System.out.println("the salary of the teacher is :" +salary_T);
        System.out.println("the gender is :"+gender_T);
        System.out.println("the age is tha : " +ageT);
    }
}
class anathercla{
    //      create abjevct
    anathercla T4=new anathercla();
//    create anather object usig parametirised

    anathercla(){


    }
    void printteacherinfo1(){

    }


}
