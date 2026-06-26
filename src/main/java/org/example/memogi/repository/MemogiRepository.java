package org.example.memogi.repository;

import org.example.memogi.entity.Memogi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemogiRepository extends JpaRepository<Memogi, Long> {

    // 수정일 기준 최신순 조회
    List<Memogi> findAllByOrderByModifiedAtDesc();

    // username으로 조회
    List<Memogi> findAllByUsername(String username);

    // contents에 keyword가 포함된 메모 조회
    List<Memogi> findAllByContentsContainingOrderByModifiedAtDesc(String keyword);
}
