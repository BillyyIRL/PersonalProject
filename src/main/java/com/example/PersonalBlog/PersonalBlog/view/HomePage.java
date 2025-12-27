package com.example.PersonalBlog.PersonalBlog.view;

import com.example.PersonalBlog.PersonalBlog.entity.Article;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class HomePage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    private List<Article> article;


    public HomePage() {}

    public HomePage(Long id, List<Article> article) {
        this.id = id;
        this.article = article;
    }

    public List<Article> getArticle() {
        return article;
    }

    public void setArticle(List<Article> article) {
        this.article = article;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
