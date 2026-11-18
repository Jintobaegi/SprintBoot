package me.scpark.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.scpark.domain.Article;
import me.scpark.dto.AddArticleRequest;
import me.scpark.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
 //   @Autowired
    private final BlogRepository blogRepository;

    public Article save(AddArticleRequest dto){
        return blogRepository.save(dto.toEntity());
    }

    public List<Article> getAll(){

        return blogRepository.findAll();
    }

    public Article getById(Long id){return blogRepository.findById(id).get();}

    public void deleteArticle(Long id){
        blogRepository.deleteById(id);
    }
    @Transactional
    public Article updateArticle(Long id, UpdateArticleRequest req){
        Article article = blogRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("그런 블로그 글은 존재하기 않음{" ));
        article.update(req.getTitle().req.getContent());
        //blogRepository.save(article);
        return article;

    }
}
