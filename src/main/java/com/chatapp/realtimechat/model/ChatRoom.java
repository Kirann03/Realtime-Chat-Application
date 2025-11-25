package com.chatapp.realtimechat.model;

import jakarta.persistence.*;

@Entity
public class ChatRoom {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String slug;
    private String name;

    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getSlug(){return slug;} public void setSlug(String slug){this.slug=slug;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
}
