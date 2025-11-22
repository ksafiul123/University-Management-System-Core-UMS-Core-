package ums.models;
import ums.interfaces.Identifable;
import java.util.UUID;

public abstract class Person implements Identifable {
    protected String id;
    protected  String name;
    protected String email;

    public Person(String name, String email) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
    }

    @Override
    public String getID() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
