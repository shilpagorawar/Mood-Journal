package com.example.Assignment.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.Assignment.entity.MoodTracker;
import com.example.Assignment.repository.MoodRepository;

@Controller
public class MoodCotroller {
	@Autowired
	MoodRepository repository;
	
	@GetMapping("/")
	public String loadMain()
	{
		return "main.html";
	}
	@GetMapping("/insert")
	public String loadInsertForm() {
		return "insert.html";
	}

	@PostMapping("/insert")
	public String saveRecord(MoodTracker moodTracker, ModelMap map) {
		repository.save(moodTracker);
		map.put("message", "Movie Added Success");
		return "main.html";
	}

	@GetMapping("/fetch")
	public String fetch(ModelMap map) {
		List<MoodTracker> moodTrackers = repository.findAll();
		if (moodTrackers.isEmpty()) {
			map.put("message", "No Records Present");
			return "main.html";
		}
		map.put("mood", moodTrackers);
		return "fetch.html";
	}
//	@GetMapping("/delete")
//	public String delete(@RequestParam Long id, ModelMap map) {
//	    if (repository.existsById(id)) {
//	        repository.deleteById(id);
//	        map.put("message", "Mood deleted successfully!");
//	    } else {
//	        map.put("message", "Mood with ID " + id + " not found!");
//	    }
//
//	    // After deletion, fetch all movies again
//	    List<Movie> movies = repository.findAll();
//	    map.put("moods", moods);
//
//	    return "fetch.html"; // or "main.html", depending on what you want to show
//	}
@GetMapping("/delete")
	
	public String deleteMovie(@RequestParam Long id,ModelMap map) {
	    
	        repository.deleteById(id);
	       
	        map.put("message", "Mood record deleted");
	        return fetch(map);
	}
	@GetMapping("/update")
	public String update(@RequestParam long id,ModelMap model ) {
		Optional<MoodTracker> o=repository.findById(id);
//		Mood mood=o.get();
		model.put("mood", o.get());
		return "update.html";
	}
	@PostMapping("/update")
	public String update(@ModelAttribute MoodTracker moodTracker) {
		repository.save(moodTracker);
		return "redirect:/fetch";
	}
}

