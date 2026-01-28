package com.medshop.medical_store;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ShopController {

    @GetMapping("/")
    public String getShop(Model model) {
        List<Product> items = new ArrayList<>();

        // --- КАТЕГОРИЯ: ЛЕКАРСТВА И ВИТАМИНЫ ---
        items.add(new Product("Аспирин Ультра", 250.0, "https://cdn-icons-png.flaticon.com/512/2966/2966426.png", "Быстрое облегчение головной боли и снижение температуры."));
        items.add(new Product("Витаминный комплекс", 1200.0, "https://cdn-icons-png.flaticon.com/512/3011/3011241.png", "Ежедневная поддержка иммунитета и заряд энергии на весь день."));
        items.add(new Product("Омега-3 Forte", 950.0, "https://cdn-icons-png.flaticon.com/512/2721/2721115.png", "Здоровье сердца, сосудов и поддержка работы мозга."));
        items.add(new Product("Парацетамол", 80.0, "https://cdn-icons-png.flaticon.com/512/822/822143.png", "Классическое жаропонижающее и болеутоляющее средство."));
        items.add(new Product("Магний B6", 600.0, "https://cdn-icons-png.flaticon.com/512/3022/3022513.png", "Спокойствие нервной системы и крепкий сон."));
        items.add(new Product("Сироп от кашля", 350.0, "https://cdn-icons-png.flaticon.com/512/1047/1047648.png", "Смягчает горло и облегчает сухой и влажный кашель."));
        items.add(new Product("Ибупрофен", 120.0, "https://cdn-icons-png.flaticon.com/512/822/822108.png", "Мощное противовоспалительное средство при любых болях."));
        items.add(new Product("Витамин D3", 450.0, "https://cdn-icons-png.flaticon.com/512/2903/2903330.png", "Необходим для укрепления костей и защиты от вирусов."));
        items.add(new Product("Леденцы для горла", 200.0, "https://cdn-icons-png.flaticon.com/512/2553/2553642.png", "Мгновенное антисептическое действие и снятие боли в горле."));
        items.add(new Product("Пробиотики", 850.0, "https://cdn-icons-png.flaticon.com/512/2966/2966487.png", "Восстановление микрофлоры и комфортное пищеварение."));

        // --- КАТЕГОРИЯ: МЕДИЦИНСКАЯ ТЕХНИКА ---
        items.add(new Product("Электронный тонометр", 3500.0, "https://cdn-icons-png.flaticon.com/512/3063/3063176.png", "Автоматический прибор для точного контроля давления дома."));
        items.add(new Product("Пульсоксиметр", 1800.0, "https://cdn-icons-png.flaticon.com/512/3138/3138240.png", "Быстрое измерение уровня кислорода в крови и пульса."));
        items.add(new Product("Глюкометр", 2900.0, "https://cdn-icons-png.flaticon.com/512/2921/2921193.png", "Удобная система мониторинга сахара в крови с быстрыми тест-полосками."));
        items.add(new Product("Инфракрасный термометр", 2100.0, "https://cdn-icons-png.flaticon.com/512/3063/3063185.png", "Бесконтактное измерение температуры за 1 секунду."));
        items.add(new Product("Ингалятор (Небулайзер)", 4200.0, "https://cdn-icons-png.flaticon.com/512/2966/2966327.png", "Профессиональное лечение дыхательных путей для всей семьи."));
        items.add(new Product("Электрогрелка", 1500.0, "https://cdn-icons-png.flaticon.com/512/2966/2966348.png", "Безопасное и комфортное тепло для снятия мышечного напряжения."));
        items.add(new Product("Массажер для шеи", 3800.0, "https://cdn-icons-png.flaticon.com/512/1047/1047610.png", "Роликовый массаж для снятия усталости после рабочего дня."));
        items.add(new Product("Слуховой аппарат", 5500.0, "https://cdn-icons-png.flaticon.com/512/3063/3063116.png", "Компактный усилитель звука с чистым цифровым сигналом."));
        items.add(new Product("Умные весы", 2200.0, "https://cdn-icons-png.flaticon.com/512/2966/2966473.png", "Анализ состава тела: жир, мышцы, вода и индекс массы."));
        items.add(new Product("Кварцевая лампа", 3100.0, "https://cdn-icons-png.flaticon.com/512/3063/3063130.png", "Обеззараживание помещений и борьба с аллергенами."));

        // --- КАТЕГОРИЯ: ПЕРЕВЯЗОЧНЫЕ И СРЕДСТВА ЗАЩИТЫ ---
        items.add(new Product("Набор масок (50 шт)", 450.0, "https://cdn-icons-png.flaticon.com/512/2760/2760147.png", "Трехслойные гипоаллергенные маски с надежным фиксатором."));
        items.add(new Product("Антисептик гель", 300.0, "https://cdn-icons-png.flaticon.com/512/2913/2913536.png", "Убивает 99% бактерий и не сушит кожу рук."));
        items.add(new Product("Пластырь водостойкий", 150.0, "https://cdn-icons-png.flaticon.com/512/1039/1039327.png", "Набор из 20 пластырей разного размера, не отклеиваются в воде."));
        items.add(new Product("Бинт стерильный", 60.0, "https://cdn-icons-png.flaticon.com/512/1047/1047625.png", "Широкий марлевый бинт для перевязок и фиксации."));
        items.add(new Product("Перчатки нитриловые", 550.0, "https://cdn-icons-png.flaticon.com/512/2966/2966336.png", "Прочные и эластичные, размер М, 100 штук в упаковке."));
        items.add(new Product("Ватные диски", 120.0, "https://cdn-icons-png.flaticon.com/512/3022/3022530.png", "100% натуральный хлопок для мягкого ухода за кожей."));
        items.add(new Product("Шприцы (10 шт)", 180.0, "https://cdn-icons-png.flaticon.com/512/1047/1047643.png", "Стерильные трехкомпонентные шприцы с тонкой иглой."));
        items.add(new Product("Марлевые салфетки", 90.0, "https://cdn-icons-png.flaticon.com/512/3022/3022552.png", "Стерильные двухслойные салфетки для обработки ран."));
        items.add(new Product("Эластичный бинт", 240.0, "https://cdn-icons-png.flaticon.com/512/3022/3022518.png", "Отличная фиксация суставов при растяжениях и травмах."));
        items.add(new Product("Перекись водорода", 45.0, "https://cdn-icons-png.flaticon.com/512/3022/3022543.png", "Незаменимое средство для быстрой дезинфекции мелких ран."));

        // --- КАТЕГОРИЯ: ГИГИЕНА И УХОД ---
        items.add(new Product("Тоник для лица", 700.0, "https://cdn-icons-png.flaticon.com/512/3022/3022564.png", "Успокаивает чувствительную кожу и восстанавливает PH-баланс."));
        items.add(new Product("Зубная паста (лечебная)", 400.0, "https://cdn-icons-png.flaticon.com/512/2966/2966374.png", "Укрепляет десны и защищает от кариеса 24 часа."));
        items.add(new Product("Шампунь без сульфатов", 850.0, "https://cdn-icons-png.flaticon.com/512/3022/3022582.png", "Бережное очищение волос и кожи головы на натуральных маслах."));
        items.add(new Product("Крем для рук", 250.0, "https://cdn-icons-png.flaticon.com/512/3022/3022591.png", "Питательный крем с экстрактом ромашки для сухой кожи."));
        items.add(new Product("Влажные салфетки", 100.0, "https://cdn-icons-png.flaticon.com/512/3022/3022597.png", "С экстрактом алоэ, идеально подходят для детей."));
        items.add(new Product("Термальная вода", 550.0, "https://cdn-icons-png.flaticon.com/512/3022/3022610.png", "Мгновенное освежение и увлажнение кожи в любую погоду."));
        items.add(new Product("Солнцезащитный крем", 900.0, "https://cdn-icons-png.flaticon.com/512/3022/3022625.png", "Максимальная защита SPF 50+ от опасного влияния ультрафиолета."));
        items.add(new Product("Бальзам для губ", 180.0, "https://cdn-icons-png.flaticon.com/512/3022/3022638.png", "Защита от обветривания и глубокое увлажнение."));
        items.add(new Product("Детское мыло", 130.0, "https://cdn-icons-png.flaticon.com/512/3022/3022652.png", "Мягкая формула без слез, гипоаллергенно 0+."));
        items.add(new Product("Эфирное масло мяты", 320.0, "https://cdn-icons-png.flaticon.com/512/3022/3022668.png", "Для ароматерапии, помогает снять головную боль и расслабиться."));

        model.addAttribute("items", items);
        return "index";
    }
}