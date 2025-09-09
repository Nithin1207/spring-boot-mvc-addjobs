package com.nithin.sellmycar.service;

import java.util.*;
import com.nithin.sellmycar.model.Jobpost;
import com.nithin.sellmycar.repo.JobRepo;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class JobService {
    @Autowired
    private JobRepo repo;

    public void addJob(Jobpost jobpost) {

        repo.addJob(jobpost);

    }

    public List<Jobpost> getAllJobs() {
        return repo.getAllJobs();
    }

}
