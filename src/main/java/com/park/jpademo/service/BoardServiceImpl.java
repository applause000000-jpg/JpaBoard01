package com.park.jpademo.service;

import com.park.jpademo.domain.Board;
import com.park.jpademo.dto.BoardDTO;
import com.park.jpademo.dto.PageRequestDTO;
import com.park.jpademo.dto.PageResponseDTO;
import com.park.jpademo.repository.BoardRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
public class BoardServiceImpl implements BoardService {
    @Autowired
    private BoardRepository boardRepository;
    @Override
    public Long insertBoard(BoardDTO boardDTO) {
        log.info("SERVICE"+boardDTO);
        Board board = dtoToEntity(boardDTO);
        log.info("BOARD"+board);
        Long bno=boardRepository.save(board).getBno();
        log.info("board insert success bno:"+bno);
        return bno;
    }

    @Override
    public List<BoardDTO> findAllBoard() {
        List<Board> boards = boardRepository.findAll();
        List<BoardDTO> dtos = new ArrayList<>();
        for (Board board : boards) {
            dtos.add(entityToDTO(board));
        }
        return dtos;
    }

    @Override
    public BoardDTO findBoardById(Long bno,Integer mode) {
        Board board=boardRepository.findById(bno).orElse(null);
        if (mode == 1) {
            board.updateReadcount();
            boardRepository.save(board);
        }
        BoardDTO dto=entityToDTO(board);
        return dto;
    }

    @Override
    public void updateBoard(BoardDTO boardDTO) {
        Board board=boardRepository.findById(boardDTO.getBno()).orElse(null);
        board.change(boardDTO.getTitle(),boardDTO.getContent());
        boardRepository.save(board);
    }

    @Override
    public void deleteBoard(Long bno) {
        boardRepository.deleteById(bno);
    }

    @Override
    public PageResponseDTO<BoardDTO> getList(PageRequestDTO pageRequestDTO) {
        Pageable pageable=pageRequestDTO.getPageable("bno");
        //Page<Board> result=boardRepository.findAll(pageable);
        //Page<Board> result=boardRepository.findKeyword(pageRequestDTO.getKeyword(),pageable);
        Page<Board> result=boardRepository.searchAll(
                pageRequestDTO.getTypes(),
                pageRequestDTO.getKeyword(),
                pageable);
        List<BoardDTO> dtoList = result.getContent().stream()
                .map(board -> entityToDTO(board))
                .collect(Collectors.toList());
        int total=(int)result.getTotalElements();
        PageResponseDTO<BoardDTO> responseDTO=PageResponseDTO.<BoardDTO>withAll()
                .pageRequestDTO(pageRequestDTO)
                .dtoList(dtoList)
                .total(total)
                .build();
        return responseDTO;
    }
}
