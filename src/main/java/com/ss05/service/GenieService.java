package com.ss05.service;

import com.ss05.dto.ItemRequest;
import com.ss05.entity.Item;
import com.ss05.entity.WishHistory;
import com.ss05.exeption.GenieException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class GenieService {

    private static int remainWish=3;

    private List<Item> items=new ArrayList<>();

    private List<WishHistory> histories=new ArrayList<>();


    private void useWish(String action){

        if(remainWish<=0){

            histories.add(
                    new WishHistory(
                            action,
                            "REJECTED",
                            LocalDateTime.now()
                    )
            );

            throw new GenieException(
                    "Thần đèn đã hết lượt ước!"
            );
        }

        remainWish--;


        histories.add(
                new WishHistory(
                        action,
                        "SUCCESS",
                        LocalDateTime.now()
                )
        );
    }

    public Item createItem(ItemRequest request){

        useWish("Tạo vật phẩm");

        Item item=new Item(
                (long)(items.size()+1),
                request.getName(),
                "NEW"
        );

        items.add(item);

        return item;
    }


    public Item updateStatus(Long id){

        useWish("Cập nhật trạng thái");

        Item item=items.stream()
                .filter(i->i.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        ()->new RuntimeException(
                                "Không tìm thấy item"
                        )
                );

        item.setStatus("COMPLETED");

        return item;
    }


    public String randomAdvice(){

        useWish("Nhận lời khuyên");

        String[] advice={

                "Hãy học mỗi ngày",
                "Đừng bỏ cuộc",
                "Kiên trì là chìa khóa"

        };

        return advice[
                new Random().nextInt(
                        advice.length
                )
                ];
    }


    public List<WishHistory> getHistory(){

        return histories;

    }

}