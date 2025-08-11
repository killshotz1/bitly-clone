package com.project.bitly.service;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.bitly.model.ModelDB;
import com.project.bitly.repo.repo;

@Service
public class service {

    @Autowired
    repo repo;

    public String  generate(ModelDB model) {
       String s= Urlcheck(model.getLongUrl());
       if(!(s==null)){
        return s;
       }
        String url =code();
        boolean a =Codecheck(url);

       if(a==false){
       model.setShortCode(url);
       System.out.println("aryan abaiba");
       System.out.println(model.getId());
      repo.save(model);
       return url;
       }
       else{
        return generate(model);
    
       }  
    }

    public boolean Codecheck(String url){
       return repo.existsByShortCode(url);
    }

    public String Urlcheck(String url ){
       String a= repo.findShortCodeByLongUrl(url);
       return a;
    }
   


    public String code(){
         String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        Random random = new Random();
        StringBuilder shortUrl = new StringBuilder(8);

        for (int i = 0; i < 8; i++) {
            shortUrl.append(characters.charAt(random.nextInt(characters.length())));
        }
      return shortUrl.toString();
    }
}
