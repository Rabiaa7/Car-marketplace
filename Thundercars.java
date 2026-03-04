// 25k-3084
// OOP assignment 01
import java.util.Scanner;
class User {

    private final int user_id;
    private final String name;
    private final String email;
    private final String phone;
    private String address;
    private final String password;

    public User(int user_id, String name, String email, String phone, String address, String password) {
        this.user_id = user_id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.password = password;
    }

    public User(User u) {
        this.user_id = u.user_id;
        this.name = u.name;
        this.email = u.email;
        this.phone = u.phone;
        this.address = u.address;
        this.password = u.password;
    }

    public void login() {
        System.out.println(name + " logged in.");
    }

    public void logout() {
        System.out.println(name + " logged out.");
    }
    public String getname() {
        return name;
    }
    public void update_profile(String new_address) {
        this.address = new_address;
    }

    public void display_profile() {
        System.out.println("User: " + name + " | Email: " + email);
    }
}
class Buyer {

    private final User user;
    private final Listing[] favorites;
    private int favCount;
    private Message[] sent_messages;
    private int messageCount;

    public Buyer(User user) {
        this.user = user;
        favorites = new Listing[10];
        sent_messages = new Message[10];
        favCount = 0;
        messageCount = 0;
    }

    public void savefavorite(Listing l) {
        favorites[favCount++] = l;
    }

    public void removefavorite(int index) {
        favorites[index] = null;
    }

    public String getname() {
        return user.getname();
    }

    public void send_message(Seller s, String text) {
        Message m = new Message(this, s, text, "Today");
        sent_messages[messageCount++] = m;
        s.receive_message(m);
    }

    public void viewfavorites() {
        for(int i=0; i<favCount; i++)
            favorites[i].displaylisting();
    }
    public void deletemessage(int listing_id) {

        if(messageCount == 0) {
            System.out.println("No messages to delete.");
            return;
        }

        boolean found = false;

        for(int i = 0; i < messageCount; i++) {

            if(sent_messages[i] != null &&
                    sent_messages[i].getlisting().getlistingid() == listing_id) {

                sent_messages[i].deletemessage();
                sent_messages[i] = null;
                System.out.println("Message deleted successfully.");
                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("No message found for this Listing ID.");
        }
    }
}
class Seller {

    private final User user;
    private final Listing[] listings;
    private int listingCount;
    private final Message[] inbox;
    private int messageCount;

    public Seller(User user) {
        this.user = user;
        listings = new Listing[10];
        inbox = new Message[10];
        listingCount = 0;
        messageCount = 0;
    }

    public void addlisting(Listing l) {
        listings[listingCount++] = l;
    }

    public String getname() {
        return user.getname();
    }

    public void deletelisting(int index) {
        listings[index] = null;
    }

    public void receive_message(Message m) {
        inbox[messageCount++] = m;
    }

    public void view_messages() {
        if(messageCount == 0) {
            System.out.println("Inbox empty! no messages.");
            return;
        }

        for(int i=0; i<messageCount; i++)
            inbox[i].displaymessage();
    }

    public void viewlistings() {
        System.out.println("Your Listings:");
        for (int i = 0; i < listingCount; i++) {
            if (listings[i] != null) {
                listings[i].displaylisting();
            }
        }
    }
}
class Admin {

    private final User user;
    private final String admincode;
    private static int adminCount = 0;
    private final String role = "Admin";

    public Admin(User user, String admincode) {
        this.user = user;
        this.admincode = admincode;
        adminCount++;
    }

    public void approvelisting(Listing l) {
        l.markapproved();
    }

    public void removelisting(Marketplace m, int id) {
        m.deletelisting(id);
    }

    public static int get_admincount() {
        return adminCount;
    }

    public static void view_adminstats() {
        System.out.println("Total Admins: " + adminCount);
    }
}
class Engine {

    private final int horsepower;
    private final double engine_capacity;
    private final String fuel_type;
    private final String engineno;
    private final String Manufacturer; // Constant



    public Engine(int hp, double capacity, String fuel, String number, String manufacturer) {
        this.horsepower = hp;
        this.engine_capacity = capacity;
        this.fuel_type = fuel;
        this.engineno = number;
        this.Manufacturer = manufacturer;
    }

    public Engine(Engine e) {
        this.horsepower = e.horsepower;
        this.engine_capacity = e.engine_capacity;
        this.fuel_type = e.fuel_type;
        this.engineno = e.engineno;
        this.Manufacturer = e.Manufacturer;
    }

    public void startengine() {
        System.out.println("Engine " + engineno + " started.");
    }

    public void stopengine() {
        System.out.println("Engine " + engineno + " stopped.");
    }

    public void display_enginespecs() {
        System.out.println("Horsepower: " + horsepower + "\n Capacity: " + engine_capacity + "\n Fuel: " + fuel_type + "\n Manufacturer: " + Manufacturer);
    }

    public double calculateefficiency() {
        return engine_capacity / horsepower;
    }
}
class Transmission {

    private final String type;
    private final int gears;
    private final String mode;
    private final String serial_no;
    private final String Company ;

    public Transmission(String type, int gears, String mode, String serial_no,String company) {
        this.type = type;
        this.gears = gears;
        this.mode = mode;
        this.serial_no = serial_no;
        this.Company=company;
    }

    public Transmission(Transmission t) {
        this.type = t.type;
        this.gears = t.gears;
        this.mode = t.mode;
        this.serial_no = t.serial_no;
        this.Company=t.Company;
    }

    public void changegear(int g) {
        if(g <= gears)
            System.out.println("Changed to gear " + g);
        else
            System.out.println("Invalid gear");
    }

    public void display_transmission() {
        System.out.println("Type: " + type + "\n Gears: " + gears + "\n Mode: " + mode + "\n Company: " + Company);
    }

    public boolean isAutomatic() {
        return type.equalsIgnoreCase("Automatic");
    }

    public void repair() {
        System.out.println("Transmission " + serial_no + " repaired.");
    }
}
class Vehicle {
    private final String brand;
    private final String model;
    private final int year;
    private double price;
    private double mileage;
    private final String condition;
    private final Engine engine;
    private final Transmission transmission;
    public Vehicle(String brand, String model, int year, double price, double mileage, String condition, Engine engine, Transmission transmission) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.mileage = mileage;
        this.condition = condition;
        this.engine = engine;
        this.transmission = transmission;
    }
    public Vehicle(Vehicle v) {
        this.brand = v.brand;
        this.model = v.model;
        this.year = v.year;
        this.price = v.price;
        this.mileage = v.mileage;
        this.condition = v.condition;
        this.engine = new Engine(v.engine);
        this.transmission = new Transmission(v.transmission);
    }


    public void updateprice(double newrpice) {
        this.price = newrpice;
    }

    public void updatemileage(double newmileage) {
        this.mileage = newmileage;
    }

    public void displayVehicle() {
        System.out.println("Brand: " + brand + "\n Model: " + model + "\n Year: " + year + "\n Price: " + price + "\n Mileage: " + mileage + "\n Condition: " + condition);
        engine.display_enginespecs();
        transmission.display_transmission();
    }

    public boolean isAffordable(double maxprice) {
        return price <= maxprice;
    }

    public String getcondition() {
        return condition;
    }

    public double getprice() {
        return price;
    }

    public String getbrand() {
        return brand;
    }

    public String getmodel() {
        return model;
    }

    public int getyear() {
        return year;
    }

    public double getmileage() {
        return mileage;
    }
}
class Listing {

    private final int listing_id;
    private final Vehicle vehicle;
    private final Seller seller;
    private boolean isApproved;
    private static int total_listings = 0;
    private final double Taxrate = 0.02;

    public Listing(int id, Vehicle v, Seller s) {
        this.listing_id = id;
        this.vehicle = v;
        this.seller = s;
        this.isApproved = false;
        total_listings++;
    }

    public void calculate_finalprice() {
        double finalprice = vehicle.getprice();
        finalprice += finalprice * Taxrate;
        System.out.println("Final Price: $" + finalprice);
    }

    public void markapproved() {
        isApproved = true;
        System.out.println("Listing " + listing_id + " approved.");
    }
    public int getlistingid() {
        return listing_id;
    }

    public void update_listingprice(double newprice) {
        vehicle.updateprice(newprice);
    }

    public void displaylisting() {
        System.out.println("Listing ID: " + listing_id + "\n Approved by admin: " + isApproved);
        vehicle.displayVehicle();
    }

    public static int get_totallistings() {
        return total_listings;
    }

    public Vehicle getvehicle() {
        return vehicle;
    }

    public int get_listingid() {
        return listing_id;
    }

    public Seller getseller() {
        return seller;
    }
}
class Message {

    private final Buyer sender;
    private final Seller receiver;
    private String text;
    private final String date;
    private boolean isRead;
    private Listing listing;
    public Message(Buyer sender, Seller receiver, String text, String date) {
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
        this.date = date;
        this.isRead = false;
    }

    public void markasread() {
        isRead = true;
    }
    public Listing getlisting() {
        return listing;
    }

    public void displaymessage() {
        System.out.println("From: " + sender.getname() +
                " | To: " + receiver.getname() +
                " | Date: " + date +
                " | Read: " + isRead);
        System.out.println("Message: " + text);
    }

    public void editmessage(String newText) {
        this.text = newText;
        System.out.println("Message updated.");
    }

    public void deletemessage() {
        this.text = "";
        this.isRead = true;
        System.out.println("Message deleted.");
    }

}
class Marketplace {

    private final Listing[] listings;
    private int listingCount;
    private static final String Platform = "Thunder Cars";
    private static int totalusers = 0;
    private int nextid = 1;
    public Marketplace() {
        listings = new Listing[50];
        listingCount = 0;
    }

    public void addlisting(Listing l) {
        listings[listingCount++] = l;
        System.out.println("Listing added to " + Platform);
    }

    public void deletelisting(int listing_id) {
        for(int i=0; i<listingCount; i++) {
            if(listings[i] != null && listings[i].get_listingid() == listing_id) {
                listings[i] = null;
                System.out.println("Listing " + listing_id + " removed from " + Platform);
                return;
            }
        }
        System.out.println("Listing id not found!");
    }

    public void searchbybrand(String brand) {
        System.out.println("Search results for brand: " + brand);
        boolean founds=false;
        for(int i=0; i<listingCount; i++) {
            if(listings[i] != null && listings[i].getvehicle().getbrand().equalsIgnoreCase(brand)) {
                listings[i].displaylisting();
                founds=true;
            }

        }
        if (!founds) {
            System.out.println("Brand not found.Try again!");
        }
    }

    public void filterbyprice(double maxprice) {
        System.out.println("Results as per your price range:  " + maxprice);
        for(int i=0; i<listingCount; i++) {
            if(listings[i] != null && listings[i].getvehicle().isAffordable(maxprice)) {
                listings[i].displaylisting();
            }
        }
    }

    public void filterbyyear(int year) {
        boolean founds=false;
        for(int i=0; i<listingCount; i++) {
            if (listings[i] != null && listings[i].getvehicle().getyear() == year) {
                listings[i].displaylisting();
                founds = true;
            }
        }
        if (!founds) {
            System.out.println("No model of "+year+" found.Try again!");
        }

    }

    public void filterbymileage(double maxmileage) {
        boolean  founds=false;
        for(int i=0; i<listingCount; i++) {
            if (listings[i] != null && listings[i].getvehicle().getmileage() <= maxmileage) {
                listings[i].displaylisting();
                founds=true;
            }
        }
        if (!founds) {
            System.out.println("Car for "+maxmileage+"milage not found.Try again!");
        }
    }

    public Listing get_listingbyid(int id) {
        for(int i=0; i<listingCount; i++) {
            if(listings[i] != null && listings[i].get_listingid() == id)
                return listings[i];
        }
        return null;
    }
    public int get_nextlistingid() {
        return nextid++;
    }


    public int getlistingCount() {
        return listingCount;
    }

    public Listing get_listingbyindex(int index) {
        if(index >= 0 && index < listingCount)
            return listings[index];
        return null;
    }

    public static void incrementusercount() {
        totalusers++;
    }

    public static int getTotalUsers() {
        return totalusers;
    }

    public void display_alllistings() {
        for(int i=0; i<listingCount; i++) {
            if(listings[i] != null)
                listings[i].displaylisting();
        }
    }
}

public class Main {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Marketplace marketplace = new Marketplace();

        Engine e1 = new Engine(120, 1.6, "Petrol", "ENG001", "ToyotaCo");
        Engine e2 = new Engine(150, 2.0, "Petrol", "ENG002", "HondaCo");
        Engine newEngine = new Engine(120, 1.6, "Petrol", "ENG100", "GenericCo");

        Transmission t1 = new Transmission("Manual", 5, "Eco", "TR001","toyato.ltd");
        Transmission t2 = new Transmission("Automatic", 6, "Sport", "TR002","honda.ltd");

        Vehicle v1 = new Vehicle("Toyota", "Corolla", 2022, 20000, 15000, "Used", e1, t1);
        Vehicle v2 = new Vehicle("Honda", "Civic", 2023, 30000, 0, "New", e2, t2);

        User sellerUser = new User(1, "Aliya (seller)", "aliya@gmail.com", "03123456789", "Islamabad", "pass123");
        Seller seller1 = new Seller(sellerUser);


        Listing listing1 = new Listing(1, v1, seller1);
        Listing listing2 = new Listing(2, v2, seller1);

        seller1.addlisting(listing1);
        seller1.addlisting(listing2);

        marketplace.addlisting(listing1);
        marketplace.addlisting(listing2);

        User adminUser = new User(2, "Raiha (Admin)", "raiha@gmail.com", "03000569460", "Islamabad", "admin123");
        Admin admin = new Admin(adminUser, "ADMIN001");

        boolean running = true;
        User current_user = null;
        Buyer current_buyer = null;
        Seller current_seller = null;

        System.out.println("Welcome to Thunder Carss!");

        while (running) {

            System.out.println("\nPress L to login or O to logout:");
            String action = sc.nextLine();

            if (action.equalsIgnoreCase("O")) {
                System.out.println("logging out..\n goodbye!");
                break;
            }

            if (action.equalsIgnoreCase("L")) {

                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                current_user = new User(3, name,
                        name.toLowerCase() + "@mail.com",
                        "03001234567",
                        "Karachi",
                        "pass56");

                current_user.login();
                Marketplace.incrementusercount();

                System.out.print("Are you Buyer (B), Seller (S), or Admin (A)?: ");
                String role = sc.nextLine();

                if (role.equalsIgnoreCase("B")) {

                    current_buyer = new Buyer(current_user);
                    boolean buyer_menu = true;

                    while (buyer_menu) {

                        System.out.println("\n--- Buyer Menu ---");
                        System.out.println("1. Search by Brand");
                        System.out.println("2. Filter by Price");
                        System.out.println("3. Filter by Year");
                        System.out.println("4. Filter by Mileage");
                        System.out.println("5. View All Listings");
                        System.out.println("6. Buy Vehicle");
                        System.out.println("7. Send Message to Seller");
                        System.out.println("8. Add to Favorites");
                        System.out.println("9. View Favorites");
                        System.out.println("10. Remove Favorite");
                        System.out.println("11. Delete Sent Message");
                        System.out.println("12. Update Profile");
                        System.out.println("13. Logout");

                        System.out.print("Choose option: ");
                        int choice = Integer.parseInt(sc.nextLine());

                        switch (choice) {

                            case 1:
                                System.out.print("Enter brand: ");
                                marketplace.searchbybrand(sc.nextLine());
                                break;

                            case 2:
                                System.out.print("Enter max price: ");
                                marketplace.filterbyprice(Double.parseDouble(sc.nextLine()));
                                break;

                            case 3:
                                System.out.print("Enter year: ");
                                marketplace.filterbyyear(Integer.parseInt(sc.nextLine()));
                                break;

                            case 4:
                                System.out.print("Enter max mileage: ");
                                marketplace.filterbymileage(Double.parseDouble(sc.nextLine()));
                                break;

                            case 5:
                                marketplace.display_alllistings();
                                break;

                            case 6:
                                System.out.print("Enter Listing ID to buy: ");
                                int buyid = Integer.parseInt(sc.nextLine());
                                Listing bought = marketplace.get_listingbyid(buyid);
                                if (bought != null) {
                                    System.out.println("You bought " +
                                            bought.getvehicle().getbrand() + " " +
                                            bought.getvehicle().getmodel());
                                } else {
                                    System.out.println("Listing not found!");
                                }
                                break;

                            case 7:
                                System.out.print("Enter Listing ID to message seller: ");
                                int msgid = Integer.parseInt(sc.nextLine());
                                Listing msgListing = marketplace.get_listingbyid(msgid);
                                if (msgListing != null) {
                                    System.out.print("Enter message: ");
                                    String text = sc.nextLine();
                                    current_buyer.send_message(msgListing.getseller(), text);
                                    System.out.println("Message sent!");
                                } else {
                                    System.out.println("Listing not found!");
                                }
                                break;

                            case 8:
                                System.out.print("Enter Listing ID to add to favorites: ");
                                int favId = Integer.parseInt(sc.nextLine());
                                Listing fav = marketplace.get_listingbyid(favId);
                                if (fav != null) {
                                    current_buyer.savefavorite(fav);
                                    System.out.println("Added to favorites!");
                                } else {
                                    System.out.println("Listing not found!");
                                }
                                break;

                            case 9:
                                current_buyer.viewfavorites();
                                break;

                            case 10:
                                System.out.print("Enter favorite index to remove: ");
                                int fav_index = Integer.parseInt(sc.nextLine());
                                current_buyer.removefavorite(fav_index);
                                System.out.println("Favorite removed!");
                                break;

                            case 11:
                                System.out.print("Enter message index to delete: ");
                                int msg_index = Integer.parseInt(sc.nextLine());
                                current_buyer.deletemessage(msg_index);
                                break;

                            case 12:
                                System.out.print("Enter new address: ");
                                current_user.update_profile(sc.nextLine());
                                System.out.println("Profile updated!");
                                break;

                            case 13:
                                current_user.logout();
                                buyer_menu = false;
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }
                    }
                }

                else if (role.equalsIgnoreCase("S")) {

                    current_seller = seller1;
                    boolean seller_menu = true;

                    while (seller_menu) {

                        System.out.println("\n--- Seller Menu ---");
                        System.out.println("1. Add New Listing");
                        System.out.println("2. View My Listings");
                        System.out.println("3. View Messages");
                        System.out.println("4. Delete Listing");
                        System.out.println("5. Update Listing Price");
                        System.out.println("6. Update Profile");
                        System.out.println("7. Logout");

                        System.out.print("Choose option: ");
                        int choice = Integer.parseInt(sc.nextLine());

                        switch (choice) {

                            case 1:
                                System.out.print("Brand: ");
                                String brand = sc.nextLine();
                                System.out.print("Model: ");
                                String model = sc.nextLine();
                                System.out.print("Year: ");
                                int year = Integer.parseInt(sc.nextLine());
                                System.out.print("Price: ");
                                double price = Double.parseDouble(sc.nextLine());
                                System.out.print("Mileage: ");
                                double mileage = Double.parseDouble(sc.nextLine());
                                System.out.print("Condition: ");
                                String condition = sc.nextLine();

                                Transmission newTrans =
                                        new Transmission("Manual", 5, "Eco", "TR100","honda.ltd");

                                Vehicle newVehicle =
                                        new Vehicle(brand, model, year, price, mileage,
                                                condition, newEngine, newTrans);

                                Listing newListing =
                                        new Listing(marketplace.get_nextlistingid(),
                                                newVehicle, current_seller);

                                current_seller.addlisting(newListing);
                                marketplace.addlisting(newListing);

                                System.out.println("Vehicle listed!");
                                break;

                            case 2:
                                current_seller.viewlistings();
                                break;

                            case 3:
                                current_seller.view_messages();
                                break;

                            case 4:
                                System.out.print("Enter Listing ID to delete: ");
                                int deleteid = Integer.parseInt(sc.nextLine());

                                marketplace.deletelisting(deleteid);
                                System.out.println("Listing deleted from marketplace!");
                                break;

                            case 5:
                                System.out.print("Enter Listing ID: ");
                                int id = Integer.parseInt(sc.nextLine());
                                Listing l = marketplace.get_listingbyid(id);
                                if (l != null) {
                                    System.out.print("Enter new price: ");
                                    l.update_listingprice(
                                            Double.parseDouble(sc.nextLine()));
                                    System.out.println("Price updated!");
                                } else {
                                    System.out.println("Listing not found!");
                                }
                                break;

                            case 6:
                                System.out.print("Enter new address: ");
                                current_user.update_profile(sc.nextLine());
                                System.out.println("Profile updated!");
                                break;

                            case 7:
                                current_user.logout();
                                seller_menu = false;
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }
                    }
                }

                else if (role.equalsIgnoreCase("A")) {

                    boolean admin_menu = true;

                    while (admin_menu) {

                        System.out.println("\n--- Admin Menu ---");
                        System.out.println("1. View All Listings");
                        System.out.println("2. Approve Listing");
                        System.out.println("3. Remove Listing");
                        System.out.println("4. View Total Users");
                        System.out.println("5. Logout");

                        System.out.print("Choose option: ");
                        int choice = Integer.parseInt(sc.nextLine());

                        switch (choice) {

                            case 1:
                                marketplace.display_alllistings();
                                break;

                            case 2:
                                System.out.print("Enter Listing ID: ");
                                int approveid = Integer.parseInt(sc.nextLine());
                                Listing toApprove =
                                        marketplace.get_listingbyid(approveid);
                                if (toApprove != null)
                                    admin.approvelisting(toApprove);
                                else
                                    System.out.println("Listing not found!");
                                break;

                            case 3:
                                System.out.print("Enter Listing ID: ");
                                admin.removelisting(marketplace,
                                        Integer.parseInt(sc.nextLine()));
                                break;

                            case 4:
                                System.out.println("Total Users: " +
                                        Marketplace.getTotalUsers());
                                break;

                            case 5:
                                current_user.logout();
                                admin_menu = false;
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }
                    }
                }

                else {
                    System.out.println("Invalid role selected!");
                }
            }
        }

        sc.close();
    }
}
