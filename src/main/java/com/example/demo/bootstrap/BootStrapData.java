package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

       /* Part E Requirement: Only seed if lists are empty */
        if (partRepository.count() == 0 && productRepository.count() == 0) {

            // --- SEED AND VERIFY PARTS ---

            OutsourcedPart ropePack = new OutsourcedPart();
            ropePack.setCompanyName("Global Feline Supplies");
            ropePack.setName("Sisal Rope Pole 4-Pack");
            ropePack.setInv(20);
            ropePack.setMinInv(1);
            ropePack.setMaxInv(100);
            ropePack.setPrice(60.0);
            ropePack.setId(100L);
            outsourcedPartRepository.save(ropePack);

            // Verification step to ensure the part was saved and can be retrieved
            OutsourcedPart theRopePack = null;
            List<OutsourcedPart> oParts1 = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart p : oParts1) {
                if (p.getName().equals("Sisal Rope Pole 4-Pack")) theRopePack = p;
            }
            if (theRopePack != null) System.out.println(theRopePack.getCompanyName());

            OutsourcedPart hardwarePack = new OutsourcedPart();
            hardwarePack.setCompanyName("Home & Pet Hardware");
            hardwarePack.setName("Bulk Hardware Kit");
            hardwarePack.setInv(50);
            hardwarePack.setMinInv(1);
            hardwarePack.setMaxInv(100);
            hardwarePack.setPrice(25.0);
            hardwarePack.setId(101L);
            outsourcedPartRepository.save(hardwarePack);

            OutsourcedPart theHardwarePack = null;
            List<OutsourcedPart> oParts2 = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart p : oParts2) {
                if (p.getName().equals("Bulk Hardware Kit")) theHardwarePack = p;
            }
            if (theHardwarePack != null) System.out.println(theHardwarePack.getCompanyName());

            OutsourcedPart toy = new OutsourcedPart();
            toy.setCompanyName("Interactive Cat Toys Inc.");
            toy.setName("Hanging Feather Toy");
            toy.setInv(10);
            toy.setMinInv(1);
            toy.setMaxInv(100);
            toy.setPrice(5.0);
            toy.setId(102L);
            outsourcedPartRepository.save(toy);

            OutsourcedPart theToyPart = null;
            List<OutsourcedPart> oParts3 = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart p : oParts3) {
                if (p.getName().equals("Hanging Feather Toy")) theToyPart = p;
            }
            if (theToyPart != null) System.out.println(theToyPart.getCompanyName());

            InhousePart platform = new InhousePart();
            platform.setName("Carpeted Platform");
            platform.setInv(60);
            platform.setMinInv(1);
            platform.setMaxInv(100);
            platform.setPrice(12.5);
            platform.setId(103L);
            platform.setPartId(501);
            // Re-assigning to the saved instance ensures it is managed by Hibernate
            platform = partRepository.save(platform);

            InhousePart base = new InhousePart();
            base.setName("Wooden Base");
            base.setInv(80);
            base.setMinInv(1);
            base.setMaxInv(100);
            base.setPrice(25.0);
            base.setId(104L);
            base.setPartId(502);
            // Re-assigning to the saved instance ensures it is managed by Hibernate
            base = partRepository.save(base);

            // --- SEED PRODUCTS ---
            Product tower = new Product("The Midnight Explorer Tower", 145.0, 5);
            tower.setId(201L);
            Product suite = new Product("The Cozy Corner Suite", 85.0, 10);
            suite.setId(202L);
            Product perch = new Product("The Window Sun-Bather Perch", 45.0, 15);
            perch.setId(203L);
            Product skyscraper = new Product("The Deluxe Sky-Scraper", 220.0, 3);
            skyscraper.setId(204L);
            Product pro = new Product("The Scratching Post Pro", 35.0, 25);
            pro.setId(205L);

            // --- FULLY FUNCTIONAL ASSOCIATIONS ---

            // Tower: Uses all 5 parts
            Set<Part> towerParts = new HashSet<>();
            if (theRopePack != null) towerParts.add(theRopePack);
            if (theHardwarePack != null) towerParts.add(theHardwarePack);
            if (theToyPart != null) towerParts.add(theToyPart);
            towerParts.add(platform);
            towerParts.add(base);
            tower.setParts(towerParts);

            // Suite: Uses hardware, platform, base
            Set<Part> suiteParts = new HashSet<>();
            if (theHardwarePack != null) suiteParts.add(theHardwarePack);
            suiteParts.add(platform);
            suiteParts.add(base);
            suite.setParts(suiteParts);

            // Perch: Uses hardware, platform
            Set<Part> perchParts = new HashSet<>();
            if (theHardwarePack != null) perchParts.add(theHardwarePack);
            perchParts.add(platform);
            perch.setParts(perchParts);

            // Skyscraper: Uses rope, hardware, platform, base
            Set<Part> skyParts = new HashSet<>();
            if (theRopePack != null) skyParts.add(theRopePack);
            if (theHardwarePack != null) skyParts.add(theHardwarePack);
            skyParts.add(platform);
            skyParts.add(base);
            skyscraper.setParts(skyParts);

            // Pro: Uses rope, hardware, base
            Set<Part> proParts = new HashSet<>();
            if (theRopePack != null) proParts.add(theRopePack);
            if (theHardwarePack != null) proParts.add(theHardwarePack);
            proParts.add(base);
            pro.setParts(proParts);

            // --- FINAL SAVE ---
            productRepository.save(tower);
            productRepository.save(suite);
            productRepository.save(perch);
            productRepository.save(skyscraper);
            productRepository.save(pro);
        }

        // --- FINAL TEMPLATE LOOP ---
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
