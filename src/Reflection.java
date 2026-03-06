import java.lang.reflect.*;
public class Reflection {
    public static void main(String[] args) {
        try {
            Class c = Class.forName("java.awt.Point");
            Constructor[] cons = c.getConstructors();
            for (Constructor ct : cons) {
                System.out.println(ct);
            }
            Method[] methods = c.getMethods();
            for (Method m : methods) {
                System.out.println(m);
            }
            Field[] fields = c.getFields();
            for (Field f : fields) {
                System.out.println(f);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}