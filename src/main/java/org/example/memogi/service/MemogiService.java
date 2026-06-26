package org.example.memogi.service;

import org.example.memogi.dto.MemogiRequestDto;
import org.example.memogi.dto.MemogiResponseDto;
import org.example.memogi.entity.Memogi;
import org.example.memogi.repository.MemogiRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MemogiService {

    private final MemogiRepository memogiRepository;

    public MemogiService(MemogiRepository memogiRepository) {
        this.memogiRepository = memogiRepository;
    }

    public MemogiResponseDto createMemogi(MemogiRequestDto requestDto) {
        Memogi memogi = new Memogi(requestDto);
        Memogi savedMemogi = memogiRepository.save(memogi);

        return new MemogiResponseDto(savedMemogi);
    }

    public List<MemogiResponseDto> getMemogis() {
        return memogiRepository.findAllByOrderByModifiedAtDesc()
                .stream()
                .map(MemogiResponseDto::new)
                .toList();
    }

    public List<MemogiResponseDto> getMemogisByKeyword(String keyword) {
        return memogiRepository.findAllByContentsContainingOrderByModifiedAtDesc(keyword)
                .stream()
                .map(MemogiResponseDto::new)
                .toList();
    }

    @Transactional
    public Long updateMemogi(Long id, MemogiRequestDto requestDto) {
        Memogi memogi = findMemogi(id);
        memogi.update(requestDto);

        return id;
    }

    public Long deleteMemogi(Long id) {
        Memogi memogi = findMemogi(id);
        memogiRepository.delete(memogi);

        return id;
    }

    private Memogi findMemogi(Long id) {
        return memogiRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("선택한 메모는 존재하지 않습니다.")
        );
    }
}