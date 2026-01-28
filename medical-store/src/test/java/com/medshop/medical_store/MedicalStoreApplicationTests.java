package com.medshop.medical_store;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MedicalStoreApplicationTests {

    @Autowired
    private OrderService orderService;

    @Test
    void test1_SuccessfulOrder() {
        System.out.println("\nТЕСТ 1: Идеальные данные");
        assertTrue(orderService.validateOrder("Алексей Петров", "г. Москва, ул. Ленина, д. 1", "1111222233334444"));
    }

    @Test
    void test2_CardTooShort() {
        System.out.println("\nТЕСТ 2: Карта слишком короткая (15 цифр)");
        assertFalse(orderService.validateOrder("Иван Иванов", "г. Самара, ул. Мира, д. 50", "123456781234567"));
    }

    @Test
    void test3_CardWithLetters() {
        System.out.println("\nТЕСТ 3: Буквы в номере карты");
        assertFalse(orderService.validateOrder("Иван Иванов", "г. Самара, ул. Мира, д. 50", "12345678ABCD5678"));
    }

    @Test
    void test4_NameIsNull() {
        System.out.println("\nТЕСТ 4: Имя не введено (null)");
        assertFalse(orderService.validateOrder(null, "г. Москва, ул. Новая, д. 1", "1111222233334444"));
    }

    @Test
    void test5_AddressTooShort() {
        System.out.println("\nТЕСТ 5: Слишком короткий адрес");
        assertFalse(orderService.validateOrder("Сергей", "Дом 1", "1111222233334444"));
    }

    @Test
    void test6_CardWithSpaces() {
        System.out.println("\nТЕСТ 6: Карта с пробелами (должна быть отклонена)");
        assertFalse(orderService.validateOrder("Анна", "г. Казань, ул. Баумана, 10", "1111 2222 3333 4444"));
    }

    @Test
    void test7_EmptyName() {
        System.out.println("\nТЕСТ 7: Пустое имя (строка с пробелом)");
        assertFalse(orderService.validateOrder(" ", "г. Самара, ул. Мира, д. 50", "1111222233334444"));
    }

    @Test
    void test8_ExtremeLongCard() {
        System.out.println("\nТЕСТ 8: Слишком длинная карта (17 цифр)");
        assertFalse(orderService.validateOrder("Олег", "г. Сочи, ул. Виноградная, 5", "11112222333344445"));
    }

    @Test
    void test9_SuccessfulOrderMaxData() {
        System.out.println("\nТЕСТ 9: Длинные корректные данные");
        assertTrue(orderService.validateOrder("Константин Константинопольский", "Московская область, г. Люберцы, ул. Космонавтов, д. 100, кв. 500", "9999888877776666"));
    }

    @Test
    void test10_AllFieldsEmpty() {
        System.out.println("\nТЕСТ 10: Все поля пустые");
        assertFalse(orderService.validateOrder("", "", ""));
    }
}