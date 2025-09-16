package com.wap.board.controller;

import com.wap.board.dto.boardDto;
import com.wap.board.service.boardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/static")

public class boardController {
    private  final boardService boardServiceive;//boardService
    @GetMapping ("/save")
    public String storageForm(){
      return "save"; // templates의 storage.html을 호출한다는 뜻
    }

    @PostMapping("/save") //method가 post로된걸로 보내져온요청
    public String storage(@ModelAttribute boardDto boardDto){
        //System.out.println("boardDTo" + boardDto); 어떻게 넘어왔는지 확인용 프린트
        boardServiceive.save(boardDto);
        return  "index";
    }
}

