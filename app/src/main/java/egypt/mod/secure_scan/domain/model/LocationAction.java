package egypt.mod.secure_scan.domain.model;

public class LocationAction {
    long id;
    String name;
    //todo other needed features depend on the business


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
