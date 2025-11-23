package com.sampath.tutorials;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/files")
public class CodeFileController {
	@Autowired
	private CodeFileService codeFileService;
	@PostMapping
    public CodeFile create(@RequestBody CodeFile file) {
        return codeFileService.createFile(file);
    }

    @PutMapping("/{id}")
    public CodeFile update(@PathVariable String id, @RequestBody String content) {
        return codeFileService.updateFile(id, content);
    }

    @GetMapping
    public List<CodeFile> getAll() {
        return codeFileService.getAll();
    }

    @GetMapping("/{id}")
    public CodeFile getById(@PathVariable String id) {
        return codeFileService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
    	codeFileService.delete(id);
    }
	
	
	

}
