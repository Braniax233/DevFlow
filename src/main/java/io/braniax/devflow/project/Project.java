package io.braniax.devflow.project;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
@Entity @Table(name="projects")
public class Project {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=120) private String name;
 @Column(length=1000) private String description;
 @Column(nullable=false,updatable=false) private Instant createdAt;
 protected Project() {}
 public Project(String name,String description){this.name=name;this.description=description;}
 @PrePersist void onCreate(){createdAt=Instant.now();}
 public UUID getId(){return id;} public String getName(){return name;}
 public String getDescription(){return description;} public Instant getCreatedAt(){return createdAt;}
}