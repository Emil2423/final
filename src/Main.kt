import model.*
import service.*
import java.time.LocalDate

fun main() {
    val warehouse = WarehouseManager()
    var running = true



    while (running) {
        println("\n--- MAIN MENU ---")
        println("1. Add Inventory Item")
        println("2. Add Non-Inventory Item")
        println("3. Add Perishable Item")
        println("4. Add Non-Perishable Item")
        println("5. Add Hazardous Item")
        println("6. Remove Item")
        println("7. Update Item Quantity")
        println("8. Update Item Location")
        println("9. Update Expiration Date")
        println("10. Update Shelf Life")
        println("11. Update Hazard Info")
        println("12. List All Items")
        println("13. Search Item by Number")
        println("14. Search Items by Name")
        println("15. Search Items by Location")
        println("16. Exit")
        print("\nEnter your choice: ")

        when (readlnOrNull()?.toIntOrNull()) {
            1 -> addInventoryItem(warehouse)
            2 -> addNonInventoryItem(warehouse)
            3 -> addPerishableItem(warehouse)
            4 -> addNonPerishableItem(warehouse)
            5 -> addHazardousItem(warehouse)
            6 -> removeItem(warehouse)
            7 -> updateQuantity(warehouse)
            8 -> updateLocation(warehouse)
            9 -> updateExpirationDate(warehouse)
            10 -> updateShelfLife(warehouse)
            11 -> updateHazardInfo(warehouse)
            12 -> warehouse.listAllItems()
            13 -> searchItem(warehouse)
            14 -> searchByName(warehouse)
            15 -> searchByLocation(warehouse)
            16 -> {
                println("\nThank you for using Warehouse Counter App!")
                running = false
            }
            else -> println("\nInvalid choice! Please try again.")
        }
    }
}

fun addInventoryItem(warehouse: WarehouseManager) {
    println("\n--- Add Inventory Item ---")

    print("Enter item name: ")
    val name = readlnOrNull()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Error: Item name cannot be empty!")
        return
    }

    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter item description: ")
    val description = readlnOrNull()?.trim() ?: ""
    if (description.isEmpty()) {
        println("Error: Item description cannot be empty!")
        return
    }

    print("Enter quantity: ")
    val quantity = InventoryItem.parseQuantity(readlnOrNull())
    if (quantity == null) {
        println("Error: Quantity must be an integer >= ${InventoryItem.MIN_QUANTITY}!")
        return
    }

    print("Enter location: ")
    val location = readlnOrNull()?.trim() ?: ""
    if (location.isEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    val item = InventoryItem(name, number, description, quantity, location)
    try {
        warehouse.addItem(item)
    } catch (e: ItemAlreadyExistsException) {
        println("Error: ${e.message}")
    }
}

fun addNonInventoryItem(warehouse: WarehouseManager) {
    println("\n--- Add Non-Inventory Item ---")

    print("Enter item name: ")
    val name = readlnOrNull()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Error: Item name cannot be empty!")
        return
    }

    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter item description: ")
    val description = readlnOrNull()?.trim() ?: ""
    if (description.isEmpty()) {
        println("Error: Item description cannot be empty!")
        return
    }

    print("Enter location: ")
    val location = readlnOrNull()?.trim() ?: ""
    if (location.isEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    val item = NonInventoryItem(name, number, description, location)
    try {
        warehouse.addItem(item)
    } catch (e: ItemAlreadyExistsException) {
        println("Error: ${e.message}")
    }
}

fun addPerishableItem(warehouse: WarehouseManager) {
    println("\n--- Add Perishable Item ---")

    print("Enter item name: ")
    val name = readlnOrNull()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Error: Item name cannot be empty!")
        return
    }

    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter item description: ")
    val description = readlnOrNull()?.trim() ?: ""
    if (description.isEmpty()) {
        println("Error: Item description cannot be empty!")
        return
    }

    print("Enter quantity: ")
    val quantity = InventoryItem.parseQuantity(readlnOrNull())
    if (quantity == null) {
        println("Error: Quantity must be an integer >= ${InventoryItem.MIN_QUANTITY}!")
        return
    }

    print("Enter location: ")
    val location = readlnOrNull()?.trim() ?: ""
    if (location.isEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    print("Enter expiration date (YYYY-MM-DD): ")
    val dateInput = readlnOrNull()?.trim() ?: ""
    val expirationDate = try {
        LocalDate.parse(dateInput)
    } catch (_: Exception) {
        println("Error: Invalid date format! Please use YYYY-MM-DD format.")
        return
    }

    val item = PerishableItem(name, number, description, quantity, location, expirationDate)
    try {
        warehouse.addItem(item)
    } catch (e: ItemAlreadyExistsException) {
        println("Error: ${e.message}")
    }
}

fun addNonPerishableItem(warehouse: WarehouseManager) {
    println("\n--- Add Non-Perishable Item ---")

    print("Enter item name: ")
    val name = readlnOrNull()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Error: Item name cannot be empty!")
        return
    }

    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter item description: ")
    val description = readlnOrNull()?.trim() ?: ""
    if (description.isEmpty()) {
        println("Error: Item description cannot be empty!")
        return
    }

    print("Enter quantity: ")
    val quantity = InventoryItem.parseQuantity(readlnOrNull())
    if (quantity == null) {
        println("Error: Quantity must be an integer >= ${InventoryItem.MIN_QUANTITY}!")
        return
    }

    print("Enter location: ")
    val location = readlnOrNull()?.trim() ?: ""
    if (location.isEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    print("Enter shelf life (e.g., 'Indefinite', '2 years'): ")
    val shelfLife = readlnOrNull()?.trim()
    if (shelfLife.isNullOrEmpty()) {
        println("Error: Shelf life cannot be empty!")
        return
    }

    val item = NonPerishableItem(name, number, description, quantity, location, shelfLife)
    try {
        warehouse.addItem(item)
    } catch (e: ItemAlreadyExistsException) {
        println("Error: ${e.message}")
    }
}

fun addHazardousItem(warehouse: WarehouseManager) {
    println("\n--- Add Hazardous Item ---")

    print("Enter item name: ")
    val name = readlnOrNull()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Error: Item name cannot be empty!")
        return
    }

    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter item description: ")
    val description = readlnOrNull()?.trim() ?: ""
    if (description.isEmpty()) {
        println("Error: Item description cannot be empty!")
        return
    }

    print("Enter quantity: ")
    val quantity = InventoryItem.parseQuantity(readlnOrNull())
    if (quantity == null) {
        println("Error: Quantity must be an integer >= ${InventoryItem.MIN_QUANTITY}!")
        return
    }

    print("Enter location: ")
    val location = readlnOrNull()?.trim() ?: ""
    if (location.isEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    val hazardTypes = HazardousStorage.listHazardTypes()
    println("Select hazard class:")
    hazardTypes.forEachIndexed { index, type ->
        println("${index + 1}. ${type.label} - ${type.description}")
    }
    print("Enter option (1-${hazardTypes.size}): ")
    val hazardSelection = readlnOrNull()?.toIntOrNull()
    val selectedType = hazardSelection?.let { HazardousStorage.findBySelection(it) }
    if (selectedType == null) {
        println("Error: Invalid hazard class selection!")
        return
    }

    print("Enter safety requirements (leave empty to use default): ")
    val safetyRequirementsInput = readlnOrNull()?.trim()
    val safetyRequirements = if (safetyRequirementsInput.isNullOrEmpty()) {
        selectedType.defaultSafetyRequirements
    } else safetyRequirementsInput

    val hazardCategory = try {
        HazardCategory.valueOf(selectedType.label.uppercase())
    } catch (_: IllegalArgumentException) {
        println("Error: Invalid hazard category derived from selection.")
        return
    }

    val item = HazardousItem(
        name,
        number,
        description,
        quantity,
        location,
        hazardCategory,
        safetyRequirements
    )
    try {
        warehouse.addItem(item)
    } catch (e: ItemAlreadyExistsException) {
        println("Error: ${e.message}")
    }
}

fun removeItem(warehouse: WarehouseManager) {
    println("\n--- Remove Item ---")
    print("Enter item number to remove: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }
    try {
        warehouse.removeItem(number)
    } catch (e: ItemNotFoundException) {
        println("Error: ${e.message}")
    }
}

fun updateQuantity(warehouse: WarehouseManager) {
    println("\n--- Update Item Quantity ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter new quantity: ")
    val quantity = InventoryItem.parseQuantity(readlnOrNull())
    if (quantity == null) {
        println("Error: Quantity must be an integer >= ${InventoryItem.MIN_QUANTITY}!")
        return
    }

    try {
        warehouse.updateQuantity(number, quantity)
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }
}

fun updateLocation(warehouse: WarehouseManager) {
    println("\n--- Update Item Location ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter new location: ")
    val newLocation = readlnOrNull()?.trim()
    if (newLocation.isNullOrEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    try {
        warehouse.updateLocation(number, newLocation)
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }
}

fun searchItem(warehouse: WarehouseManager) {
    println("\n--- Search Item by Number ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    try {
        warehouse.searchItem(number)
    } catch (e: ItemNotFoundException) {
        println("Error: ${e.message}")
    }
}

fun searchByName(warehouse: WarehouseManager) {
    println("\n--- Search Items by Name ---")
    print("Enter search term: ")
    val searchTerm = readlnOrNull()?.trim()
    if (searchTerm.isNullOrEmpty()) {
        println("Error: Search term cannot be empty!")
        return
    }

    warehouse.searchByName(searchTerm)
}

fun searchByLocation(warehouse: WarehouseManager) {
    println("\n--- Search Items by Location ---")
    print("Enter location: ")
    val location = readlnOrNull()?.trim()
    if (location.isNullOrEmpty()) {
        println("Error: Location cannot be empty!")
        return
    }

    warehouse.searchByLocation(location)
}

fun updateExpirationDate(warehouse: WarehouseManager) {
    println("\n--- Update Expiration Date ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter new expiration date (YYYY-MM-DD): ")
    val dateInput = readlnOrNull()?.trim()
    if (dateInput.isNullOrEmpty()) {
        println("Error: Date cannot be empty!")
        return
    }

    val expirationDate = try {
        LocalDate.parse(dateInput)
    } catch (_: Exception) {
        println("Error: Invalid date format! Please use YYYY-MM-DD format.")
        return
    }

    try {
        warehouse.updateExpirationDate(number, expirationDate)
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }
}

fun updateShelfLife(warehouse: WarehouseManager) {
    println("\n--- Update Shelf Life ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    print("Enter new shelf life: ")
    val shelfLife = readlnOrNull()?.trim()
    if (shelfLife.isNullOrEmpty()) {
        println("Error: Shelf life cannot be empty!")
        return
    }

    try {
        warehouse.updateShelfLife(number, shelfLife)
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }
}

fun updateHazardInfo(warehouse: WarehouseManager) {
    println("\n--- Update Hazard Information ---")
    print("Enter item number: ")
    val number = readlnOrNull()?.toIntOrNull()
    if (number == null || number <= 0) {
        println("Error: Item number must be a positive integer!")
        return
    }

    val hazardTypes = HazardousStorage.listHazardTypes()
    println("Select new hazard class:")
    hazardTypes.forEachIndexed { index, type ->
        println("${index + 1}. ${type.label} - ${type.description}")
    }
    print("Enter option (1-${hazardTypes.size}): ")
    val hazardSelection = readlnOrNull()?.toIntOrNull()
    val selectedType = hazardSelection?.let { HazardousStorage.findBySelection(it) }
    if (selectedType == null) {
        println("Error: Invalid hazard class selection!")
        return
    }
    val hazardClass = HazardCategory.valueOf(selectedType.label.uppercase())

    print("Enter new safety requirements: ")
    val safetyRequirements = readlnOrNull()?.trim()
    if (safetyRequirements.isNullOrEmpty()) {
        println("Error: Safety requirements cannot be empty!")
        return
    }

    try {
        warehouse.updateHazardInfo(number, hazardClass, safetyRequirements)
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }
}

