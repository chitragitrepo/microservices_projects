package com.nobitha.springbootREST.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.nobitha.springbootREST.model.JobPost;
import com.nobitha.springbootREST.service.JobService;

@RestController // so mentioning RestController directly here we can it will give the JSON response and do not search for views or .jsp files
public class JobRESTController {
	
	@Autowired
	private JobService jobService;
	
	@GetMapping(path="jobPosts", produces = {"application/json"})
	//@ResponseBody // --> if we do not mention the ResponseBody so the spring will search for view which is searching for .jsp file so this PesponseBody will tell no we dont use views here and gives the JSON data
	public List<JobPost> getAllPosts() {
		
		return jobService.getAllJobPost();
	}
	
	@GetMapping("jobPost/{postId}")
	public JobPost getJobByPostId(@PathVariable("postId") int postId) {
		return jobService.getJobByPostId(postId);
		
	}

	@GetMapping("jobposts/{stream}")
	public List<JobPost> getJobPostByStream(@PathVariable("stream") String stream){
		return jobService.getJobPostByStream(stream);
	}
	
	
	//searching a job or keyword in the JobPost Databse and getting the word related profile
	@GetMapping("jobPosts/keyword/{keyword}")
	public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
		return jobService.search(keyword);
		
	}
	
	
	@PostMapping(path="jobPost", consumes= {"application/xml"})
	public JobPost addJobPost(@RequestBody JobPost jobPost) {
		jobService.addJobPost(jobPost);
		return jobPost;
	}
	//@PostMapping(path="jobPostById", consumes = {"application/xml"})
	
	@PutMapping("jobPost")
	public JobPost updateJob(@RequestBody JobPost jobPost) {
		jobService.updateJob(jobPost);
		return jobService.getJobByPostId(jobPost.getPostId());
	}
	
	@DeleteMapping("jobPost/{postId}")
	public String deleteJob(@PathVariable("postId") int postId) {
		jobService.deleteJob(postId);
		return "deleted";
		
	}
	
	@GetMapping("load")
	public String load() {
		jobService.loadData();
		return "success";
	}
	
	// jackson is a library where it converts the json request to xml request by using the PostMan
	// so if dont want that wecan add the path in GetMapping by mention that it can only accept the json requests
	// to accept the value we use "produces"
	//for exapmple @GetMapping(path="jobPosts", produces = {"application/json"}) -> that means it only gives json as output
	
	// similarly the value we use "consumes" --> it only gives that value as output
	//for example @PostMapping(path="jobPost", consumes= {"application/xml"}) --> it only takes xml as input 
	// these are only used for some special requirements onlyyy of required
	
}
