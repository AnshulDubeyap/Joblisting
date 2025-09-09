package Anshul.Repository;

import Anshul.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



public interface SearchRepository{

	List<Post> findByText(String text);
}
