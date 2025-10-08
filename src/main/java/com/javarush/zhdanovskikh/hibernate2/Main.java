package com.javarush.zhdanovskikh.hibernate2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import com.javarush.zhdanovskikh.hibernate2.dao.*;

public class Main
{
    private final SessionFactory sessionFactory;

    private final ActorDAO actorDAO;
    private final AddressDAO addressDAO;
    private final CategoryDAO categoryDAO;
    private  final CityDAO cityDAO;
    private final CountryDAO countryDAO;
    private final CustomerDAO customerDAO;
    private final FilmDAO filmDAO;
    private final FilmTextDAO filmTextDAO;
    private final InventoryDAO inventoryDAO;
    private final LanguageDAO languageDAO;
    private final PaymentDAO paymentDAO;
    private final RentalDAO rentalDAO;
    private final StaffDAO staffDAO;
    private final StoreDAO storeDAO;



    public Main(){
        Properties props = new Properties();

        props.put(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
        props.put(Environment.DRIVER, "com.p6spy.engine.spy.P6SpyDriver");
        props.put(Environment.URL, "jdbc:p6spy:mysql://localhost:3306/movie");
        props.put(Environment.USER, "root");
        props.put(Environment.PASS, "root");
        props.put(Environment.SHOW_SQL, "true");
        props.put(Environment.CURRENT_SESSION_CONTEXT_CLASS, "thread");
        props.put(Environment.HBM2DDL_AUTO, "validate");

        sessionFactory = new Configuration()
                .setProperties(props)
                .addAnnotatedClass(Actor.class)
                .addAnnotatedClass(Address.class)
                .addAnnotatedClass(Category.class)
                .addAnnotatedClass(City.class)
                .addAnnotatedClass(Country.class)
                .addAnnotatedClass(Customer.class)
                .addAnnotatedClass(Film.class)
                .addAnnotatedClass(FilmText.class)
                .addAnnotatedClass(Inventory.class)
                .addAnnotatedClass(Language.class)
                .addAnnotatedClass(Payment.class)
                .addAnnotatedClass(Rental.class)
                .addAnnotatedClass(Staff.class)
                .addAnnotatedClass(Store.class)
                .buildSessionFactory();

        actorDAO = new ActorDAO(sessionFactory);
        addressDAO = new AddressDAO (sessionFactory);
        categoryDAO = new CategoryDAO (sessionFactory);
        cityDAO = new CityDAO (sessionFactory);
        countryDAO = new CountryDAO (sessionFactory);
        customerDAO = new CustomerDAO (sessionFactory);
        filmDAO = new FilmDAO (sessionFactory);
        filmTextDAO = new FilmTextDAO (sessionFactory);
        inventoryDAO = new InventoryDAO (sessionFactory);
        languageDAO =new LanguageDAO (sessionFactory);
        paymentDAO = new PaymentDAO (sessionFactory);
        rentalDAO =new RentalDAO (sessionFactory);
        staffDAO = new StaffDAO (sessionFactory);
        storeDAO = new StoreDAO (sessionFactory);
    }


    public static void main( String[] args )
    {

        Main main = new Main();

        //Create a new customer
        Customer customer = main.createCustomer();

        //Return film
        //main.customerReturnInventoryToStore();

        //Rent a movie
        main.customerRentInventory(customer);

        //A new movie has been shot
        //main.addMovie();
    }

    private void addMovie() {
        try(Session session = sessionFactory.getCurrentSession()) {
            session.beginTransaction();
            Language language = languageDAO.getItems(0,20).stream().unordered().findAny().get();
            List<Category> categories = categoryDAO.getItems(0,5);
            List<Actor> actors = actorDAO.getItems(0,10);

            Film film = new Film();
            film.setActors(new HashSet<>(actors));
            Set<Feature> features = new HashSet<>();
            features.add(Feature.BEHIND_THE_SCENES);
            features.add(Feature.DELETED_SCENES);
            film.setSpecialFeatures(features);

            film.setCategories(new HashSet<>(categories));
            film.setDescription("66 episodes about the war");
            film.setLanguage(language);
            film.setLength((short) 100);
            film.setOriginalLanguage(language);
            film.setRating(Rating.R);
            film.setTitle("Baba Yaga behind enemy lines");
            film.setRentalDuration((byte)90);
            film.setRentalRate(BigDecimal.valueOf(0));
            film.setReplacementCost(BigDecimal.valueOf(333));
            film.setYear(Year.now());
            filmDAO.save(film);

            FilmText filmText = new FilmText();
            filmText.setFilm(film);
            filmText.setDescription("66 episodes about the war");
            filmText.setTitle("A great movie-2");
            filmText.setId(film.getId());
            filmTextDAO.save(filmText);

            session.getTransaction().commit();
        }
    }

    private void customerRentInventory(Customer customer) {
        try(Session session = sessionFactory.getCurrentSession()) {
            session.beginTransaction();

            Film film = filmDAO.getFirstAvailableFilmForRent();

            Inventory inventory = new Inventory();
            inventory.setFilm(film);
            Store store = storeDAO.getItems(0,1).get(0);
            inventory.setStore(store);
            inventoryDAO.save(inventory);

            Staff staff = store.getStaff();
            Rental rental = new Rental();
            rental.setStaff(staff);
            rental.setCustomer(customer);
            rental.setRentalDate(LocalDateTime.now());
            rental.setInventory(inventory);
            rentalDAO.save(rental);

            Payment payment = new Payment();
            payment.setRental(rental);
            payment.setCustomer(customer);
            payment.setPaymentDate(LocalDateTime.now());
            payment.setAmount(BigDecimal.valueOf(300.00));
            payment.setStaff(staff);
            paymentDAO.save(payment);

            session.getTransaction().commit();
        }
    }

    private void customerReturnInventoryToStore() {
        try(Session session = sessionFactory.getCurrentSession()) {
            session.beginTransaction();
            Rental rental = rentalDAO.getAnyUnreturnedRental();
            rental.setReturnDate(LocalDateTime.now());
            rentalDAO.save(rental);

            session.getTransaction().commit();
        }
    }

    private Customer createCustomer(){

        try(Session session = sessionFactory.getCurrentSession()){
            session.beginTransaction();
            Store store = storeDAO.getItems(0,1).get(0);

            City city = cityDAO.getByName("Ahmadnagar");

            Address address = new Address();
            address.setCity(city);
            address.setAddress("Gorbi str 100");
            address.setPhone("+7 495 123 45 67");
            address.setDistrict("Red Presnya");
            addressDAO.save(address);

            Customer customer = new Customer();
            customer.setActive(true);
            customer.setEmail("JohnKife@gmail.com");
            customer.setAddress(address);
            customer.setStore(store);
            customer.setFirstName("John");
            customer.setLastName("Kife");
            customerDAO.save(customer);

            session.getTransaction().commit();
            return customer;
        }
    }
}
