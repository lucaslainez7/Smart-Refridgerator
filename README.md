# Smart Refrigerator – Recipe Finder

**Student:** Lucas Lainez  
**Language:** Java  
**Development environment:** IntelliJ IDEA  
**Individual component:** Recipe Finder

## Overview and contribution
My assigned portion of the Smart Refrigerator project is the Recipe Finder. It helps users find meals and drinks based on selected food items. The program displays 14 options across five categories, then provides ingredients, preparation instructions and a corresponding Google recipe search link. Users can request that the link open in their default browser, return to the menu or exit.

## Advanced techniques
The program uses an `ArrayList<Recipe>` to store recipe objects. A private nested `Recipe` class groups the food category, name, recipe details and link. This reduces repetitive selection logic and makes adding recipes easier. The code also uses constructors, encapsulation, arrays, loops, switch statements and exception handling.

## How to run
1. Open a Java project in IntelliJ IDEA with a configured JDK.
2. Place `RecipeFinder.java` in the project's source folder (`src`). Ensure the filename matches the public class name exactly.
3. Run the `main()` method using the green Run triangle.
4. Enter a number from 1 to 14 to display a recipe.
5. After viewing the ingredients and instructions, enter 1 to request opening the recipe link, 2 to return to the food menu or 0 to exit.
6. If browser opening is unavailable, copy the displayed URL into a browser manually.

Alternatively, compile and run locally using `javac RecipeFinder.java` and `java RecipeFinder`.

## Code organization
- `RecipeFinder()`: initializes the recipe collection.
- `displayMenu()`: displays categories and numbered food choices.
- `validateChoice()`: converts input to an integer and checks its range.
- `displayRecipe()`: prints recipe details and website link.
- `openRecipeLink()`: requests browser navigation using Desktop and URI.
- `recipeOptions()`: handles browser, return and exit options.
- `run()`: controls the main menu loop and handles invalid input.
- `main()`: creates the Scanner and RecipeFinder object and starts the program.

## Error handling
The program uses try, throw and catch to handle invalid input. Letters, decimals and out-of-range selections produce an error message without crashing. Invalid submenu options allow another attempt. Browser errors are handled by printing the URL for manual access. Closed input is handled gracefully.

## Problems and challenges
During development, the recipe information was initially difficult to see because the menu reappeared after a selection. A separate recipe submenu was added to keep the user in the recipe view until they choose what to do next. Another challenge was automatically opening recipe links in an online compiler, which did not provide access to the local desktop browser. Moving the program to IntelliJ IDEA allowed local execution. I also encountered class-loading and main-method errors while opening downloaded copies of the Java file. Organizing the file in the project source folder and running the correct class helped resolve the setup problem.

## Debugging and testing
The browser-enabled source was compiled with `javac -Xlint:all`. Automated tests covered all 14 recipes, invalid input, menu navigation, exit behavior and the browser fallback. See Testing.txt for the actual automated results. The user reported that the code worked in IntelliJ; successful automatic browser navigation should be confirmed separately on the local computer. The combined group application has not been tested here.

## What I would do differently
If I could start again, I would design the recipe data structure before writing individual recipes, integrate the recipe finder with the refrigerator inventory, and allow users to search using multiple ingredients. I would also consider a graphical interface and a recipe database, rather than a fixed list of recipes. I would test browser integration locally earlier in development.

## Limitations and authorship
The program is a standalone component with fixed recipe suggestions; it does not check that every ingredient is available. Recipe links lead to Google search results, not specific recipe pages. AI assistance was used for revisions and automated testing. Review this documentation, personally test the final code, and confirm the instructor permits the assistance and accepts ArrayList as the required advanced technique.
