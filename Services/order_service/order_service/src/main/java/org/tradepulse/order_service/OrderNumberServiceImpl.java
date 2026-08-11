package org.tradepulse.order_service;

import org.springframework.stereotype.Service;
import org.tradepulse.order_service.OrderNumberService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class OrderNumberServiceImpl
        implements OrderNumberService {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd");

    @Override
    public String generate() {

        String date = LocalDate.now().format(FORMATTER);

        String random = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();

        return "ORD-" + date + "-" + random;

    }

}
