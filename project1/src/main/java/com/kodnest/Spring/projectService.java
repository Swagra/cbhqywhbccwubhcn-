package com.kodnest.Spring;



import java.util.List;   // ✅ correct import

import org.springframework.stereotype.Service;

@Service
public class projectService {
    private final ProjectRepo repo;

    public projectService(ProjectRepo repo) {
        this.repo = repo;
    }

    public void add(Product p) {
        repo.save(p);
    }

    public List<Product> getByCategoryId(int id) {
        return repo.findByCategoryId(id);
    }
    public void deleteById(int pid) {
        repo.deleteById(pid);   // built-in JPA method
    }
    public Product getProductWithCategory(int pid) {
        return repo.findById(pid)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + pid));
    }

}

