package com.telusko.SpringRestDemo.repo;

import com.telusko.SpringRestDemo.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {


    public List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

}

//List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//        new JobPost(101, "devops", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
//        new JobPost(102, "springDev", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
//        new JobPost(103, "Tester", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
//        new JobPost(104, "SDE2", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React")),
//        new JobPost(105, "WEBDev", "jsanandjasnn", 3, List.of("HTML", "CSS", "JavaScript", "React"))));
//
//public List<JobPost> getAllJobs() {
//    return jobs;
//}
//
//public void addJob(JobPost job) {
//    jobs.add(job);
//    System.out.println(jobs);
//}
//
//public JobPost getJob(int PostId) {
//    for (JobPost job : jobs) {
//        if (job.getPostId() == PostId) {
//            return job;
//        }
//    }
//
//    return null;
//}
//
//public void deletejob(int id) {
//
//    jobs.removeIf(job1 -> job1.getPostId() == id);
//}
//
//public void updateJob(JobPost job) {
//
//    for (JobPost job2 : jobs) {
//        if (job2.getPostId() == job.getPostId()) {
//            job2.setPostId(job.getPostId());
//            job2.setPostProfile(job.getPostProfile());
//            job2.setPostDesc(job.getPostDesc());
//            job2.setReqExperience(job.getReqExperience());
//            job2.setPostTechStack(job.getPostTechStack());
//        }
//    }
//}
