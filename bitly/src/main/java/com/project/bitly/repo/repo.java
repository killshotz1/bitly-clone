package com.project.bitly.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.bitly.model.ModelDB;

@Repository
public interface repo extends JpaRepository<ModelDB, Long> {

    boolean existsByShortCode(String url);



    @org.springframework.data.jpa.repository.Query("SELECT m.shortCode FROM ModelDB m WHERE m.longUrl = :url")
    String findShortCodeByLongUrl(@org.springframework.data.repository.query.Param("url") String url);


@org.springframework.data.jpa.repository.Query("SELECT m.longUrl FROM ModelDB m WHERE m.shortCode = :code")
String findLongUrlByShortCode(@org.springframework.data.repository.query.Param("code") String code);


   
}
