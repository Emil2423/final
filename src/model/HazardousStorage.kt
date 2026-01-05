package model

object HazardousStorage {
    private val hazardTypes = listOf(
        HazardType(
            label = "Flammable",
            description = "Liquids, gases, or solids that ignite easily.",
            defaultSafetyRequirements = "Store in flame-proof cabinets and keep away from ignition sources."
        ),
        HazardType(
            label = "Corrosive",
            description = "Acids or bases that can corrode materials or skin.",
            defaultSafetyRequirements = "Use corrosion-resistant containers and wear protective gloves and goggles."
        ),
        HazardType(
            label = "Toxic",
            description = "Substances harmful or fatal if inhaled or ingested.",
            defaultSafetyRequirements = "Ensure proper ventilation and use respirators when handling."
        ),
        HazardType(
            label = "Explosive",
            description = "Materials that can detonate under certain conditions.",
            defaultSafetyRequirements = "Keep away from heat, sparks, and impact; store in reinforced lockers."
        )
    )

    fun listHazardTypes(): List<HazardType> = hazardTypes

    fun findBySelection(selection: Int): HazardType? = hazardTypes.getOrNull(selection - 1)
}
