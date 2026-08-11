package org.tradepulse.shop_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.shop_service.DocumentType;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopDocument;

import java.util.List;

@Repository
public interface ShopDocumentRepository
        extends JpaRepository<ShopDocument, Long> {

    List<ShopDocument> findByShop(Shop shop);

    List<ShopDocument> findByDocumentType(DocumentType documentType);

    List<ShopDocument> findByShopAndDocumentType(
            Shop shop,
            DocumentType documentType
    );

}
