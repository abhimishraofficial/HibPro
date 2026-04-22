package com.abhi;

import jakarta.persistence.*;

@Entity
@Table(name = "alien_table")

public class Alien {
    @Id
    private int aid;
    @Column(name="alien_name")
    private String aname;

    @Transient
private String tech;


    public int getAid() {
        return aid;
    }

    public void setAid(int sid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "sid=" + aid +
                ", aname='" + aname + '\'' +
                ", tech='" + tech + '\'' +
                '}';
    }
}
