package com.example.upload.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.upload.model.FileUploadForm;
import com.example.upload.model.FormDataWithFile;

@Controller
public class FileUploadController {

	@GetMapping("/")
	public String showForm(Model model) {
		model.addAttribute("command", new FileUploadForm());
		return "uploadFile";
	}

	// retrieve this variable from the request parameter inside our controller’s method
	
//	@RequestMapping(value = "/uploadFile", method = RequestMethod.POST)
//	public String submit(@RequestParam ("files") MultipartFile[] files, ModelMap modelMap) {
//	    modelMap.addAttribute("files", files);
//		return "fileUploadView";
//	}
	
	
//	@PostMapping("/uploadFileWithAddtionalData")
//	public String submit(@RequestParam("file") MultipartFile file, @RequestParam("name") String name,
//			@RequestParam("email") String email,
//			ModelMap modelMap) {
//
//		modelMap.addAttribute("name", name);
//		modelMap.addAttribute("email", email);
//		modelMap.addAttribute("file", file);
//		return "fileUploadView";
//	}
	
	/*
	 * encapsulate all the form fields in a model class and use @ModelAttribute
	 * annotation in the controller. This would be helpful when there are a lot of
	 * additional fields along with the file.
	 */
	@PostMapping("/uploadFileModelAttribute")
	public String submit(@ModelAttribute FormDataWithFile formDataWithFile, ModelMap modelMap) {
	    modelMap.addAttribute("formDataWithFile", formDataWithFile);
	    return "fileUploadView";
	}
	
}
