package com.jusfy;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.UUID;

/**
 * Hello world!
 */
public class Main {
    public static void main(String[] args) {
        Product laptop = new Product(UUID.randomUUID(), "Laptop", new BigDecimal("7999.90"));

        Product phone = new Product(UUID.randomUUID(), "iPhone 17", new BigDecimal("9999.90"));

        Product mouse  = new Product(UUID.randomUUID(), "Mouse Logitech", new BigDecimal("259.90"));

        Product keyboard = new Product(UUID.randomUUID(), "Teclado Logitech", new BigDecimal("599.9"));

        Product ebook = new Product(UUID.randomUUID(), "Ebook Logitech", BigDecimal.ZERO);

        showFormattedProduct(laptop);

        showFormattedProduct(phone);

        showFormattedProduct(mouse);

        showFormattedProduct(keyboard);

        showFormattedProduct(ebook);
    }

    public static String classifyByPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }

        return switch (price) {
            case BigDecimal p when p.compareTo(BigDecimal.ZERO) == 0 -> "Gratuito";
            case BigDecimal p when p.compareTo(new BigDecimal("350")) < 0 -> "Barato";
            case BigDecimal p when p.compareTo(new BigDecimal("650")) < 0 -> "Padrão";
            case BigDecimal p when p.compareTo(new BigDecimal("1500")) < 0 -> "Caro";
            default -> "Luxo";
        };
    }

    public static void showFormattedProduct(Product product) {
        String category = classifyByPrice(product.price());

        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

        String formattedPrice = numberFormat.format(product.price());

        String json = """
                {
                    "id": %s,
                    "name": %s,
                    "price": %s,
                    "category": %s,
                    "formattedPrice": %s,
                }
                """.formatted(product.id(), product.name(), product.price(), category, formattedPrice);

        System.out.println(json);
    }
}
