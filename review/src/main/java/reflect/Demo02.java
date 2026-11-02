package reflect;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;

// 编写一个可以保存任何对象的字段值的通用框架
public class Demo02 {
    public static void saveObject(Object obj) throws Exception {
        Class c = obj.getClass();
        Field[] fields = c.getDeclaredFields();

        PrintStream ps = new PrintStream(new FileOutputStream("D:\\10_Code\\coding-practice-repo\\review\\src\\main\\java\\reflect\\data.txt",true));
        ps.println("======="+c.getSimpleName()+"===============");
        for (Field field : fields) {
            field.setAccessible(true);
            String fieldName = field.getName();
            Object fieldValue = field.get(obj);
            ps.println(fieldName+":"+fieldValue);
        }
    }
}
