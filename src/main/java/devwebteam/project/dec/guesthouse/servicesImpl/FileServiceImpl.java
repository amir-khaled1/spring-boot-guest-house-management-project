package devwebteam.project.dec.guesthouse.servicesImpl;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import devwebteam.project.dec.guesthouse.services.FileService;

@Service
public class FileServiceImpl implements FileService {
	@Value("${file.upload-dir}")
	private String uploadDir;
	@Value("${files.images.endpoint}")
	private String imgbaseUrl;

	private String saveFile(MultipartFile file) throws IOException {

		Path uploadDirPath = Paths.get(uploadDir);
		String fileName = file.getOriginalFilename();
		Path filePath = uploadDirPath.resolve(fileName);
		Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
		return fileName;

	}

	public String createFile(MultipartFile file) {
		String fileName = null;
		try {
			fileName = saveFile(file);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "http://localhost:9000/api/files/images" + "/" + fileName;
		
	}

}
