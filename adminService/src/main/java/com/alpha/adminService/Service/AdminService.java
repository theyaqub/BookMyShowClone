package com.alpha.adminService.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alpha.adminService.ResponseStructure.ResponseStructure;
import com.alpha.adminService.dto.MovieResponseDTO;

@Service
public class AdminService {

	@Autowired
	private RestTemplate restTemplate;

	public ResponseEntity<ResponseStructure<MovieResponseDTO>> searchMovieService(String movieName) {

		String url = "http://localhost:8080/theater/findMovieByName?MovieName={movieName}";
		ResponseEntity<ResponseStructure<MovieResponseDTO>> response = restTemplate.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<ResponseStructure<MovieResponseDTO>>() {
				});

		return response;
	}

	public void updateMovieService(MovieResponseDTO dto) {

		String url = "http://localhost:8080/movie/findMovie?id=" + dto.getMovieId();
		ResponseEntity<ResponseStructure<MovieResponseDTO>> response = restTemplate.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<ResponseStructure<MovieResponseDTO>>() {
				});

		MovieResponseDTO movie = response.getBody().getData();
		movie.setTitle(dto.getTitle());
		movie.setDescription(dto.getDescription());
		movie.setCast(dto.getCast());
		movie.setLanguage(dto.getLanguage());
		movie.setDuration(dto.getDuration());

		String updateUrl = "http://localhost:8080/theater/movie/update";

		restTemplate.exchange(updateUrl, HttpMethod.PUT, new HttpEntity<>(movie),
				new ParameterizedTypeReference<ResponseStructure<MovieResponseDTO>>() {
				});

	}

}
