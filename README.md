Cat Condo Shop Inventory Management System

Theme: Cat Condo Shop

Developer: Jenna Jean Hall

Part B: Change Log

Part C: Customize the HTML user interface

    Prompt: Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

    File Name: mainscreen.html

    Line Number: Line 14
    Change: Changed <title>My Bicycle Shop</title> to <title>Tofu's Cat Condo Boutique</title>

    Line Number: Line 19
    Change: Changed <h1>Shop</h1> to <h1>Tofu's Cat Condo Boutique</h1>

    Line Number: Line 21
    Change: Changed <h2>Parts</h2> to <h2>Condo Components</h2>

    Line Number: Line 53
    Change: Changed <h2>Products</h2> to <h2>Cat Condos</h2>
    

Part D: Add an “About” page

    Prompt: Add an “About” page to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

    File Name: about.html
    Change: Created the HTML structure for the About page, including a description of Tofu's Cat Condo Boutique and a "Back to Inventory" button.
    
    File Name: AboutController.java
    Change: Created a new Controller class with a @GetMapping for "/about" to render the about.html template.

    File Name: mainscreen.html
    Line Number: Line 20
    Change: Added a navigation link to the About page in the main screen header.

Part E: Add sample inventory

    Prompt: Add a sample inventory appropriate for your chosen store to the application (five parts and five products).

    File Name: [Insert Java File Name]

    Line Number: [Line #s]

    Change: [Description of logic used to check for empty lists and add five cat condo parts/products]

Part F: Add a “Buy Now” button

    Prompt: Add a “Buy Now” button to your product list that decrements product inventory by one and displays a success/failure message.

    File Name: mainscreen.html, ProductController.java (or similar)

    Line Number: [Line #s]

    Change: [Description of the button addition and the backend method to decrement inventory]

Part G: Modify parts to track maximum and minimum inventory

    Prompt: Add additional fields for max/min inventory, modify sample inventory, update forms, rename storage file, and enforce inventory limits.

    File Name: Part.java, InhousePart.java, OutsourcedPart.java, application.properties

    Line Number: [Line #s]

    Change: [Description of field additions, form updates, and storage file renaming]

Part H: Add validation for maximum and minimum fields

    Prompt: Display error messages if inventory is outside the min/max range for parts or products.

    File Name: [Insert Validator or Controller File]

    Line Number: [Line #s]

    Change: [Description of validation logic and the error messages displayed to the user]

Part I: Add unit tests for max and min fields

    Prompt: Add at least two unit tests for the maximum and minimum fields to the PartTest class.

    File Name: PartTest.java

    Line Number: [Line #s]

    Change: [Description of the specific test cases written for min/max logic]

Part J: Remove unused validators

    Prompt: Remove the class files for any unused validators in order to clean your code.

    File Name: [Insert Deleted File Names]

    Line Number: N/A (File Deletion)

    Change: [List which unused validator files were removed from the project]