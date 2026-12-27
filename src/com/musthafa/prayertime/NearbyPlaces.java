package com.musthafa.prayertime;

/**
 * The places offered in the location picker, so he never has to type.
 *
 * Grouped the way he walks them, and alphabetical inside each group: the towns of Malappuram
 * district, then the rest of Kerala, then the big cities of India, then Makkah and Madinah, then a
 * spread of cities across the world. Every row reads the town, then its district or state, then the
 * country, so two towns of one name can be told apart by hearing them.
 *
 * The coordinates are town centres, looked up from Open-Meteo's place search and OpenStreetMap.
 */
public class NearbyPlaces {

    public static final String[] NAMES = {
            "Edappal",
            "Kondotty",
            "Kottakkal",
            "Kuttippuram",
            "Malappuram",
            "Manjeri",
            "Nilambur",
            "Perinthalmanna",
            "Ponnani",
            "Thavanur",
            "Tirur",
            "Tirurangadi",
            "Valanchery",
            "Alappuzha",
            "Aluva",
            "Cherpu",
            "Ernakulam",
            "Guruvayur",
            "Idukki",
            "Kalpetta",
            "Kannur",
            "Kasaragod",
            "Kochi",
            "Kollam",
            "Kottayam",
            "Kozhikode",
            "Kunnamkulam",
            "Palakkad",
            "Pathanamthitta",
            "Thiruvananthapuram",
            "Thrissur",
            "Wadakkanchery",
            "Ahmedabad",
            "Bengaluru",
            "Bhopal",
            "Chennai",
            "Delhi",
            "Guwahati",
            "Hyderabad",
            "Jaipur",
            "Kolkata",
            "Lucknow",
            "Mumbai",
            "Patna",
            "Pune",
            "Srinagar",
            "Makkah",
            "Madinah",
            "Abu Dhabi",
            "Beijing",
            "Berlin",
            "Cairo",
            "Colombo",
            "Dhaka",
            "Doha",
            "Dubai",
            "Istanbul",
            "Jakarta",
            "Jeddah",
            "Johannesburg",
            "Karachi",
            "Kuala Lumpur",
            "Kuwait City",
            "Lahore",
            "London",
            "Manama",
            "Moscow",
            "Muscat",
            "Nairobi",
            "New York",
            "Paris",
            "Riyadh",
            "Singapore",
            "Sydney",
            "Tokyo",
            "Toronto",
    };

    public static final String[] PLACES = {
            "Edappal, Malappuram, Kerala",
            "Kondotty, Malappuram, Kerala",
            "Kottakkal, Malappuram, Kerala",
            "Kuttippuram, Malappuram, Kerala",
            "Malappuram, Malappuram, Kerala",
            "Manjeri, Malappuram, Kerala",
            "Nilambur, Malappuram, Kerala",
            "Perinthalmanna, Malappuram, Kerala",
            "Ponnani, Malappuram, Kerala",
            "Thavanur, Malappuram, Kerala",
            "Tirur, Malappuram, Kerala",
            "Tirurangadi, Malappuram, Kerala",
            "Valanchery, Malappuram, Kerala",
            "Alappuzha, Kerala",
            "Aluva, Ernakulam, Kerala",
            "Cherpu, Thrissur, Kerala",
            "Ernakulam, Kerala",
            "Guruvayur, Thrissur, Kerala",
            "Idukki, Kerala",
            "Kalpetta, Wayanad, Kerala",
            "Kannur, Kerala",
            "Kasaragod, Kerala",
            "Kochi, Kerala",
            "Kollam, Kerala",
            "Kottayam, Kerala",
            "Kozhikode, Kerala",
            "Kunnamkulam, Thrissur, Kerala",
            "Palakkad, Kerala",
            "Pathanamthitta, Kerala",
            "Thiruvananthapuram, Kerala",
            "Thrissur, Kerala",
            "Wadakkanchery, Thrissur, Kerala",
            "Ahmedabad, Gujarat, India",
            "Bengaluru, Karnataka, India",
            "Bhopal, Madhya Pradesh, India",
            "Chennai, Tamil Nadu, India",
            "Delhi, India",
            "Guwahati, Assam, India",
            "Hyderabad, Telangana, India",
            "Jaipur, Rajasthan, India",
            "Kolkata, West Bengal, India",
            "Lucknow, Uttar Pradesh, India",
            "Mumbai, Maharashtra, India",
            "Patna, Bihar, India",
            "Pune, Maharashtra, India",
            "Srinagar, Jammu and Kashmir, India",
            "Makkah, Saudi Arabia",
            "Madinah, Saudi Arabia",
            "Abu Dhabi, United Arab Emirates",
            "Beijing, China",
            "Berlin, Germany",
            "Cairo, Egypt",
            "Colombo, Sri Lanka",
            "Dhaka, Bangladesh",
            "Doha, Qatar",
            "Dubai, United Arab Emirates",
            "Istanbul, Türkiye",
            "Jakarta, Indonesia",
            "Jeddah, Saudi Arabia",
            "Johannesburg, South Africa",
            "Karachi, Pakistan",
            "Kuala Lumpur, Malaysia",
            "Kuwait City, Kuwait",
            "Lahore, Pakistan",
            "London, United Kingdom",
            "Manama, Bahrain",
            "Moscow, Russia",
            "Muscat, Oman",
            "Nairobi, Kenya",
            "New York, United States",
            "Paris, France",
            "Riyadh, Saudi Arabia",
            "Singapore, Singapore",
            "Sydney, Australia",
            "Tokyo, Japan",
            "Toronto, Canada",
    };

    public static final double[] LAT = {
            10.7834, 11.1423, 11.0009, 10.8425, 11.0420, 11.1202, 11.2727, 10.9761,
            10.7669, 10.8072, 10.9137, 11.0432, 10.8878, 9.4900, 10.1076, 10.4313,
            9.9671, 10.5943, 9.8500, 11.6103, 11.8675, 12.4984, 9.9399, 8.8811,
            9.5869, 11.2480, 10.6467, 10.7732, 9.2667, 8.4855, 10.5167, 10.6028,
            23.0258, 12.9719, 23.2547, 13.0878, 28.6519, 26.1844, 17.3840, 26.9196,
            22.5626, 26.8393, 19.0728, 25.5941, 18.5196, 34.0857, 21.4266, 24.4686,
            24.4512, 39.9075, 52.5244, 30.0626, 6.9355, 23.7104, 25.2855, 25.0772,
            41.0138, -6.2146, 21.4901, -26.2023, 24.8608, 3.1412, 29.3670, 31.5580,
            51.5085, 26.2279, 55.7520, 23.5841, -1.2833, 40.7143, 48.8534, 24.6877,
            1.2897, -33.8678, 35.6895, 43.6533,
    };

    public static final double[] LON = {
            76.0079, 75.9657, 76.0062, 76.0308, 76.0815, 76.1200, 76.2257, 76.2255,
            75.9252, 76.0038, 75.9212, 75.9234, 76.0732, 76.3264, 76.3516, 76.1990,
            76.2904, 76.0411, 76.9667, 76.0828, 75.3576, 74.9896, 76.2602, 76.5847,
            76.5213, 75.7804, 76.0670, 76.6537, 76.7833, 76.9492, 76.2167, 76.2026,
            72.5873, 77.5937, 77.4029, 80.2785, 77.2315, 91.7458, 78.4564, 75.7878,
            88.3630, 80.9231, 72.8826, 85.1356, 73.8554, 74.8055, 39.8256, 39.6142,
            54.3970, 116.3972, 13.4105, 31.2497, 79.8487, 90.4074, 51.5310, 55.3093,
            28.9497, 106.8451, 39.1862, 28.0436, 67.0104, 101.6865, 47.9743, 74.3507,
            -0.1257, 50.5857, 37.6178, 58.4078, 36.8167, -74.0060, 2.3488, 46.7219,
            103.8501, 151.2073, 139.6917, -79.3839,
    };

    public static int count() {
        return NAMES.length;
    }

    public static String full(int i) {
        return i >= 0 && i < PLACES.length ? PLACES[i] : "";
    }

    public static String name(int i) {
        return i >= 0 && i < NAMES.length ? NAMES[i] : "";
    }

    public static double lat(int i) {
        return i >= 0 && i < LAT.length ? LAT[i] : 0;
    }

    public static double lon(int i) {
        return i >= 0 && i < LON.length ? LON[i] : 0;
    }
}
