//Controller ---> Service ---> Repository ---> DB

// Ye package batata hai ki ye file repository layer ka hissa hai
package Basant.basant.repository;

// JpaRepository import kar rahe hain
// Ye Spring Data JPA ka ready-made interface hai
import org.springframework.data.jpa.repository.JpaRepository;

import Basant.basant.entity.Medicine;

// @Repository likhna optional hai
// JpaRepository extend karne se Spring khud isko repository maan leta hai

// MedicineRepository = DB access layer
// Iska kaam sirf database se baat karna hai
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    // Yahan koi code likhne ki zarurat nahi hoti
    // JpaRepository already CRUD methods deta hai

}
