package Objects

import com.example.varosivandor.models.Place

class City(
        Name:String,
        Description: String,
        Longitude: Double,
        Latitude: Double,
        val Image: String,
        val Attractions: List<Attraction>
        ): Place(
            Name,
            Description,
            Longitude,
            Latitude) {



}