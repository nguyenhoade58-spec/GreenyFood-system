package vn.fs.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;
import java.util.UUID;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import vn.fs.entities.User;
import vn.fs.repository.UserRepository;

/**
 * @author DongTHD
 *
 */
@Controller
@RequestMapping("/loadImage")

public class LoadImageController {

//	@Value("${upload.path}")
//	private String pathUploadImage;
//
//	@GetMapping(value = "loadImage")
//
//	@ResponseBody
//	public byte[] index(@RequestParam(value = "imageName") String imageName, HttpServletResponse response)
//			throws IOException {
//		response.setContentType("image/jpeg");
//		File file = new File(pathUploadImage + File.separatorChar + imageName);
//		InputStream inputStream = null;
//		if (file.exists()) {
//			try {
//				inputStream = new FileInputStream(file);
//			} catch (FileNotFoundException e) {
//				e.printStackTrace();
//			}
//			if (inputStream != null) {
//				return IOUtils.toByteArray(inputStream);
//			}
//		}
//		return null;
//	}
	
	
	
	
	
	
	
	
	/*
	 * @Value("${upload.path}") private String pathUploadImage;
	 * 
	 * @Autowired private UserRepository userRepository;
	 * 
	 * // Load ảnh
	 * 
	 * @GetMapping
	 * 
	 * @ResponseBody public ResponseEntity<byte[]> index(@RequestParam("imageName")
	 * String imageName) throws IOException { File file = new File(pathUploadImage,
	 * imageName);
	 * 
	 * if (!file.exists()) { return ResponseEntity.notFound().build(); }
	 * 
	 * byte[] bytes = Files.readAllBytes(file.toPath()); String contentType =
	 * Files.probeContentType(file.toPath());
	 * 
	 * return ResponseEntity.ok() .header(HttpHeaders.CONTENT_TYPE, contentType !=
	 * null ? contentType : "image/jpeg") .body(bytes); }
	 * 
	 * // Upload ảnh avatar mới
	 * 
	 * @PostMapping("/uploadAvatar") public String
	 * uploadAvatar(@RequestParam("file") MultipartFile file,
	 * 
	 * @RequestParam("userId") Long userId) throws IOException { if
	 * (!file.isEmpty()) { String fileName = UUID.randomUUID() + "_" +
	 * file.getOriginalFilename();
	 * 
	 * Path path = Paths.get(pathUploadImage, fileName);
	 * Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
	 * 
	 * User user = userRepository.findById(userId).orElseThrow();
	 * user.setAvatar(fileName); userRepository.save(user); }
	 * 
	 * // Quay lại trang account (chỗ hiển thị avatar) return "redirect:/profile"; }
	 */
	
	
	
	
	
	@Value("${upload.path}")
    private String pathUploadImage;

    @Autowired
    private UserRepository userRepository;

    // Load ảnh
    @GetMapping
    @ResponseBody
    public ResponseEntity<byte[]> index(@RequestParam("imageName") String imageName) throws IOException {
        File file = new File(pathUploadImage, imageName);

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        byte[] bytes = Files.readAllBytes(file.toPath());
        String contentType = Files.probeContentType(file.toPath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, contentType != null ? contentType : "image/jpeg")
                .body(bytes);
    }

    // Upload ảnh avatar mới
    @PostMapping("/uploadAvatar")
    public String uploadAvatar(@RequestParam("file") MultipartFile file,
                               @RequestParam("userId") Long userId) throws IOException {
        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path path = Paths.get(pathUploadImage, fileName);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            User user = userRepository.findById(userId).orElseThrow();
            user.setAvatar(fileName);
            userRepository.save(user);

            // Kiểm tra role
            boolean isAdmin = user.getRoles().stream()
                                  .anyMatch(role -> role.getName().equalsIgnoreCase("ROLE_ADMIN"));

            if (isAdmin) {
                return "redirect:/admin/home"; // trang dành cho admin
            }

            boolean isUser = user.getRoles().stream()
                                 .anyMatch(role -> role.getName().equalsIgnoreCase("ROLE_USER"));

            if (isUser) {
                return "redirect:/profile"; // trang dành cho user
            }

            // Trường hợp không có role nào khớp
            return "redirect:/login";
        }

        return "redirect:/login";
    }
	
	

}
