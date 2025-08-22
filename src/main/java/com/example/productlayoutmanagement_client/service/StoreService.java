package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.dto.StorePutDto;
import com.example.productlayoutmanagement_client.model.ParkingLot;
import com.example.productlayoutmanagement_client.model.ParkingLotView;
import com.example.productlayoutmanagement_client.model.SchemeNode;
import com.example.productlayoutmanagement_client.model.Store;
import com.example.productlayoutmanagement_client.repository.StoreRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StoreService {
    private static final StoreService INSTANCE = new StoreService();
    private final StoreRepository storeRepository = StoreRepository.getInstance();

    public static StoreService getInstance() { return INSTANCE; }

    public Store getStore() throws Exception {
        return storeRepository.getStore();
    }

    public void updateParkingLots(List<ParkingLotView> parkingLotViews) throws Exception {
        List<ParkingLot> parkingLots = parkingLotViews.stream()
                .map(parkingLotView -> new ParkingLot(
                        parkingLotView.getRectangle().getX(),
                        parkingLotView.getRectangle().getY()
                ))
                .collect(Collectors.toList());
        storeRepository.updateStore(new StorePutDto(null, parkingLots, null));
    }

    public void updatePathScheme(List<SchemeNode> pathScheme) throws Exception {
        storeRepository.updateStore(new StorePutDto(pathScheme, null, null));
    }

    public void updateCheckingFrequency(Integer checkingFrequency) throws Exception {
        storeRepository.updateStore(new StorePutDto(null, null, checkingFrequency));
    }
}
