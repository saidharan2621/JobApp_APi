package com.telusko.SpringRestDemo;

import com.telusko.SpringRestDemo.model.JobPost;
import com.telusko.SpringRestDemo.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService jobService;

    @GetMapping("jobPosts")
    public List<JobPost> getJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("jobPosts/{PostId}")
    public JobPost getJobById(@PathVariable("PostId") int id) {
        return jobService.getJobById(id);
    }

    @DeleteMapping("jobPosts/{PostId}")
    public String DeleteJobById(@PathVariable("PostId") int id) {
        jobService.deleteJob(id);
        return  "Delete Job Successfully";
    }

    @PostMapping("jobPost")
    public void addJob(@RequestBody JobPost job) {
        jobService.addJob(job);
    }

    @PutMapping("jobPosts")
    public JobPost updateJob(@RequestBody JobPost job) {
        jobService.updateJob(job);
        return job;
    }
    @GetMapping("load")
    public String load(){
        jobService.load();
        return "success";
    }
    @GetMapping("jobPosts/search/{keyword}")
    public List<JobPost> searchbykeyword(@PathVariable("keyword") String keyword){

        return jobService.searchbyKeyWord(keyword);



    }
}
