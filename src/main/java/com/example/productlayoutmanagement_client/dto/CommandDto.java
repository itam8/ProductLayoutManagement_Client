package com.example.productlayoutmanagement_client.dto;

import com.example.productlayoutmanagement_client.model.Command;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommandDto {
    private Long storeId;
    private String productName;
    private Integer containersCount;
    private Command command;

    public CommandDto(Command command) {
        this.command = command;
    }

    public CommandDto(String productName, Integer containersCount, Command command) {
        this.productName = productName;
        this.containersCount = containersCount;
        this.command = command;
    }
}
