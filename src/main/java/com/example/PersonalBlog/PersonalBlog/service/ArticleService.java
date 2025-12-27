package com.example.PersonalBlog.PersonalBlog.service;

import com.example.PersonalBlog.PersonalBlog.entity.Article;
import com.example.PersonalBlog.PersonalBlog.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ArticleService {

    private Article article;
    private ArticleRepository articleRepository;

    @Autowired
    public ArticleService(Article article, ArticleRepository articleRepository) {
        this.article = article;
        this.articleRepository = articleRepository;
    }

    //create Article.
    public Article createArticle(Article article){
        Article newArticle = new Article();

        newArticle.setId(article.getId());
        newArticle.setContent(article.getContent());
        newArticle.setDateOfPublication(article.getDateOfPublication());
        newArticle.setTitle(article.getTitle().toUpperCase());

        return articleRepository.save(newArticle);
    }

    //delete Article by id
    public void deleteArticle(Long id){
        if(articleRepository.existsById(id)){
            articleRepository.deleteById(id);
        }
        throw new RuntimeException("Article does not exist!");
    }

    //delete Article by title
    public void deleteArticle(String title) {
        articleRepository.findByTitle(title)
                .ifPresentOrElse(
                        article -> articleRepository.deleteByTitle(title),
                        () -> { throw new RuntimeException("Article does not exist!"); }
                );
    }


    //Allows us to find and edit the article from the db by using the title.
    public Article editArticle(String title) {
        // Check if article with this title exists in the database
        Optional<Article> articleOptional = articleRepository.findByTitle(title);

        if (articleOptional.isPresent()) {
            // Article found - get the existing article
            Article existingArticle = articleOptional.get();

            // Return the article so you can access its content
            return existingArticle;
        } else {
            // Article not found - throw exception
            throw new RuntimeException("Article with title '" + title + "' not found in database");
        }
    }


    //Allows us to find and edit the article from the db by using the id.
    public Article editArticle(Long id) {
        // Check if article with this title exists in the database
        Optional<Article> articleOptional = articleRepository.findById(id);

        if (articleOptional.isPresent()) {
            // Article found - get the existing article
            Article existingArticle = articleOptional.get();

            // Return the article so you can access its content
            return existingArticle;
        } else {
            // Article not found - throw exception
            throw new RuntimeException("Article with title '" + id + "' not found in database");
        }
    }
}
