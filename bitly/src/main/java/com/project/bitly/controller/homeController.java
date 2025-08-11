package com.project.bitly.controller;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.bitly.DTO.gen;
import com.project.bitly.model.ModelDB;
import com.project.bitly.service.service;
import com.project.bitly.repo.repo;

@RestController
public class homeController {

    @Autowired
    service service;

    @Autowired
    repo repo;

    @GetMapping("/home")
    public String home (){
        return "welcome to bitly";
    }

    @PostMapping("/GEN_Bitly")
    public String GEN_Bitly(@RequestBody gen repo){
        ModelDB model=new ModelDB();
        model.setLongUrl(repo.getLongUrl());
        model.setExpiresAt(repo.getExpiresAt());
        return service.generate(model);
    }


    @GetMapping("bitly.AP/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code){
        String url=repo.findLongUrlByShortCode(code);
        if(url==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.FOUND)
            .header("Location", url)
            .build();
    }
}
