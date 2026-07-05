package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import Enum.Gender;
import Enum.Qualification;
import Enum.AccountType;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
    private String email;
    private String fullName;
    private Date dateOfBirth;
    private Gender gender;
    private String city;
    private Date dateJoined;
    private String bio;
    private Qualification qualification;
    public List<User> follower;
    public List<User> following;
    public List<Post> posts;
    private AccountType accountType;

    public User(String username, String password, String email, String fullName, AccountType accountType) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.accountType = accountType;
        this.dateJoined = new Date();
        this.follower = new ArrayList<>();
        this.following = new ArrayList<>();
        this.posts = new ArrayList<>();
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public void setGender(Gender gender) {
        this.gender = gender;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
    public void setQualification(Qualification qualification) {
        this.qualification = qualification;
    }
    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }


    @Override
    public String toString(){
        return "Username :"+this.username+" Fullname :"+this.fullName+" Gender :"+this.gender+" Date Joined :"+this.dateJoined+" Bio :"+this.bio+" City :"+this.city+" Qualification :"+this.qualification;
    }
}
