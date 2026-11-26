package com.alpha.adminService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.adminService.ResponseStructure.ResponseStructure;
import com.alpha.adminService.Service.AdminService;
import com.alpha.adminService.dto.MovieResponseDTO;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	@GetMapping("/movie/search")
	public ResponseEntity<ResponseStructure<MovieResponseDTO>> searchMovie(@RequestParam String movieName) {
		return adminService.searchMovieService(movieName);
	}
	
	@PutMapping("/movie/update")
	public void updateMovie(@RequestBody MovieResponseDTO dto) {
		adminService.updateMovieService(dto);
	}
}
