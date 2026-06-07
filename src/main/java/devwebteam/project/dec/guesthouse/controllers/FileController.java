package devwebteam.project.dec.guesthouse.controllers;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("api/files")
public class FileController {
	@Value("${file.upload-dir}")
	private String uploadDir;
	@GetMapping("/images/{image_id}")
	public ResponseEntity<Resource> getImage(@PathVariable String image_id) {
		// get the file path and pass to the resource
		System.out.println(uploadDir);
		
		Resource resource = null;
		try {
			Path filepath = Paths.get(uploadDir, image_id);
			resource = new UrlResource(filepath.toUri());
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch(InvalidPathException e) {
			System.out.println("the path is not valid");
		}
			return ResponseEntity
					.ok()
					.contentType(MediaType.IMAGE_JPEG)
					.body(resource);
		
	}

}
