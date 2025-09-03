package com.kodnest.Spring;


import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProjectController {
projectService service;

public ProjectController(projectService service) {
	super();
	this.service = service;
}
@PostMapping("/add")
public void add(@RequestBody Product p) {
service.add(p);
}
@GetMapping("/get/{categoryid}")
public List<Product> get(@PathVariable("categoryid") int categoryid) {
    return service.getByCategoryId(categoryid);
}
@DeleteMapping("/delete/{pid}")
public String delete(@PathVariable int pid) {
    service.deleteById(pid);
    return "Product with id " + pid + " deleted successfully!";
}
@GetMapping("/getProduct/{pid}")
public Product getProduct(@PathVariable int pid) {
    return service.getProductWithCategory(pid);
}
}
