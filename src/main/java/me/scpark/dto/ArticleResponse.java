package me.scpark.dto;

import lombok.Getter;

@Getter
public class ArticleResponse {
    private String title;
    private String content;

    public ArticleResponse(Aricle entity) {
        this.title = entity.getTitle();
        this.content = entity.getContent();
    }
}
