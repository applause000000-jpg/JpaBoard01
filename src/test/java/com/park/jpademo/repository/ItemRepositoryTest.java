package com.park.jpademo.repository;

import com.park.jpademo.domain.Item;
import com.park.jpademo.domain.ItemSellStatus;
import com.park.jpademo.domain.Member;
import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Log4j2
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;
    @Test
    public  void insertItem(){
        Item item = Item.builder()
                .itemNm("연필")
                .itemDetail("4B")
                .itemSellStatus(ItemSellStatus.판매중)
                .price(1000)
                .stockNumber(10)
                .build();
        itemRepository.save(item);
    }
    @Test
    public void findAll(){
        List<Item> items = itemRepository.findAll();
        for(Item item:items){
            log.info(item.toString());
        }

    }
    @Test
    public void findById(){
        Item item = itemRepository.findById(1L).orElse(null);
        log.info(item);
    }

    @Test
    public void updateMember(){
        Item item = itemRepository.findById(1L).orElse(null);
        item.setPrice(2000);
        itemRepository.save(item);

    }
    @Test
    public void deleteMember(){
        itemRepository.deleteById(2L);
    }
}
