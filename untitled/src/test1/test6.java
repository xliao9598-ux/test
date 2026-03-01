package test1;

import org.w3c.dom.ls.LSOutput;

import java.util.List;

public class test6 {
    public static void main(String[] args) {
        int[] add;//类型标识符➕【】➕数组名
        add = new int[4];//数组名=new➕类型标识符【数组长度】
        // int[] add = new int[4];
        add[0] = 1;
        add[1] = 10;
        add[2] = 20;
        add[3] = 30;
        for (int i = 0; i <= 3; i++) {//普通for循环
            System.out.println("第" + (i + 1) + "个元素为" + add[i]);
        }
        for (int n : add) {//增强for循环
            System.out.println(n);
        }
    }

    public int add1(int[] nums) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            count += nums[i];
        }
        return count;
    }

    public int add2(int[] nums) {
        int count = 0;
        for (int item : nums) {
            count += item;
        }
        return count;
    }

    public void printS(Student[] students) {
        for (Student student : students) {
            System.out.println(student.getName());
            System.out.println(student.getAge());
            System.out.println(student.getName());
        }
    }
}

class Student {
    String name;
    int age;
    String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
