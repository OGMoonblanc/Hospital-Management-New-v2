
/**
 * Represents a Person in the hospital management system.
 * This is an abstract class that serves as a base for specific types of persons like Patient and Doctor.
 */
public abstract class Person {
    private final String id;
    private final String name;
    private final int age;
    private final Gender gender;


/**
 * Constructs a Person object with the specified details.
 * @param id     the unique identifier for the person
 * @param name   the name of the person
 * @param age    the age of the person
 * @param gender the gender of the person
 */
    public Person(String id, String name, int age, Gender gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

/**
 * Returns the unique identifier of this person.
 * @return the ID of the person
 */
    public String getId() {
        return id;
    }

/**
 * Returns the name of this person.
 * @return the name of the person
 */
    public String getName() {
        return name;
    }

/**
 * Returns the age of this person.
 * @return the age of the person
 */
    public int getAge() {
        return age;
    }

/**
 * Returns the gender of this person.
 * @return the gender of the person
 */
    public Gender getGender() {
        return gender;
    }

/**
 * Returns the role of this person.
 * This method should be implemented by subclasses to return their specific role (e.g., "Patient", "Doctor").
 * @return the role of the person
 */
    public abstract String getRole();

/**
 * Returns the details of this person.
 * This method should be implemented by subclasses to return their specific details.
 * @return a string containing the person's details
 */
    public abstract String getDetails();
}