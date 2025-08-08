package com.telusko.SpringRestDemo.service;

//import com.telusko.JobApp.model.JobPost;
import com.telusko.SpringRestDemo.repo.JobRepo;
import com.telusko.SpringRestDemo.model.JobPost;

import com.telusko.SpringRestDemo.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class JobService {
    @Autowired
    private JobRepo jobRepo;

    public void load(){
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(
        new JobPost(101, "devops", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
        new JobPost(102, "springDev", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
        new JobPost(103, "Tester", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
        new JobPost(104, "SDE2", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
        new JobPost(105, "WEBDev", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React"))));

        jobRepo.saveAll(jobs);
    }

    public void addJob(JobPost job){
        //jobRepo.addJob(job);
        jobRepo.save(job);
    }

    public List<JobPost> getAllJobs(){
        //return jobRepo.getAllJobs();
        return jobRepo.findAll();
    }

    public JobPost getJobById(int id){
        //return jobRepo.getJob(id);
        return jobRepo.findById(id).orElse(new JobPost());
    }

    public void deleteJob(int id) {

        //jobRepo.deletejob(id);
        jobRepo.deleteById(id);
    }

    public void updateJob(JobPost job) {

        //jobRepo.updateJob(job);
        jobRepo.save(job);
    }

    public List<JobPost> searchbyKeyWord(String keyword) {
        return jobRepo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }
}
