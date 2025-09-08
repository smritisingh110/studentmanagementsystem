package com.smriti.demo.entity.user;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("PARENT")

public class Parent extends User {

    @Column(name = "occupation", length = 100)
    private String occupation;

    @Column(name = "annual_income")
    private Long annualIncome;

    @Column(name = "emergency_contact", length = 15)
    private String emergencyContact;

    @Column(name = "relationship_to_student", length = 50)
    private String relationshipToStudent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Student> children = new ArrayList<>();

    // Constructors
    public Parent() {
        super();
        this.setRole(UserRole.PARENT);
    }

    public Parent(String username, String email, String firstName, String lastName) {
        super(username, email, firstName, lastName, UserRole.PARENT);
    }

    // Getters and Setters
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public Long getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(Long annualIncome) { this.annualIncome = annualIncome; }

    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }

    public String getRelationshipToStudent() { return relationshipToStudent; }
    public void setRelationshipToStudent(String relationshipToStudent) { this.relationshipToStudent = relationshipToStudent; }

    public List<Student> getChildren() { return children; }
    public void setChildren(List<Student> children) { this.children = children; }
}