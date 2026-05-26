package com.ss05.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ItemRequest {

    @NotBlank(message = "Tên vật phẩm không được để trống")
    private String name;

}
