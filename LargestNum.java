import java.lang.classfile.attribute.SourceDebugExtensionAttribute;

public class LargestNum {
    public static void main(String[] args){
        int a = 10, b = 18, c = 7;

        if(a>b && a>c){
            System.out.println("Largest num is: " + a);
        }
        else if(b>c){
            System.out.println("Largest num is: " +b);
        }
        else{
            System.out.println("Largest num is: " +c);
        }
    }
}
