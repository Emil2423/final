package model

class HazardousItem(
    itemName: String,
    itemNumber: Int,
    itemDescription: String,
    quantity: Int,
    location: String,
    private var hazardClass: HazardCategory,
    private var safetyRequirements: String
) : InventoryItem(itemName, itemNumber, itemDescription, quantity, location) {

    fun getHazardClass(): HazardCategory = hazardClass

    fun setHazardClass(newHazardClass: HazardCategory) {
        hazardClass = newHazardClass
    }

    fun getSafetyRequirements(): String = safetyRequirements

    fun setSafetyRequirements(newSafetyRequirements: String) {
        safetyRequirements = newSafetyRequirements
    }
}
