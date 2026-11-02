package annotation;

import java.lang.reflect.Method;

// 学习一下java里面的注解
@MyTest1(counts = 23)
public class Demo01 {
    @MyTest1(counts = 24)
    public void test1(){
        System.out.println("test1");
    }

    @MyTest1(counts = 25)
    public void test2(){
        System.out.println("test2");
    }


    @MyTest1(counts = 26)
    public void test3(){
        System.out.println("test3");
    }

    public void test4(){
        System.out.println("test4");
    }


    public void test5(){
        System.out.println("test5");
    }


    public static void main(String[] args) throws Exception {
        Demo01 demo01 = new Demo01();
        Method[] methods = Demo01.class.getMethods();
        for (Method method : methods){
            if(method.isAnnotationPresent(MyTest1.class)){
                method.invoke(demo01);
            }
        }
    }
}
