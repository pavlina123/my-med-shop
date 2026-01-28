package com.medshop.medical_store;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    public boolean validateOrder(String name, String address, String cardNumber) {

        // Маскируем номер карты: оставляем только последние 4 цифры
        String maskedCard = (cardNumber != null && cardNumber.length() >= 4)
                ? "**** **** **** " + cardNumber.substring(cardNumber.length() - 4)
                : "INVALID_CARD";

        logger.info("Начат анализ заказа: покупатель='{}', адрес='{}', карта='{}'",
                name, address, maskedCard);

        logger.debug("Шаг 1: Проверка имени пользователя");
        if (name == null || name.trim().isEmpty() || name.length() < 2) {
            logger.error("Ошибка валидации: имя '{}' пустое или слишком короткое", name);
            return false;
        }

        logger.debug("Шаг 2: Проверка адреса доставки");
        if (address == null || address.trim().length() < 10) {
            logger.warn("Внимание: указан подозрительный адрес: '{}'", address);
            return false;
        }

        logger.debug("Шаг 3: Проверка платежных данных");
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            logger.error("Критическая ошибка оплаты: формат карты {} неверный", maskedCard);
            return false;
        }

        logger.info("Проверка завершена успешно. Заказ передан в службу доставки.");
        return true;
    }
}