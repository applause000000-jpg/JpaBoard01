package com.park.jpademo.controller;


import com.park.jpademo.domain.Board;
import com.park.jpademo.dto.BoardDTO;
import com.park.jpademo.dto.PageRequestDTO;
import com.park.jpademo.dto.PageResponseDTO;
import com.park.jpademo.service.BoardService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Log4j2
@RequestMapping("/board")
public class BoardController {
    @Autowired
    BoardService boardService;

    @GetMapping("register")
    public void registerGet(){
        log.info("registerGet");
    }
    @PostMapping("register")
    public String registerPost(BoardDTO boardDTO){
        log.info("registerPost"+boardDTO);
        Long bno = boardService.insertBoard(boardDTO);
        log.info("board insert success bno:"+bno);
        return "redirect:/board/list";
    }

    @GetMapping("list")
    public  void list(PageRequestDTO pageRequestDTO,Model model){
        PageResponseDTO<BoardDTO> responseDTO=boardService.getList(pageRequestDTO);
        model.addAttribute("responseDTO",responseDTO);
        model.addAttribute("pageRequestDTO",pageRequestDTO);
    }

    //@GetMapping("list")
    public void list(Model model){
        log.info("list");
        model.addAttribute("boards",boardService.findAllBoard());
    }
    @GetMapping({"read","modify"})
    public void readBoard(Long bno,Integer mode,PageRequestDTO pageRequestDTO, Model model){
        log.info("readBoard");
        model.addAttribute("pageRequestDTO",pageRequestDTO);
        model.addAttribute("dto", boardService.findBoardById(bno,mode));
    }
    @GetMapping("delete")
    public String removeBoard(Long bno){
        log.info("removeBoard");
        boardService.deleteBoard(bno);
        return "redirect:/board/list";

    }

    @PostMapping("modify")
    public String modifyBoard(BoardDTO boardDTO, RedirectAttributes redirectAttributes){
        boardService.updateBoard(boardDTO);
        redirectAttributes.addAttribute("bno",boardDTO.getBno());
        redirectAttributes.addAttribute("mode",1);
        return "redirect:/board/read";
    }

}
