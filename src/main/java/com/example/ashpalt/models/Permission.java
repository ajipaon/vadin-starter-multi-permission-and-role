package com.example.ashpalt.models;

import jakarta.persistence.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "permissions")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(length = 500)
    private String description;

    @Column(name = "resource_type")
    private String resourceType; // product, category, order, user, role

    @Column(name = "action_type")
    private String actionType; // view, create, edit, delete, manage, restore

//    @ManyToMany(mappedBy = "permissions")
//    @JsonIgnore
//    private Set<Roles> roles = new HashSet<>();

    // Constructors
    public Permission() {}

    public Permission(String name, String slug, String resourceType, String actionType) {
        this.name = name;
        this.slug = slug;
        this.resourceType = resourceType;
        this.actionType = actionType;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

//    public Set<Roles> getRoles() {
//        return roles;
//    }
//
//    public void setRoles(Set<Roles> roles) {
//        this.roles = roles;
//    }
}