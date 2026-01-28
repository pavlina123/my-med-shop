package com.medshop.medical_store;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    public boolean validateOrder(String name, String address, String cardNumber) {

        logger.info("Начат анализ заказа: name='{}', address='{}', card='{}'",
                name, address, cardNumber);

        logger.debug("Проверка корректности имени");

        if (name == null || name.trim().isEmpty() || name.length() < 2) {
            logger.error("Ошибка валидации: имя пустое или слишком короткое");
            return false;
        }

        logger.debug("Проверка адреса доставки");

        if (address == null || address.trim().length() < 10) {
            logger.warn("Некорректный адрес доставки: '{}'", address);
            return false;
        }

        logger.debug("Проверка номера банковской карты");

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            logger.error("Ошибка оплаты: номер карты некорректный");
            return false;
        }

        logger.info("Заказ успешно проверен и передан курьеру Александру");

        return true;
    }
}
