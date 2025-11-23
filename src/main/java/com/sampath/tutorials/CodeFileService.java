package com.sampath.tutorials;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CodeFileService {
	
	@Autowired
	private CodeFileRepository codeFileRepository;
	
	public CodeFile createFile(CodeFile file) {
        file.setUpdatedAt(System.currentTimeMillis()+"");
        return codeFileRepository.save(file);
    }
	public CodeFile updateFile(String id, String content) {
        CodeFile file = codeFileRepository.findById(id).orElseThrow();
        file.setContent(content);
        file.setUpdatedAt(System.currentTimeMillis()+"");
        return codeFileRepository.save(file);
    }
	public List<CodeFile> getAll() {
        return codeFileRepository.findAll();
    }

    public CodeFile getById(String id) {
        return codeFileRepository.findById(id).orElseThrow();
    }

    public String delete(String id) {
        codeFileRepository.deleteById(id);
        return "File Deleted Succeccfully";
    }
}
