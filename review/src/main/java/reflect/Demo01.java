package reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

// 使用反射获取构造器方法
public class Demo01 {
    public static void main(String[] args) throws Exception {
        // 1. 获取Student类的字节码文件
        Class c = Student.class;
        //Constructor[] constructors = c.getDeclaredConstructors();
        //for (Constructor constructor : constructors) {
        //    System.out.println(constructor.getName());
        //}

        //Constructor constructor = c.getDeclaredConstructor();
        //constructor.setAccessible(true);
        //Student std = (Student) constructor.newInstance();
        //System.out.println(std);
        //
        //Constructor construct2 = c.getDeclaredConstructor(String.class, String.class, int.class);
        //construct2.setAccessible(true);
        //Student std2 = (Student) construct2.newInstance("1", "2", 3);
        //System.out.println(std2);

        // 通过反射获取成员变量

        Constructor constructor = c.getDeclaredConstructor();
        constructor.setAccessible(true);
        Student wudd = (Student) constructor.newInstance();

        Field[] fields = c.getDeclaredFields();
        for (Field field : fields) {
            System.out.println(field.getName());
        }

        Field name = c.getDeclaredField("name");
        name.setAccessible(true);
        name.set(wudd, "wudd");

        Field id = c.getDeclaredField("id");
        id.setAccessible(true);
        id.set(wudd, "12314");

        Field age = c.getDeclaredField("age");
        age.setAccessible(true);
        age.set(wudd, 88);

        Method m = c.getDeclaredMethod("toString");
        System.out.println(m.invoke(wudd));

        System.out.println(name.get(wudd));
        System.out.println(id.get(wudd));
        System.out.println(age.get(wudd));

        Demo02.saveObject(wudd);

        Demo02.saveObject(new Person("1",2,"3","4","5"));
    }
}
