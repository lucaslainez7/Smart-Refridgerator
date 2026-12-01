import java.awt.Desktop;
import java.net.URI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeFinder {
    // Group each recipe's related information in one object.
    private static class Recipe {
        private final String category, food, link;
        private final String[] details;

        Recipe(String category, String food, String link, String... details) {
            this.category = category;
            this.food = food;
            this.link = link;
            this.details = details;
        }
    }

    // ArrayList stores recipe objects in menu order.
    private final ArrayList<Recipe> recipes = new ArrayList<>();

    public RecipeFinder() {
        recipes.add(new Recipe("DAIRY", "Eggs",
                "https://www.google.com/search?q=scrambled+eggs+recipe",
                "RECIPE: SCRAMBLED EGGS",
                "\nIngredients:",
                "- 2 eggs",
                "- Butter",
                "- Salt",
                "- Pepper",
                "\nInstructions:",
                "1. Crack and beat the eggs.",
                "2. Heat butter in a pan.",
                "3. Add eggs and stir until fully cooked.",
                "4. Add salt and pepper."
        ));
        recipes.add(new Recipe("DAIRY", "Milk",
                "https://www.google.com/search?q=pancakes+recipe",
                "RECIPE: PANCAKES",
                "\nIngredients:",
                "- 1 cup milk",
                "- 1 cup flour",
                "- 1 egg",
                "- 1 teaspoon baking powder",
                "- Butter",
                "\nInstructions:",
                "1. Mix the ingredients to make batter.",
                "2. Heat a pan with butter.",
                "3. Pour batter into the pan.",
                "4. Flip and cook both sides."
        ));
        recipes.add(new Recipe("DAIRY", "Cheese",
                "https://www.google.com/search?q=grilled+cheese+recipe",
                "RECIPE: GRILLED CHEESE",
                "\nIngredients:",
                "- 2 slices of bread",
                "- Cheese",
                "- Butter",
                "\nInstructions:",
                "1. Place cheese between bread slices.",
                "2. Spread butter on the outside.",
                "3. Cook both sides until golden brown."
        ));
        recipes.add(new Recipe("FRESH PRODUCE", "Fruits",
                "https://www.google.com/search?q=fruit+salad+recipe",
                "RECIPE: FRUIT SALAD",
                "\nIngredients:",
                "- Apples",
                "- Bananas",
                "- Strawberries",
                "- Grapes",
                "\nInstructions:",
                "1. Wash the fruits.",
                "2. Peel where necessary and chop the fruits.",
                "3. Mix everything in a bowl.",
                "4. Serve chilled."
        ));
        recipes.add(new Recipe("FRESH PRODUCE", "Vegetables",
                "https://www.google.com/search?q=vegetable+stir+fry+recipe",
                "RECIPE: VEGETABLE STIR-FRY",
                "\nIngredients:",
                "- Broccoli",
                "- Carrots",
                "- Peppers",
                "- Olive oil",
                "- Soy sauce",
                "\nInstructions:",
                "1. Wash and chop the vegetables.",
                "2. Heat olive oil in a pan.",
                "3. Cook vegetables until tender-crisp.",
                "4. Add soy sauce and serve."
        ));
        recipes.add(new Recipe("MEATS", "Hot Dogs",
                "https://www.google.com/search?q=grilled+hot+dogs+recipe",
                "RECIPE: GRILLED HOT DOGS",
                "\nIngredients:",
                "- Hot dogs",
                "- Hot dog buns",
                "- Ketchup",
                "- Mustard",
                "\nInstructions:",
                "1. Heat a grill or pan.",
                "2. Cook hot dogs until steaming hot.",
                "3. Place hot dogs inside buns.",
                "4. Add ketchup and mustard."
        ));
        recipes.add(new Recipe("MEATS", "Ground Beef",
                "https://www.google.com/search?q=ground+beef+tacos+recipe",
                "RECIPE: BEEF TACOS",
                "\nIngredients:",
                "- Ground beef",
                "- Tortillas",
                "- Taco seasoning",
                "- Lettuce",
                "- Cheese",
                "\nInstructions:",
                "1. Cook ground beef to 160 F.",
                "2. Drain grease and add taco seasoning.",
                "3. Warm the tortillas.",
                "4. Add beef, lettuce and cheese."
        ));
        recipes.add(new Recipe("MEATS", "Chicken",
                "https://www.google.com/search?q=garlic+chicken+recipe",
                "RECIPE: GARLIC CHICKEN",
                "\nIngredients:",
                "- Chicken breast",
                "- Garlic",
                "- Olive oil",
                "- Salt",
                "- Pepper",
                "\nInstructions:",
                "1. Season the chicken.",
                "2. Heat olive oil in a pan.",
                "3. Add chicken and garlic.",
                "4. Cook chicken to an internal temperature of 165 F."
        ));
        recipes.add(new Recipe("DRINKS", "Gatorade",
                "https://www.google.com/search?q=gatorade+slushie+recipe",
                "RECIPE: GATORADE SLUSHIE",
                "\nIngredients:",
                "- 1 cup Gatorade",
                "- 1 cup ice",
                "\nInstructions:",
                "1. Add Gatorade and ice to a blender.",
                "2. Blend until slushy.",
                "3. Pour into a cup and serve."
        ));
        recipes.add(new Recipe("DRINKS", "Water",
                "https://www.google.com/search?q=lemon+water+recipe",
                "RECIPE: LEMON WATER",
                "\nIngredients:",
                "- Water",
                "- Lemon",
                "- Ice",
                "\nInstructions:",
                "1. Fill a glass with water.",
                "2. Squeeze lemon into the water.",
                "3. Add ice and stir."
        ));
        recipes.add(new Recipe("DRINKS", "Juice",
                "https://www.google.com/search?q=fruit+smoothie+recipe",
                "RECIPE: FRUIT SMOOTHIE",
                "\nIngredients:",
                "- 1 cup fruit juice",
                "- Banana",
                "- Strawberries",
                "- Ice",
                "\nInstructions:",
                "1. Add all ingredients to a blender.",
                "2. Blend until smooth.",
                "3. Pour into a glass."
        ));
        recipes.add(new Recipe("CONDIMENTS", "Mustard",
                "https://www.google.com/search?q=honey+mustard+sauce+recipe",
                "RECIPE: HONEY MUSTARD SAUCE",
                "\nIngredients:",
                "- 2 tablespoons mustard",
                "- 1 tablespoon honey",
                "- 1 tablespoon mayonnaise",
                "\nInstructions:",
                "1. Combine ingredients in a bowl.",
                "2. Stir until smooth.",
                "3. Serve as a dipping sauce."
        ));
        recipes.add(new Recipe("CONDIMENTS", "Ketchup",
                "https://www.google.com/search?q=homemade+bbq+sauce+recipe",
                "RECIPE: BBQ SAUCE",
                "\nIngredients:",
                "- 1 cup ketchup",
                "- 2 tablespoons brown sugar",
                "- 1 tablespoon vinegar",
                "\nInstructions:",
                "1. Mix ingredients in a saucepan.",
                "2. Simmer over low heat for 10 minutes.",
                "3. Stir occasionally and serve."
        ));
        recipes.add(new Recipe("CONDIMENTS", "Mayonnaise",
                "https://www.google.com/search?q=tuna+salad+recipe",
                "RECIPE: TUNA SALAD",
                "\nIngredients:",
                "- Canned tuna",
                "- Mayonnaise",
                "- Celery",
                "- Salt",
                "- Pepper",
                "\nInstructions:",
                "1. Drain the canned tuna.",
                "2. Mix tuna with mayonnaise.",
                "3. Add chopped celery, salt and pepper.",
                "4. Serve on bread or crackers."
        ));
    }

    public void displayMenu() {
        System.out.println("==================================");
        System.out.println("      SMART REFRIGERATOR");
        System.out.println("         RECIPE FINDER");
        System.out.println("==================================");
        String previousCategory = "";
        for (int i = 0; i < recipes.size(); i++) {
            Recipe recipe = recipes.get(i);
            if (!recipe.category.equals(previousCategory)) {
                System.out.println("\n" + recipe.category);
                previousCategory = recipe.category;
            }
            System.out.println((i + 1) + ". " + recipe.food);
        }
        System.out.println("\n0. Exit");
    }

    // Validate the entire input line, not just its first token.
    public int validateChoice(String input) {
        int choice;
        try {
            choice = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid whole number.");
        }
        if (choice < 0 || choice > recipes.size()) {
            throw new IllegalArgumentException("Choose a number from 0 to " + recipes.size() + ".");
        }
        return choice;
    }

    public void displayRecipe(int choice) {
        if (choice < 1 || choice > recipes.size()) {
            throw new IllegalArgumentException("No recipe for this selection.");
        }
        Recipe recipe = recipes.get(choice - 1);
        System.out.println("\n==================================");
        for (String line : recipe.details) {
            System.out.println(line);
        }
        System.out.println("\nMORE RECIPE INFORMATION");
        System.out.println("Open the link below for additional recipes and pictures.");
        System.out.println(recipe.link);
        System.out.println("==================================");
    }

    // Open the selected recipe in the default web browser.
    public void openRecipeLink(int choice) {
        String link = recipes.get(choice - 1).link;
        try {
            if (!Desktop.isDesktopSupported() ||
                    !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                System.out.println("Browser opening is unavailable. Open this link manually:");
                System.out.println(link);
                return;
            }
            Desktop.getDesktop().browse(URI.create(link));
            System.out.println("Browser launch requested.");
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not open the browser. Open this link manually:");
            System.out.println(link);
        }
    }

    // Keep the selected recipe available until the user returns or exits.
    private boolean recipeOptions(Scanner scanner, int choice) {
        while (true) {
            System.out.println("\n1. Open recipe link in browser");
            System.out.println("2. Return to food menu");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");
            if (!scanner.hasNextLine()) return false;
            switch (scanner.nextLine().trim()) {
                case "1":
                    openRecipeLink(choice);
                    break;
                case "2":
                    return true;
                case "0":
                    System.out.println("Thank you for using Smart Refrigerator!");
                    return false;
                default:
                    System.out.println("Invalid option. Enter 1, 2, or 0.");
            }
        }
    }

    // Repeat the menu until the user exits or input is closed.
    public void run(Scanner scanner) {
        while (true) {
            displayMenu();
            System.out.print("\nSelect a food to view its recipe: ");
            if (!scanner.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }
            try {
                int choice = validateChoice(scanner.nextLine());
                if (choice == 0) {
                    System.out.println("Thank you for using Smart Refrigerator!");
                    return;
                }
                displayRecipe(choice);
                if (!recipeOptions(scanner, choice)) {
                    return;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            RecipeFinder fridge = new RecipeFinder();
            fridge.run(scanner);
        }
    }
}
