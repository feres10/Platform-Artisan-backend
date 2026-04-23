package com.example.config;

import com.example.entity.*;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.logging.Logger;
import java.util.logging.Level;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = Logger.getLogger(DataInitializer.class.getName());

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private SousCategorieRepository sousCategorieRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private ArtisanRepository artisanRepository;

    @Autowired
    private ClientRepository clientRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {
        // Initialize admins first (always check if they exist)
        if (adminRepository.count() == 0) {
            initializeAdmins();
        }

        // Initialize other data only if categories don't exist
        if (categorieRepository.count() > 0) {
            return; // Data already initialized
        }

        initializeCategories();
        initializeArtisans();
        initializeClients();
    }

    private void initializeCategories() {
        // Plomberie
        Categorie plomberie = new Categorie();
        plomberie.setNom("Plomberie");
        plomberie.setDescription("Services de plomberie et tuyauterie");
        Categorie savedPlomberie = categorieRepository.save(plomberie);

        SousCategorie reparation = new SousCategorie();
        reparation.setNom("Réparation");
        reparation.setDescription("Services de réparation de plomberie");
        reparation.setCategorie(savedPlomberie);
        SousCategorie savedReparation = sousCategorieRepository.save(reparation);

        createServices(savedReparation, new String[]{
            "Réparation de fuite", "Détartrage", "Remplacement de robinetterie"
        }, new Double[]{50.0, 75.0, 120.0});

        // Électricité
        Categorie electricite = new Categorie();
        electricite.setNom("Électricité");
        electricite.setDescription("Services d'électricité et installation");
        Categorie savedElectricite = categorieRepository.save(electricite);

        SousCategorie installation = new SousCategorie();
        installation.setNom("Installation");
        installation.setDescription("Installation électrique");
        installation.setCategorie(savedElectricite);
        SousCategorie savedInstallation = sousCategorieRepository.save(installation);

        createServices(savedInstallation, new String[]{
            "Installation prises", "Installation luminaires", "Mise aux normes"
        }, new Double[]{80.0, 100.0, 250.0});

        // Menuiserie
        Categorie menuiserie = new Categorie();
        menuiserie.setNom("Menuiserie");
        menuiserie.setDescription("Services de menuiserie et charpente");
        Categorie savedMenuiserie = categorieRepository.save(menuiserie);

        SousCategorie portes = new SousCategorie();
        portes.setNom("Portes");
        portes.setDescription("Installation et réparation de portes");
        portes.setCategorie(savedMenuiserie);
        SousCategorie savedPortes = sousCategorieRepository.save(portes);

        createServices(savedPortes, new String[]{
            "Installation porte", "Réparation serrure", "Changement joint porte"
        }, new Double[]{150.0, 75.0, 50.0});

        // Maçonnerie
        Categorie maçonnerie = new Categorie();
        maçonnerie.setNom("Maçonnerie");
        maçonnerie.setDescription("Services de maçonnerie et bâtiment");
        Categorie savedMaçonnerie = categorieRepository.save(maçonnerie);

        SousCategorie murs = new SousCategorie();
        murs.setNom("Murs");
        murs.setDescription("Travaux sur les murs");
        murs.setCategorie(savedMaçonnerie);
        SousCategorie savedMurs = sousCategorieRepository.save(murs);

        createServices(savedMurs, new String[]{
            "Réparation fissure", "Revêtement mur", "Construction cloison"
        }, new Double[]{100.0, 120.0, 300.0});
    }

    private void createServices(SousCategorie sousCategorie, String[] names, Double[] prices) {
        for (int i = 0; i < names.length; i++) {
            Service service = new Service();
            service.setNom(names[i]);
            service.setDescription("Service professionnel de " + names[i]);
            service.setPrix(prices[i]);
            service.setSousCategorie(sousCategorie);
            serviceRepository.save(service);
        }
    }

    private void initializeArtisans() {
        String[] specialites = {"Plomberie", "Électricité", "Menuiserie"};
        String[] noms = {"Ahmed", "Mohamed", "Hassan", "Ali", "Karim", "Ibrahim"};

        for (int i = 0; i < noms.length; i++) {
            Artisan artisan = new Artisan();
            artisan.setEmail("artisan" + (i + 1) + "@example.com");
            artisan.setPassword(passwordEncoder.encode("password123"));
            artisan.setNom(noms[i]);
            artisan.setPhone("0612345" + String.format("%03d", i));
            artisan.setSpecialite(specialites[i % specialites.length]);
            artisan.setEnabled(true);
            artisanRepository.save(artisan);
        }
    }

    private void initializeClients() {
        String[] noms = {"Jean", "Marie", "Sophie", "Thomas", "Claire"};

        for (int i = 0; i < noms.length; i++) {
            Client client = new Client();
            client.setEmail("client" + (i + 1) + "@example.com");
            client.setPassword(passwordEncoder.encode("password123"));
            client.setNom(noms[i]);
            client.setFirstName(noms[i]);
            client.setLastName("Dupont");
            client.setPhone("0687654" + String.format("%03d", i));
            client.setEnabled(true);
            clientRepository.save(client);
        }
    }

    private void initializeAdmins() {
        try {
            // Admin principal
            if (!adminRepository.findByEmail("admin@example.com").isPresent()) {
                Admin admin = new Admin();
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setNom("Administrateur");
                admin.setFirstName("Admin");
                admin.setLastName("Principal");
                admin.setPhone("0600000001");
                admin.setEnabled(true);
                adminRepository.save(admin);
                logger.info("Admin principal créé: admin@example.com");
            }

            // Admin secondaire
            if (!adminRepository.findByEmail("admin2@example.com").isPresent()) {
                Admin admin2 = new Admin();
                admin2.setEmail("admin2@example.com");
                admin2.setPassword(passwordEncoder.encode("admin123"));
                admin2.setNom("Administrateur");
                admin2.setFirstName("Admin");
                admin2.setLastName("Secondaire");
                admin2.setPhone("0600000002");
                admin2.setEnabled(true);
                adminRepository.save(admin2);
                logger.info("Admin secondaire créé: admin2@example.com");
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erreur lors de l'initialisation des admins: " + e.getMessage(), e);
        }
    }
}
