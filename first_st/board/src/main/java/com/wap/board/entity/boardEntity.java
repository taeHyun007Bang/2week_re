package com.wap.board.entity;

import com.wap.board.dto.boardDto;
import com.wap.board.repository.boardRepository;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

//데이터 베이스 에서 테이블을 의미한다
//mysql에서 하지않고 code-first로 하는 이유는 내가 쓰는 언어로 개발할 수 있으며 데이터 베이스에서 수정 사항이 있을때 하나하나 고쳐야 하므로 그때 오류발생이 많아 특히 웹앱개발에선code-frist가 유용하다
@Entity
@Getter
@Setter
@Table(name = "board_table")
public class boardEntity extends aboutTimeEntity {//시간 엔티티를 상속받는중
    //각 DB에서 컬럼을 생성 아이디 작성자 제목 내용 생성시간
    @Id //최소 컬럼
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, nullable = false)//length는 크기 nullable이 꼭 트루여야 한다
    private String boardWriter;

    @Column(length = 100)
    private String boardTitle;

    @Column(length = 800)
    private String boardContents;

    @Column
    private int boardHits;

    //save html에서 작성자가 정보를 작성하면 그 정보를 새로운 매개변수로 받아서 각각 다른 변수에 저장하는 부분 이때 조회수는 디폴트가 0이라서 0으로만 작성
    public static boardEntity toSaveEntity(boardDto boardDTO){
        boardEntity boardEntity = new boardEntity();
        boardEntity.setBoardWriter(boardDTO.getBoardWriter());
        boardEntity.setBoardHits(0); //기본값이 0
        boardEntity.setBoardTitle(boardDTO.getBoardTitle());
        boardEntity.setBoardContents(boardEntity.getBoardContents());
        return boardEntity;
    }
}
