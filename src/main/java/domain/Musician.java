package domain;

public class Musician {

    private Long id;
    private String fullName;
    private String stageName;
    private String birthDate;
    private String country;

    public Musician() {
    }

    public Musician(String fullName, String stageName, String birthDate, String country) {
        this.fullName = fullName;
        this.stageName = stageName;
        this.birthDate = birthDate;
        this.country = country;
    }

    public Musician(Long id, String fullName, String stageName, String birthDate, String country) {
        this.id = id;
        this.fullName = fullName;
        this.stageName = stageName;
        this.birthDate = birthDate;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStageName() {
        return stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Musician { id=" + id +
                ", fullName=" + fullName +
                ", stageName=" + stageName +
                ", birthDate=" + birthDate +
                ", country=" + country + " }";
    }
}