package czb.myapplication.network.model;

public class ProfileResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String bio;
    private Integer age;
    private String gender;
    private String city;
    private String lookingFor;
    private String profilePhotoUrl;
    private String createdAt;

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public Integer getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getCity() {
        return city;
    }

    public String getLookingFor() {
        return lookingFor;
    }

    public String getProfilePhotoUrl() {
        return profilePhotoUrl;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}