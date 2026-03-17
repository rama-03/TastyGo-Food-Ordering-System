
package csproject.loginpage;



public class Restaurant {
    private final String name, imagePath, category, location;
    private final int rating;

    public Restaurant(String name, String imagePath, String category, int rating, String location) {
        this.name = name;
        this.imagePath = imagePath;
        this.category = category;
        this.rating = rating;
        this.location = location;
    }

    public String getName() { return name; }
    public String getImagePath() { return imagePath; }
    public String getCategory() { return category; }
    public int getRating() { return rating; }

    public String getLocation() {
        return location;
    }

}
