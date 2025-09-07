<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload Result</title>
</head>
<body>
	<h2>Files with Additional Data</h2>
	<%-- Multi file upload
	<table border="1">
		<tr>
			<th>File Name</th>
			<th>Content Type</th>
		</tr>
		<c:forEach items="${files}" var="file">
			<tr>
				<td>${file.originalFilename}</td>
				<td>${file.contentType}</td>
			</tr>
		</c:forEach>
	</table>--%>

	<%--<p><strong>Name:</strong> ${name}</p>
    <p><strong>Email:</strong> ${email}</p>

    <h3>Uploaded File</h3>
    <table border="1">
        <tr>
            <th>File Name</th>
            <th>Content Type</th>
        </tr>
        <tr>
            <td>${file.originalFilename}</td>
            <td>${file.contentType}</td>
        </tr>
    </table>--%>


	<p>
		<strong>Name:</strong> ${formDataWithFile.name}
	</p>
	<p>
		<strong>Email:</strong> ${formDataWithFile.email}
	</p>

	<h3>Uploaded File</h3>
	<p>File Name: ${formDataWithFile.file.originalFilename}</p>
	<p>Content Type: ${formDataWithFile.file.contentType}</p>
	<p>File Size: ${formDataWithFile.file.size} bytes</p>


</body>
</html>