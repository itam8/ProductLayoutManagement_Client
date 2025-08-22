package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.ShelfDto;
import com.example.productlayoutmanagement_client.dto.StorePutDto;
import com.example.productlayoutmanagement_client.model.ParkingLot;
import com.example.productlayoutmanagement_client.model.SchemeNode;
import com.example.productlayoutmanagement_client.model.Store;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StoreRepository {
    private static final StoreRepository INSTANCE = new StoreRepository();

    public static StoreRepository getInstance() { return INSTANCE; }

    public Store getStore() throws Exception {
        return ApiClient.getStore();
    }

    public void updateStore(StorePutDto storePutDto) throws Exception {
        ApiClient.updateStore(storePutDto);
    }
}
