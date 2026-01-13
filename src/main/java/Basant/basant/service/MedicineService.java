// Ye package batata hai ki ye file service layer ka hissa hai
package Basant.basant.service;

// Repository ko use karne ke liye import
import Basant.basant.repository.MedicineRepository;

// Entity import (Medicine object use karne ke liye)
import Basant.basant.entity.Medicine;

// @Service annotation import
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service = Spring ko batata hai
// "Ye class business logic handle karegi"
@Service
public class MedicineService {
    // Repository ka reference
    // final isliye kyunki ye change nahi hona chahiye
    private final MedicineRepository medicineRepository;

    // constructor
    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    // -------- BUSINESS METHODS --------

    // 1️⃣ Save medicine (CREATE)
    public Medicine saveMedicine(Medicine medicine) {

        // Repository ka save() method call
        // Ye DB me INSERT ya UPDATE karega
        return medicineRepository.save(medicine);

    }

    // 2️⃣ Get all medicines (READ ALL)
    public List<Medicine> getAllMedicines() {
        // findAll() = SELECT * FROM medicine
        return medicineRepository.findAll();
    }

    // 3️⃣ Get medicine by ID (READ ONE)
    public Optional<Medicine> getMedicineById(Long id) {
        // findALl() = SELECT * FROM medicine WHERE id = ?
        return medicineRepository.findById(id);
    }

    // 4️⃣ Delete medicine by ID (DELETE)
    public void deleteMedicine(Long id) {
        // deleteById() = DELETE FROM medicine where id = ?
        medicineRepository.deleteById(id);
    }

}