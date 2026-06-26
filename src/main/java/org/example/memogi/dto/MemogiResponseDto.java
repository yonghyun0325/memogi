package org.example.memogi.dto;

import lombok.Getter;
import org.example.memogi.entity.Memogi;

import java.time.LocalDateTime;

@Getter
public class MemogiResponseDto {

    private Long id;
    private String username;
    private String contents;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    public MemogiResponseDto(Memogi memogi) {
        this.id = memogi.getId();
        this.username = memogi.getUsername();
        this.contents = memogi.getContents();
        this.createdAt = memogi.getCreatedAt();
        this.modifiedAt = memogi.getModifiedAt();
    }
}