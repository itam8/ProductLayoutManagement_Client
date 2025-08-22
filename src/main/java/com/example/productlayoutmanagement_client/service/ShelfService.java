package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.dto.ShelfDto;
import com.example.productlayoutmanagement_client.model.ShelfView;
import com.example.productlayoutmanagement_client.repository.ShelfRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ShelfService {
    private static final ShelfService INSTANCE = new ShelfService();
    private final ShelfRepository shelfRepository = ShelfRepository.getInstance();

    public static ShelfService getInstance() { return INSTANCE; }

    public List<ShelfView> getShelfViews() throws Exception {
        return shelfRepository.getShelves()
                .stream()
                .map(shelf -> new ShelfView(
                        shelf.getId(),
                        shelf.getX(),
                        shelf.getY(),
                        shelf.getLength(),
                        shelf.getWidth(),
                        shelf.getType(),
                        shelf.getProductName()
                ))
                .collect(Collectors.toList());
    }

    public void updateShelves(List<ShelfView> shelfViews) throws Exception {
        List<ShelfDto> shelfDtos = shelfViews.stream()
                .map(shelf -> new ShelfDto(
                        shelf.getId(),
                        shelf.getRectangle().getX(),
                        shelf.getRectangle().getY(),
                        shelf.getRectangle().getHeight(),
                        shelf.getRectangle().getWidth(),
                        shelf.getType(),
                        shelf.getProductName()
                ))
                .collect(Collectors.toList());
        shelfRepository.updateShelves(shelfDtos);
    }

    public void removeShelves(List<ShelfView> shelfViews) throws Exception {
        List<Long> ids = shelfViews.stream().map(ShelfView::getId).collect(Collectors.toList());
        shelfRepository.removeShelves(ids);
    }
}
