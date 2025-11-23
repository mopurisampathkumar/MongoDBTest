package com.sampath.tutorials;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "files")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodeFile {
	@Id
    private String id;
    private String fileName;
    private String content;
    private long updatedAt;
	

}
