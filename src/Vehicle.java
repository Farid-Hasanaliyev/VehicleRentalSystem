public class Vehicle {

    private String id; //text value  must  be from 1 to 9(1 digit)
    private String model; //model must be only lower letters and cannot be longer than 12 characters.


    public Vehicle(String id,String model) {
        if (!isValidId(id)) {
            throw new IllegalArgumentException("Id must be one digit");
        }
        if (!isValidModelName(model)) {
            throw new IllegalArgumentException("name must be lowercase and not longer than 12 characters");
        }
        this.id = id;
        this.model = model;
    }

    private boolean isValidId(String id) {
        return id != null && id.matches("[0-9]");  // one digit only
    }
    private boolean isValidModelName(String model) {
        return model != null && model.length() <= 12 && model.matches("[a-z]+");//only character class :"[a-z]"
//        return model != null && model.matches("[a-z]{1,12}");//using "character class([a-z]) ""regex quantifier({1,12})"
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (!isValidId(id)) {
            throw new IllegalArgumentException("Id must be one digit");
        }

        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (!isValidModelName(model)) {
            throw new IllegalArgumentException("name must be lowercase and not longer than 12 characters");
        }
        this.model = model;
    }


    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", model='" + model + '\'' +
                '}';
    }

}
