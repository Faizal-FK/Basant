// Ye package batata hai ki ye controller layer ka part hai
package Basant.basant.controller;

// Medicine entity import
import Basant.basant.entity.Medicine;

// Service import (business logic ke liye)
import Basant.basant.service.MedicineService;

// REST annotations import
import org.springframework.web.bind.annotation.*;

// HTTP response control ke liye
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

// @RestController = ye class REST APIs expose karegi
// @Controller + @ResponseBody ka combination
@RestController

// @RequestMapping = base URL define karta hai
// Is controller ki sari APIs /api/medicines se start hongi
@RequestMapping("/api/medicines")
public class MedicineController {

    // Service ka reference
    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }
    // ------------------APIS----------------------

    // 1️⃣ CREATE medicine
    // HTTP POST request handle karega

    @PostMapping
    public Medicine createMedicine(@RequestBody Medicine medicine) {
        // Json body ko madicine object me convert karenga
        // phir service ko pass karenga
        return medicineService.saveMedicine(medicine);
    }

    // 2️⃣ GET ALL medicines
    // HTTP GET request handle karega
    @GetMapping
    public List<Medicine> getAllMedicines() {

        // Sare medicines DB se laayega
        return medicineService.getAllMedicines();
    }

    // 3️⃣ GET medicine by ID
    // URL example: /api/medicines/1
    @GetMapping("/{id}")
    public ResponseEntity<Medicine> getMedicineById(@PathVariable Long id) {
        // id se medicine search karenga
        Optional<Medicine> medicine = medicineService.getMedicineById(id);
        // agr medicine mil gayi
        if (medicine.isPresent()) {
            return ResponseEntity.ok(medicine.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 4️⃣ DELETE medicine by ID
    // URL example: /api/medicines/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        // pehle check kerega record hai ya nhi
        Optional<Medicine> medicine = medicineService.getMedicineById(id);

        if (medicine.isPresent()) {
            medicineService.deleteMedicine(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}