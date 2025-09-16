package com.wap.board.repository;

import com.wap.board.entity.boardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface boardRepository extends JpaRepository<boardEntity, Long> {//보드 엔티티를 상속받음
}
