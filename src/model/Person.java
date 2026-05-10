package model;

public abstract class Person implements Displayable {
    protected int id;
    protected String name;
    protected int age;

    public Person() {
    }

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }
    public void setId(int id) { if (id > 0) this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { if (name != null && !name.isEmpty()) this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { if (age > 0) this.age = age; }

    @Override
    public String displayInfo() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}