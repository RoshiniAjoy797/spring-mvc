package com.example.upload.model;

import org.springframework.web.multipart.MultipartFile;

public class FileUploadForm {
//	private MultipartFile[] files;
//
//	public MultipartFile[] getFile() {
//		return files;
//	}
//
//	public void setFile(MultipartFile[] file) {
//		this.files = file;
//	}
//	
	private MultipartFile files;

	public MultipartFile  getFile() {
		return files;
	}

	public void setFile(MultipartFile file) {
		this.files = file;
	}

}
