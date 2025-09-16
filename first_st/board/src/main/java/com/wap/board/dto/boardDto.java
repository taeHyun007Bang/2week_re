package com.wap.board.dto;
//해당 패키지는 데이터를 한번에 담아서 전송해주는 패키지

import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor // 기본생성자 자바에서 클래스 밑에 생성자를 아무것도 쓰지 않았을때 생기는것
@AllArgsConstructor // 어떠한 필드든지 매겨변수로 하는 생성자
public class boardDto {
  private Long id;
  private String boardWriter; //게시글 작성자
  private String boardTitle; //게시글 제목
  private String boardContents; //게시글 메인 내용
  private LocalDateTime boardCreateTime; //글이 생성된 간
  private int boardHits; //조회수
  //카테고리도 넘기는 변수도 있어야함 추후에 배우고 생성 변수를 String으로 줘야하는지 잘 모름
}
