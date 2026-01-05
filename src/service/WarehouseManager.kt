package service

import model.*

class WarehouseManager : Warehouse {
    private val items = mutableListOf<Item>()

    override fun addItem(item: Item) {
        if (items.any { it.getItemNumber() == item.getItemNumber() }) {
            throw ItemAlreadyExistsException("Item with number ${item.getItemNumber()} already exists")
        }
        items.add(item)
        println("Added: ${item.getItemName()} (Item #${item.getItemNumber()})")
    }

    override fun removeItem(itemNumber: Int) {
        val item = items.find { it.getItemNumber() == itemNumber }
        if (item != null) {
            items.remove(item)
            println("Removed: ${item.getItemName()} (Item #$itemNumber)")
        } else {
            throw ItemNotFoundException("Item #$itemNumber not found")
        }
    }

    override fun updateQuantity(itemNumber: Int, newQuantity: Int) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        if (item is InventoryItem) {
            item.setQuantity(newQuantity)
            println("Updated Item #$itemNumber quantity to $newQuantity")
        } else {
            throw InvalidItemTypeException("Item #$itemNumber is not an inventory item")
        }
    }

    fun updateLocation(itemNumber: Int, newLocation: String) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        when (item) {
            is InventoryItem -> {
                item.setLocation(newLocation)
                println("Location updated successfully for ${item.getItemName()}!")
            }
            is NonInventoryItem -> {
                item.setLocation(newLocation)
                println("Location updated successfully for ${item.getItemName()}!")
            }
            else -> throw InvalidItemTypeException("Item #$itemNumber does not support location updates")
        }
    }

    fun listAllItems() {
        println("\n=== Warehouse Inventory ===")
        if (items.isEmpty()) {
            println("No items in warehouse")
            return
        }
        items.forEach { item ->
            when (item) {
                is PerishableItem -> {
                    val status = if (item.isExpired()) " [EXPIRED]" else " [Expires in ${item.daysUntilExpiration()} days]"
                    println("${item.getItemName()} (#${item.getItemNumber()}) - Qty: ${item.getQuantity()}, Location: ${item.getLocation()}$status [Perishable]")
                }
                is HazardousItem -> println("${item.getItemName()} (#${item.getItemNumber()}) - Qty: ${item.getQuantity()}, Location: ${item.getLocation()}, Class: ${item.getHazardClass()} [Hazardous]")
                is NonPerishableItem -> println("${item.getItemName()} (#${item.getItemNumber()}) - Qty: ${item.getQuantity()}, Location: ${item.getLocation()}, Shelf Life: ${item.getShelfLife()} [Non-Perishable]")
                is InventoryItem -> println("${item.getItemName()} (#${item.getItemNumber()}) - Qty: ${item.getQuantity()}, Location: ${item.getLocation()}")
                is NonInventoryItem -> println("${item.getItemName()} (#${item.getItemNumber()}) - Location: ${item.getLocation()} [Non-Inventory]")
            }
        }
    }

    fun searchItem(itemNumber: Int) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        println("\n--- Item Found ---")
            println("Name: ${item.getItemName()}")
            println("Number: ${item.getItemNumber()}")
            println("Description: ${item.getItemDescription()}")
            when (item) {
                is PerishableItem -> {
                    println("Type: Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Expiration Date: ${item.getExpirationDate()}")
                    val status = if (item.isExpired()) "EXPIRED" else "Valid (${item.daysUntilExpiration()} days remaining)"
                    println("Status: $status")
                }
                is HazardousItem -> {
                    println("Type: Hazardous Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Hazard Class: ${item.getHazardClass()}")
                    println("Safety Requirements: ${item.getSafetyRequirements()}")
                }
                is NonPerishableItem -> {
                    println("Type: Non-Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Shelf Life: ${item.getShelfLife()}")
                }
                is InventoryItem -> {
                    println("Type: Inventory Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                }
                is NonInventoryItem -> {
                    println("Type: Non-Inventory Item")
                    println("Location: ${item.getLocation()}")
                }
            }
    }

    fun searchByName(searchTerm: String) {
        println("\n=== Search Results for Name: '$searchTerm' ===")
        val results = items.filter { it.getItemName().contains(searchTerm, ignoreCase = true) }

        if (results.isEmpty()) {
            println("No items found matching '$searchTerm'")
            return
        }

        println("Found ${results.size} item(s):")
        results.forEach { item ->
            println("\n--- Item ---")
            println("Name: ${item.getItemName()}")
            println("Number: ${item.getItemNumber()}")
            println("Description: ${item.getItemDescription()}")
            when (item) {
                is PerishableItem -> {
                    println("Type: Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Expiration Date: ${item.getExpirationDate()}")
                    val status = if (item.isExpired()) "EXPIRED" else "Valid (${item.daysUntilExpiration()} days remaining)"
                    println("Status: $status")
                }
                is HazardousItem -> {
                    println("Type: Hazardous Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Hazard Class: ${item.getHazardClass()}")
                }
                is NonPerishableItem -> {
                    println("Type: Non-Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Shelf Life: ${item.getShelfLife()}")
                }
                is InventoryItem -> {
                    println("Type: Inventory Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                }
                is NonInventoryItem -> {
                    println("Type: Non-Inventory Item")
                    println("Location: ${item.getLocation()}")
                }
            }
        }
    }

    fun searchByLocation(location: String) {
        println("\n=== Search Results for Location: '$location' ===")
        val results = items.filter { item ->
            when (item) {
                is InventoryItem -> item.getLocation().contains(location, ignoreCase = true)
                is NonInventoryItem -> item.getLocation().contains(location, ignoreCase = true)
                else -> false
            }
        }

        if (results.isEmpty()) {
            println("No items found in location '$location'")
            return
        }

        println("Found ${results.size} item(s):")
        results.forEach { item ->
            println("\n--- Item ---")
            println("Name: ${item.getItemName()}")
            println("Number: ${item.getItemNumber()}")
            println("Description: ${item.getItemDescription()}")
            when (item) {
                is PerishableItem -> {
                    println("Type: Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Expiration Date: ${item.getExpirationDate()}")
                    val status = if (item.isExpired()) "EXPIRED" else "Valid (${item.daysUntilExpiration()} days remaining)"
                    println("Status: $status")
                }
                is HazardousItem -> {
                    println("Type: Hazardous Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Hazard Class: ${item.getHazardClass()}")
                }
                is NonPerishableItem -> {
                    println("Type: Non-Perishable Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                    println("Shelf Life: ${item.getShelfLife()}")
                }
                is InventoryItem -> {
                    println("Type: Inventory Item")
                    println("Quantity: ${item.getQuantity()}")
                    println("Location: ${item.getLocation()}")
                }
                is NonInventoryItem -> {
                    println("Type: Non-Inventory Item")
                    println("Location: ${item.getLocation()}")
                }
            }
        }
    }

    fun updateExpirationDate(itemNumber: Int, newExpirationDate: java.time.LocalDate) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        if (item is PerishableItem) {
            item.setExpirationDate(newExpirationDate)
            println("Updated expiration date for ${item.getItemName()} to $newExpirationDate")
        } else {
            throw InvalidItemTypeException("Item #$itemNumber is not a perishable item")
        }
    }

    fun updateShelfLife(itemNumber: Int, newShelfLife: String) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        if (item is NonPerishableItem) {
            item.setShelfLife(newShelfLife)
            println("Updated shelf life for ${item.getItemName()} to '$newShelfLife'")
        } else {
            throw InvalidItemTypeException("Item #$itemNumber is not a non-perishable item")
        }
    }

    fun updateHazardInfo(itemNumber: Int, newHazardClass: HazardCategory, newSafetyRequirements: String) {
        val item = items.find { it.getItemNumber() == itemNumber }
            ?: throw ItemNotFoundException("Item #$itemNumber not found")

        if (item is HazardousItem) {
            item.setHazardClass(newHazardClass)
            item.setSafetyRequirements(newSafetyRequirements)
            println("Updated hazard information for ${item.getItemName()}")
            println("New Hazard Class: $newHazardClass")
            println("New Safety Requirements: $newSafetyRequirements")
        } else {
            throw InvalidItemTypeException("Item #$itemNumber is not a hazardous item")
        }
    }
}
