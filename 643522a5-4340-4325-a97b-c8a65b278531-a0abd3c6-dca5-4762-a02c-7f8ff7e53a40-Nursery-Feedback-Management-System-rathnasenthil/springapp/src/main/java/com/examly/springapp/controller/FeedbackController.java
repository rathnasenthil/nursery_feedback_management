package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {
    @Autowired
    FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<Feedback> saveFeedback(@RequestBody Feedback feedback){
        Feedback f = feedbackService.saveFeedback(feedback);
        if(f!=null){
            return new ResponseEntity<>(f,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

    }
    @GetMapping
    public ResponseEntity<List<Feedback>> getAll(){
        List<Feedback> f = feedbackService.getAll();
        if(!f.isEmpty()){
            return new ResponseEntity<>(f,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable long id){
        Feedback f = feedbackService.getFeedbackById(id);
        if(f!=null){
            return new ResponseEntity<>(f,HttpStatus.OK);
        }
        return new ResponseEntity<>(f,HttpStatus.NOT_FOUND);
    }
}
