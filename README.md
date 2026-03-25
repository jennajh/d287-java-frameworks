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

    Prompt: Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

    File Name: BootstrapData.java
    Line Number: Lines 3 - 15
    Change: Integrated InhousePart, HashSet, and Set imports to support complete domain logic and rubric requirements.
    Line Number: Lines 41
    Change: Added logic to check if the parts list is empty before adding sample parts to prevent duplicate entries on application restart.
    Line Number: Lines 45 - 107
    Change: Added five cat condo parts to the inventory, ensuring that they are only added if the parts list is initially empty.
    Line Number: Lines 110 - 158
    Change: Expanded Product template block for 5 products and utilized a HashSet to associate components per the many-to-many relationship.
    Line Number: 169 - 178
    Change: Preserved the template's final iteration loop and console status prints in their original sequence.
   

Part F: Add a “Buy Now” button

    Prompt: Add a “Buy Now” button to your product list that decrements product inventory by one and displays a success/failure message.

    File Name: mainscreen.html
    Change: Added the "Buy Now" button to the product table.
    Line Number: 87

    FileName: AddProductController.java 
    Change: Added the `@GetMapping("/buyProduct")` mapping to handle the purchase logic, decrement inventory, and save to the database. 
    Line Number: 177-204

    File Name: success.html 
    Change: Created a new template to display the successful purchase message. (New File)

    File Name: failure.html
    Change: Created a new template to display the out-of-stock error message. (New File)

Part G: Modify parts to track maximum and minimum inventory

    Prompt: Add additional fields for max/min inventory, modify sample inventory, update forms, rename storage file, and enforce inventory limits.

    Description: Added minimum and maximum inventory fields to the parts system. Implemented custom backend validation to ensure that a part's inventory level never falls below the minimum or exceeds the maximum. Updated both the Inhouse and Outsourced HTML forms to capture these new values and display appropriate error messages to the user if the validation fails.

    File Name: Part.java
    Change: Added `minInv` and `maxInv` integer variables
    Line Numbers: 34-38    
    Change: updated the constructors, generated getters and setters
    Line Numbers:  93-105  
    Change: added the custom `@ValidPartInventory` annotation to the class level.
    Line Numbers: 23    
    
    File Name: InhousePartForm.html, OutsourcedPartForm.html  
    Change: Added new input text fields for Part Min Inventory and Part Max Inventory.
    Line Numbers: 24-28
    Change: Added a `th:if` block at the bottom to display global validation errors.
    Line Numbers: 32-37

    ValidPartInventory.java: (New File) Created a custom constraint annotation interface to trigger the inventory validation.

    InventoryPartsValidator.java: (New File) Created the validation logic to check if `inv > maxInv` or `inv < minInv` and build custom error messages for the user.

    UI Enhancements:
    Custom Branding: Created about.html featuring a unique description of "Tofu's Cat Condo Boutique."
    Navigation: Implemented a styled "Return to Boutique" button using the Sage Green theme to ensure seamless navigation back to the main inventory screen.
    Typography: Applied the 'Quicksand' Google Font to the About page for a professional, boutique-inspired aesthetic.

Part H: Add validation for maximum and minimum fields

    Prompt: Display error messages if inventory is outside the min/max range for parts or products.

    File Name: EnufPartsValidator.java
    Change: Rewrote the `isValid` method to handle minimum inventory logic.
    Line Numbers: 25-55
    Change: Updated the math to check associated parts' inventory against `getMinInv()` instead of `0`.
    Line Numbers: 35-50
    Change: Implemented `ConstraintValidatorContext` to build and display a custom string error message to the user.
    Line Numbers: 36-37, 45-46    

    File Name: productForm.html
    Change: Added a `th:if` block at the bottom of the form to catch and display the global validation error messages.
    Line Numbers: 18-22   
    Change: Added a `<a href="http://localhost:8080/">` hyperlink at the bottom of the page to allow users to return to the main screen.
    Line Numbers: 68   
    Change: Cleaned up structural HTML formatting (merged duplicate `<html>` tags, fixed table nested tags).
    Line Numbers: 2, 27-63 

    File Name: Part.java
    Change: Initialized `minInv` with a default value of `1`.
    Line Numbers: 35
    Change: Initialized `maxInv` with a default value of `100`.
    Line Numbers: 38

    File Name: BootStrapData.java
    Change: Updated all 5 sample parts to include `setMinInv(1)` and `setMaxInv(100)` so the starting database matches the new limits.
    Line Numbers: 49-50, 67-68, 84-85, 100-101, 111-112

    File Name: application.properties
    Change: Updated the database URL to generate a fresh H2 database and trigger the updated BootStrap data.
    Line Numbers: 6

    UI Enhancements:
    Action Button: Added a "Buy Now" button to the Product table, styled in Terracotta (#cb997e) to distinguish purchase actions from administrative tasks.
    Feedback Loop: Styled the success.html and failure.html pages with a "Purchase Status" theme, providing clear visual confirmation of whether the transaction was successful or if the item was sold out.
    User Experience: Removed the meta-refresh tags from the confirmation screens to allow users to verify their purchase before manually returning to the boutique floor.

Part I: Add unit tests for max and min fields

    Prompt: Add at least two unit tests for the maximum and minimum fields to the PartTest class.

    File Name: PartTest.java
    Change: Added `getMinInv()`: Verifies retrieval of minimum inventory values.
    Line Numbers: 160-167
    Change: Added `setMinInv()`: Verifies assignment of minimum inventory values. 
    Line Numbers: 169-176
    Change: Added `getMaxInv()`: Verifies retrieval of maximum inventory values.
    Line Numbers: 178-185
    Change: Added `setMaxInv()`: Verifies assignment of maximum inventory values.
    Line Numbers: 187-194
    Change: Updated file header: Reflected author name and current project details.
    Line Numbers: 11-21

    UI Enhancements:
    Table Integration: Expanded the Parts table on the main screen to include dedicated columns for Minimum Inventory and Maximum Inventory.
    Data Visualization: Styled these columns to match the cohesive "Cozy Workshop" theme, ensuring the data is easily scannable for inventory management.

Part J: Remove unused validators

    Prompt: Remove the class files for any unused validators in order to clean your code.

    Files Deleted: DeletePartValidator.java, ValidDeletePart.java

    File Name: Part.java
    Change: Removed `@ValidDeletePart` annotation.
    Line Numbers: 18
    Change: Removed `ValidDeletePart` import.
    Line Numbers: 3

    UI Enhancements:
    Error Highlighting: Customized the InhousePartForm and OutsourcedPartForm to display validation errors in Terracotta (#cb997e), specifically highlighting 
    when inventory falls outside the Min/Max range.
    Custom Error Page: Rebuilt negativeerror.html with a specialized "Inventory Alert" theme, providing a clear explanation of why a change was rejected and a direct link
    to return and correct the records.

Global Theme Implementation:
    
    Boutique Palette: Established a consistent color language: Sage Green (Success/Add), Stone Gray (Deletion/Archive), and Terracotta (Alerts/Purchases).
    Card-Based Design: Wrapped all forms and confirmation messages in centered, rounded "Workshop Ledger" cards to create a professional, modern interface.
    Visual Consistency: Applied a unified CSS framework across all 15+ HTML templates to ensure Tofu's Boutique feels like a single, cohesive application.