package com.nobitha.springbootREST.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nobitha.springbootREST.model.JobPost;
import com.nobitha.springbootREST.repo.JobRepo;



@Service
public class JobService {
	
	@Autowired
	private JobRepo jobRepo;
	
//	public void addJobPost(JobPost job) {
//		jobRepo.addJob(job);
//	}
//	
//	public List<JobPost> getAllJobPost(){
//		return jobRepo.getallJobs();
//	}
//
//	public JobPost getJobByPostId(int postId) {
//		
//		return jobRepo.getJobByPostId(postId);
//	}
//
//	public JobPost updateJob(JobPost jobPost) {
//		return jobRepo.updateJob(jobPost);
//	}
//
//	public void deleteJob(int postId) {
//		jobRepo.deleteJob(postId);
//		
//	}
	
	public void addJobPost(JobPost job) {
		jobRepo.save(job);
	}
	
	public List<JobPost> getAllJobPost(){
		return jobRepo.findAll();
	}

	public JobPost getJobByPostId(int postId) {

		int num = 10/0;
		return jobRepo.findById(postId).orElse(new JobPost());
	}

	public JobPost updateJob(JobPost jobPost) {
		return jobRepo.save(jobPost);
	}

	public void deleteJob(int postId) {
		jobRepo.deleteById(postId);
		
	}
	
	public void loadData() {
		List<JobPost> jobs = new ArrayList<>(Arrays.asList(
				new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java and API", 2,
						List.of("Core Java", "J2EE", "Spring Boot", "Hibernate", "API")),
				new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
						3, List.of("HTML", "CSS", "JavaScript", "React")),
				new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
						List.of("Python", "Machine Learning", "Data Analysis")),
				new JobPost(4, "Network Engineer",
						"Design and implement computer networks for efficient data communication and API", 5,
						List.of("Networking", "Cisco", "Routing", "Switching", "API")),
				new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android",
						3, List.of("iOS Development", "Android Development", "Mobile App", "API"))));
		
		jobRepo.saveAll(jobs);
	}

	public List<JobPost> search(String keyword) {
		
		return jobRepo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
		
	}

	public List<JobPost> getJobPostByStream(String stream) {
		return jobRepo.findByPostProfileContainingStream(stream);
	}
}
