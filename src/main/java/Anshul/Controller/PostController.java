package Anshul.Controller;

import Anshul.Repository.PostRepository;
import Anshul.Repository.SearchRepository;
import Anshul.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;


import java.io.IOException;
import java.util.List;

@RestController
public class PostController {

	// Initialize PostRepository
	@Autowired
	PostRepository repo;

	@Autowired
	SearchRepository searchRepo;

	// Whenever some hits the root URL, it will redirect to the swagger UI
	@GetMapping("/")
	public RedirectView home() {
		return new RedirectView("/swagger-ui/index.html");
	}

	@GetMapping("/posts")
	public List<Post> getAllPosts(){
		return repo.findAll();
	}

	@PostMapping("/post")
	public Post addPost(@RequestBody Post post){
		return repo.save(post);
	}

	@GetMapping("/posts/{text}")
	public List<Post> search(@PathVariable String text){

		return searchRepo.findByText(text);
	}



}
