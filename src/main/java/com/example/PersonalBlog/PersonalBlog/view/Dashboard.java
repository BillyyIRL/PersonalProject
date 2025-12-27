package com.example.PersonalBlog.PersonalBlog.view;

import com.example.PersonalBlog.PersonalBlog.entity.Article;

import java.util.List;

public class Dashboard {
    private List<Article> article;

    public Dashboard(List<Article> article) {
        this.article = article;
    }

    public List<Article> getArticle() {
        return article;
    }

    public void setArticle(List<Article> article) {
        this.article = article;
    }
}
