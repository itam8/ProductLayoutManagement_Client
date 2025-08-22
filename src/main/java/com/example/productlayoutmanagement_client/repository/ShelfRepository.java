package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.ShelfDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ShelfRepository {
    private static final ShelfRepository INSTANCE = new ShelfRepository();

    public static ShelfRepository getInstance() { return INSTANCE; }

    public List<ShelfDto> getShelves() throws Exception {
        return ApiClient.getShelves();
    }

    public void updateShelves(List<ShelfDto> shelves) throws Exception {
        ApiClient.updateShelves(shelves);
    }

    public void removeShelves(List<Long> ids) throws Exception {
        ApiClient.removeShelves(ids);
    }
}
