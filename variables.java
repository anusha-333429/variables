//variables and its types in java
public class variables{
        int instanceVariable =30;    //       declared inside class but outside method each obj gets its own copy
        static  int staticVariable =40;		// belongs to the class not objects.All objects share the same variables
        public static void main(String[] args){
                    int localVariable =50;		// declared inside block,methods and constactors
                    variables obj =new variables();
                    System.out.println("local variable:"+localVariable);
                    System.out.println("instance variable:"+obj.instanceVariable);                        
                    System.out.println("static variable:"+obj.staticVariable);               
        }			
}
