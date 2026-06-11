package com.nobitha.springbootREST.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nobitha.springbootREST.model.JobPost;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer>{
	
	
	public List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

    List<JobPost> findByPostProfileContainingStream(String stream);
}



//
//	// arrayList to store store JobPost objects
//	List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//			new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
//					List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
//			new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
//					List.of("HTML", "CSS", "JavaScript", "React")),
//			new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
//					List.of("Python", "Machine Learning", "Data Analysis")),
//			new JobPost(4, "Network Engineer",
//					"Design and implement computer networks for efficient data communication", 5,
//					List.of("Networking", "Cisco", "Routing", "Switching")),
//			new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
//					List.of("iOS Development", "Android Development", "Mobile App"))));
//
//	public List<JobPost> getallJobs() {
//		return jobs;
//	}
//
//	public void addJob(JobPost job) {
//		jobs.add(job);
//		System.out.println(jobs);
//
//	}
//
//	public JobPost getJobByPostId(int postId) {
//		
//		for(JobPost jobByPostId : jobs) {
//			if(jobByPostId.getPostId() == postId) {
//				return jobByPostId;
//			}
//		}
//		return null;
//	}
//
//	public JobPost updateJob(JobPost jobPost) {
//		for(JobPost jobPostNew : jobs)
//			if(jobPostNew.getPostId() == jobPost.getPostId()) {
//				jobPostNew.setPostDesc(jobPost.getPostDesc());
//				jobPostNew.setPostProfile(jobPost.getPostProfile());
//				jobPostNew.setPostTechStack(jobPost.getPostTechStack());
//				jobPostNew.setReqExperience(jobPost.getReqExperience());
//			}
//		return null;
//	}
//
//	public void deleteJob(int postId) {
//		for(JobPost jobToDelete : jobs) {
//			if(jobToDelete.getPostId() == postId) {
//				jobs.remove(jobToDelete);
//			}
//		}
//	}
//

