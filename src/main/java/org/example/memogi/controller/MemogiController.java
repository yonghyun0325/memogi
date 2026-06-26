package org.example.memogi.controller;

import org.example.memogi.dto.MemogiRequestDto;
import org.example.memogi.dto.MemogiResponseDto;
import org.example.memogi.service.MemogiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MemogiController {

    private final MemogiService memogiService;

    public MemogiController(MemogiService memogiService) {
        this.memogiService = memogiService;
    }

    @PostMapping("/memogis")
    public MemogiResponseDto createMemogi(@RequestBody MemogiRequestDto requestDto) {
        return memogiService.createMemogi(requestDto);
    }

    @GetMapping("/memogis")
    public List<MemogiResponseDto> getMemogis() {
        return memogiService.getMemogis();
    }

    @GetMapping("/memogis/contents")
    public List<MemogiResponseDto> getMemogisByKeyword(@RequestParam String keyword) {
        return memogiService.getMemogisByKeyword(keyword);
    }

    @PutMapping("/memogis/{id}")
    public Long updateMemogi(@PathVariable Long id, @RequestBody MemogiRequestDto requestDto) {
        return memogiService.updateMemogi(id, requestDto);
    }

    @DeleteMapping("/memogis/{id}")
    public Long deleteMemogi(@PathVariable Long id) {
        return memogiService.deleteMemogi(id);
    }
}