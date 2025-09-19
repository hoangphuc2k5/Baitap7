package bai7.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="users")
@NamedQuery(name="User.findAll", query="SELECT u FROM User u")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name="username", columnDefinition = "NVARCHAR(255)")
    private String username;
    
    @Column(name="password", columnDefinition = "NVARCHAR(255)")
    private String password;
    
    @Column(name="email", columnDefinition = "NVARCHAR(255)")
    private String email;
    
    @Column(name="fullname", columnDefinition = "NVARCHAR(255)")
    private String fullname;
    
    @Column(name="images", columnDefinition = "NVARCHAR(MAX)")
    private String images;
    
    @Column(name="isAdmin")
    private Boolean isAdmin;
    
    @Column(name="isActive")
    private Boolean isActive;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="createDate")
    private Date createDate;
}
