package ru.riskov.contacts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneDirectory {
    private Map<String, String> contacts; // ключ имя значение телефон

    public PhoneDirectory() {
        this.contacts = new HashMap<>(); // имя уникальное значение
    }
    // Если имя уже есть — старый телефон заменяется и возвращается.
    // Если имени не было — возвращается null.
    public String addContact(String phone, String name) {
        return contacts.put(name, phone); // Если добавляемое имя уже есть в списке, то имеющийся телефон заменяется на новый, и затем старый телефон возвращается из метода
    }

    // Удаляет всю пару и возвращает удаленный телефон
    public String removeContact(String name) {
        return contacts.remove(name);
    }

    // Получение телефона по имени
    public String getPhone(String name) {
        return contacts.get(name);
    }

    // Есть ли конкретный телефон (ищем по значениям)
    public boolean containsPhone(String phone) {
        return contacts.containsValue(phone); // проверяет есть ли телефон
    }

    // Есть ли конкретное имя (ищем по ключам)
    public boolean containsName(String name) {
        return contacts.containsKey(name); // проверяет есть ли имя
    }

    // Текущее количество контактов
    public int size() {
        return contacts.size();
    }

    // Все пары в виде строк "телефон - имя"
    public String[] getAllPairs() {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, String> entry : contacts.entrySet()) { // Внутри Entry хранятся два элемента: Key (имя) и Value (телефон).
            result.add(entry.getValue() + " - " + entry.getKey());
        }
        return result.toArray(new String[0]);
    }

    // Все телефоны
    public String[] getAllPhones() {
        List<String> result = new ArrayList<>();
        for (String phone : contacts.values()) {
            result.add(phone);
        }
        return result.toArray(new String[0]);
    }

    // Все имена
    public String[] getAllNames() {
        List<String> result = new ArrayList<>();
        for (String name : contacts.keySet()) {
            result.add(name);
        }
        return result.toArray(new String[0]);
    }

    // по части названия
    public String[] getNamesStartingWith(String prefix) {
        List<String> result = new ArrayList<>();
        for (String name : contacts.keySet()) {
            if (name.startsWith(prefix)) {
                result.add(name);
            }
        }
        return result.toArray(new String[0]);
    }

    @Override
    public String toString() {
        if (contacts.isEmpty()) {
            return "Справочник пуст";
        }
        String result = "Справочник:\n";
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            result += entry.getValue() + " - " + entry.getKey() + "\n";
        }
        return result.trim();
    }
}