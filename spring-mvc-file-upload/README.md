# Spring MVC File Upload Example

This project demonstrates file upload functionality in a Spring MVC web application using Java-based configuration (Servlet 3.0+). It supports single and multiple file uploads, as well as file uploads with additional form data.
Spring offers for multipart (file upload) support in web applications
## Technologies

- Java 11+
- Spring MVC 5.2.x
- Servlet API 4.0.1
- JSP / JSTL 1.2
- Maven 3.6+
- Jetty 9.4.x or Tomcat 9
- Bootstrap 5 via WebJars (optional)

## Features

- Single file upload
- Multiple file upload
- File upload with additional form data (name, email, etc.)
- File upload with `@ModelAttribute` encapsulating form fields
- File size validation and error handling
- Files stored temporarily in the system temp director
## How Upload Works

1. **Configure Multipart**  
   `DispatcherServlet` with `MultipartConfigElement`.

2. **Spring Resolver**  
   `StandardServletMultipartResolver` bean in AppConfig.

3. **Form**  
   HTML `<input type="file">` with `enctype="multipart/form-data"`.

4. **Controller**  
   Receive `MultipartFile` (single) or `MultipartFile[]` (multiple).

5. **Additional Data**  
   Use `@RequestParam` or `@ModelAttribute` for extra form fields.

## Views

- `uploadFile.jsp` — Upload form  
- `fileUploadView.jsp` — Display uploaded files + form data  
- `uploadError.jsp` — Upload errors

## Config

- `TMP_FOLDER` — Temporary storage location  
- `MAX_UPLOAD_SIZE` — Maximum allowed file size (e.g., 12 MB)  
- MultipartConfigElement defines file size limits and thresholds

## How Upload Works

1. **Configure Multipart**  
   `DispatcherServlet` with `MultipartConfigElement`.

2. **Spring Resolver**  
   `StandardServletMultipartResolver` bean in AppConfig.

3. **Form**  
   HTML `<input type="file">` with `enctype="multipart/form-data"`.

4. **Controller**  
   Receive `MultipartFile` (single) or `MultipartFile[]` (multiple).

5. **Additional Data**  
   Use `@RequestParam` or `@ModelAttribute` for extra form fields.

## Views

- `uploadFile.jsp` — Upload form  
- `fileUploadView.jsp` — Display uploaded files + form data  


## Config

- `TMP_FOLDER` — Temporary storage location  
- `MAX_UPLOAD_SIZE` — Maximum allowed file size (e.g., 12 MB)  
- MultipartConfigElement defines file size limits and thresholds

## URL 

http://localhost:8080/spring-mvc-file-upload/
