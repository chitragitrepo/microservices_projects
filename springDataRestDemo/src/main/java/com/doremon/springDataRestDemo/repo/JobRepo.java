package com.doremon.springDataRestDemo.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.doremon.springDataRestDemo.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

}
