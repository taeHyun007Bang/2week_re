package com.wap.board.service;

import com.wap.board.dto.boardDto;
import com.wap.board.entity.boardEntity;
import com.wap.board.repository.boardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class boardService {
    private final boardRepository boardRepository;
    public void save(boardDto boardDto) {
        boardEntity boardEntity = com.wap.board.entity.boardEntity.toSaveEntity(boardDto);
        boardRepository.save(boardEntity);
    }
}
