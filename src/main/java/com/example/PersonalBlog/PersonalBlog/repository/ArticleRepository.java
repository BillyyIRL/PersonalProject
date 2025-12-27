package com.example.PersonalBlog.PersonalBlog.repository;

import com.example.PersonalBlog.PersonalBlog.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository <Article, Long>{
    Optional<Article> findByTitle(String article);
//    Optional<Article> existsByTitle(String title);
    Optional<Article> deleteByTitle(String title);



}
