package controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import dao.MovieDao;
import entity.Movie;

@Controller
public class MovieController {
	
	@Autowired
	MovieDao movieDao;
	
	@GetMapping("/")                   
	public String loadMain() {
		return "main.jsp";
	}
	
	@GetMapping("/add")
	public String loadAdd() {
		return "add.jsp";
	}
	
	
	@PostMapping("/add")
	public String add(Movie movie , RedirectAttributes atributes){
		movieDao.save(movie);
		atributes.addFlashAttribute("message", "Data Added Success");
		return "redirect:/";
	}
	
	
	@GetMapping("/manager")
	public String view(ModelMap map) {
		map.put("movies", movieDao.fetchMovies());
		return "view.jsp";
	}
	
	@GetMapping("/delete") 
	public String delete(@RequestParam("id") long id , RedirectAttributes attributes) {
		movieDao.deleteById(id);
		attributes.addFlashAttribute("message","Record Deleted Success" );
		return "redirect:/manager";
		
	}
	
	@GetMapping("/edit")
	public String edit(@RequestParam("id") long id , ModelMap map) {
		Movie movie = movieDao.findById(id);
		map.put("movie",movie);
		return "edit.jsp";
	}
	
	@PostMapping("/update")
	public String update(Movie movie, RedirectAttributes attributes){
		movieDao.update(movie);
		attributes.addFlashAttribute("message","edit success fully");
		return "redirect:/manager";
		
	}
	}
