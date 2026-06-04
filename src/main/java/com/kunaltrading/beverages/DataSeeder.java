package com.kunaltrading.beverages;

import com.kunaltrading.beverages.model.Product;
import com.kunaltrading.beverages.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.kunaltrading.beverages.model.User;
import com.kunaltrading.beverages.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Only seed if table is empty
        if (productRepository.count() == 0) {
    // JUICES
    productRepository.save(Product.builder().name("Tropicana Mango 1L").description("Premium mango juice, 12 bottles/case").pricePerUnit(85.00).stockQuantity(500).category(Product.Category.JUICE).build());
    productRepository.save(Product.builder().name("Real Orange Juice 1L").description("Fresh squeezed orange juice, 12 bottles/case").pricePerUnit(90.00).stockQuantity(400).category(Product.Category.JUICE).build());
    productRepository.save(Product.builder().name("Maaza Mango 600ml").description("Mango fruit drink, 24 bottles/case").pricePerUnit(40.00).stockQuantity(800).category(Product.Category.JUICE).build());
    productRepository.save(Product.builder().name("Slice Mango 250ml").description("Mango drink tetra pack, 30 packs/case").pricePerUnit(22.00).stockQuantity(1000).category(Product.Category.JUICE).build());
    productRepository.save(Product.builder().name("Raw Pressery Apple Juice 250ml").description("Cold pressed apple juice, 24 bottles/case").pricePerUnit(65.00).stockQuantity(300).category(Product.Category.JUICE).build());

    // WATER
    productRepository.save(Product.builder().name("Bisleri Mineral Water 1L").description("Purified mineral water, 12 bottles/case").pricePerUnit(20.00).stockQuantity(2000).category(Product.Category.WATER).build());
    productRepository.save(Product.builder().name("Kinley Water 500ml").description("Purified drinking water, 24 bottles/case").pricePerUnit(12.00).stockQuantity(3000).category(Product.Category.WATER).build());
    productRepository.save(Product.builder().name("Himalayan Natural Water 750ml").description("Natural mineral water from Himalayas, 12/case").pricePerUnit(45.00).stockQuantity(600).category(Product.Category.WATER).build());
    productRepository.save(Product.builder().name("Evian Natural Water 500ml").description("Premium French mineral water, 24/case").pricePerUnit(90.00).stockQuantity(200).category(Product.Category.WATER).build());

    // SODAS
    productRepository.save(Product.builder().name("Coca Cola 330ml Can").description("Classic cola, 24 cans/case").pricePerUnit(35.00).stockQuantity(1500).category(Product.Category.SODA).build());
    productRepository.save(Product.builder().name("Pepsi 330ml Can").description("Refreshing cola drink, 24 cans/case").pricePerUnit(33.00).stockQuantity(1200).category(Product.Category.SODA).build());
    productRepository.save(Product.builder().name("Sprite 500ml Bottle").description("Lemon-lime soda, 24 bottles/case").pricePerUnit(38.00).stockQuantity(900).category(Product.Category.SODA).build());
    productRepository.save(Product.builder().name("7UP 250ml Can").description("Refreshing lemon soda, 24 cans/case").pricePerUnit(25.00).stockQuantity(700).category(Product.Category.SODA).build());
    productRepository.save(Product.builder().name("Limca 300ml Bottle").description("Lemon fizzy drink, 24 bottles/case").pricePerUnit(28.00).stockQuantity(600).category(Product.Category.SODA).build());

    // ENERGY DRINKS
    productRepository.save(Product.builder().name("Red Bull 250ml Can").description("Energy drink with caffeine & taurine, 24/case").pricePerUnit(110.00).stockQuantity(400).category(Product.Category.ENERGY_DRINK).build());
    productRepository.save(Product.builder().name("Monster Energy 500ml").description("Monster energy drink, 12 cans/case").pricePerUnit(130.00).stockQuantity(300).category(Product.Category.ENERGY_DRINK).build());
    productRepository.save(Product.builder().name("Sting Energy Drink 250ml").description("Power packed energy drink, 24/case").pricePerUnit(35.00).stockQuantity(800).category(Product.Category.ENERGY_DRINK).build());

    // DAIRY
    productRepository.save(Product.builder().name("Amul Lassi 200ml").description("Sweet mango lassi, 30 pouches/case").pricePerUnit(18.00).stockQuantity(1000).category(Product.Category.DAIRY).build());
    productRepository.save(Product.builder().name("Mother Dairy Flavoured Milk 200ml").description("Chocolate & strawberry, 30 packs/case").pricePerUnit(22.00).stockQuantity(800).category(Product.Category.DAIRY).build());
    productRepository.save(Product.builder().name("Amul Buttermilk 200ml").description("Salted chaas, 30 pouches/case").pricePerUnit(15.00).stockQuantity(1200).category(Product.Category.DAIRY).build());

    System.out.println("✅ " + productRepository.count() + " products seeded!");
}
        // Check by email instead of count — works even if other users exist
if (!userRepository.existsByEmail("admin@beverages.com")) {
    userRepository.save(User.builder()
            .fullName("Admin")
            .email("admin@beverages.com")
            .password(passwordEncoder.encode("admin123"))
            .businessName("Kunal Trading")
            .phone("9999999999")
            .role(User.Role.ADMIN)
            .build());
    System.out.println("✅ Admin user created!");
    System.out.println("   Email: admin@beverages.com");
    System.out.println("   Password: admin123");
}
    }
}