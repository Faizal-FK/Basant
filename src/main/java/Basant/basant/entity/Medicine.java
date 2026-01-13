//Controller  ---> Service ---> Repository ---> Entity ---> DB// Controller  ---> Service ---> Repository ---> Entity ---> DB

// package batata hai ye class kis folder (namespace) me rahegi
package Basant.basant.entity;

// JPA ka @Entity annotation import kar rahe hain
// Isse Spring ko pata chalta hai ki ye class DB table banegi
import jakarta.persistence.Entity;

// @Id annotation import — primary key ke liye
import jakarta.persistence.Id;

// @Table annotation import — table ka naam define karne ke liye
import jakarta.persistence.Table;

// @Entity = ye class ek database entity hai
// Matlab Spring isko table ke saath map karega
@Entity

// @Table(name = "medicine") = DB me table ka naam "medicine" hoga
// Agar ye nahi likhte, to table ka naam class ke naam se ban jaata
@Table(name = "medicine")
public class Medicine {
    // @Id = ye column primary key hoga
    // Har row uniquely identify hogi is ID se
    @Id
    private Long id;

    private String name;
    private String company;
    private double price;

    // id ka value return karega
    public Long getId() {
        return id;
    }

    // id set karega (DB insert se pehle)
    public void setId(Long id) {
        this.id = id;
    }

    // medicine ka naam return karega
    public String getName() {
        return name;
    }

    // medicine ka naam set karega
    public void setName(String name) {
        this.name = name;
    }

    // company ka naam return karega
    public String getCompany() {
        return company;
    }

    // company ka naam set karega
    public void setCompany(String company) {
        this.company = company;
    }

    // price return karega
    public double getPrice() {
        return price;
    }

    // price set karega
    public void setPrice(double price) {
        this.price = price;
    }

}