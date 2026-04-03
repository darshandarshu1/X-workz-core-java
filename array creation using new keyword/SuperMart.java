class SuperMart {
    public static String[] searchBrandByProduct(String productName) {
        if (productName=="biscuit") {
            String biscuitBrand[] = {
                "Moms Magic", "Parle-G", "Oreo", "Bourbon", "Hide & Seek",
                "Good Day", "Treat", "Krackjack", "Jim Jam", "Tiger",
                "Marie Gold", "50-50", "NutriChoice", "Milk Bikis", "Little Hearts",
                "Digestive", "Nice", "Fab!", "Perk Biscuit", "Choco Fills",
                "Happy Happy", "Snacker", "Energy Biscuit", "Classic", "Premium",
                "Golden Delight", "Sweet Bite", "Crunchy", "Butter Biscuit", "Salted"
            };
            return biscuitBrand;
        }

        if (productName=="chocolate") {
            String chocolateBrand[] = {
                "Dairy Milk", "KitKat", "Perk", "Munch", "5 Star",
                "Milkybar", "Bournville", "Temptations", "Galaxy", "Snickers",
                "Mars", "Ferrero Rocher", "Toblerone", "Lindt", "Hershey’s",
                "Nestle Classic", "Amul Chocolate", "Campco", "Candyman", "Chocopie",
                "BarOne", "Choco Delight", "Choco Fantasy", "Choco Treat", "Choco Bliss",
                "Choco Heaven", "Choco Crunch", "Choco Bite", "Choco Joy", "Choco Magic"
            };
            return chocolateBrand;
        }

        if (productName=="soap") {
            String soapBrand[] = {
                "Dove", "Lux", "Pears", "Lifebuoy", "Dettol",
                "Cinthol", "Fiama", "Himalaya", "Medimix", "Santoor",
                "Nivea", "Palmolive", "Johnson’s Baby Soap", "Ayush", "Godrej No.1",
                "Wild Stone", "Park Avenue", "Yardley", "Old Spice", "Irish Spring",
                "Camay", "Imperial Leather", "Olay", "Neutrogena", "Cetaphil",
                "Aveeno", "Sebamed", "Biotique", "Khadi", "Forest Essentials"
            };
            return soapBrand;
        }

        if (productName == "shampoo") {
            String brands[] = {"Clinic Plus", "Pantene", "Sunsilk", "Head & Shoulders", "Dove",
        "Tresemme", "Loreal Paris", "Garnier Fructis", "Himalaya", "Meera",
        "Chik", "Vatika", "WOW Skin Science", "Biotique", "Khadi Natural",
        "Mamaearth", "Indulekha", "Nyle", "Clinic All Clear", "Rejoice",
        "Fiama", "Ayush", "Patanjali Kesh Kanti", "Forest Essentials",
        "Sebamed", "Matrix", "Wella", "Schwarzkopf", "Herbal Essences",
        "Johnson’s Baby Shampoo"};
            return brands;
        }

        if (productName == "toothpaste") {
            String brands[] = {"Colgate", "Closeup", "Pepsodent", "Sensodyne", "Dabur Red",
        "Meswak", "Patanjali Dant Kanti", "Oral-B", "Vicco Vajradanti",
        "Himalaya Complete Care", "Promise", "Anchor", "Babool",
        "Amway Glister", "Aquafresh", "Crest", "Parodontax",
        "Colgate MaxFresh", "Colgate Strong Teeth", "Colgate Total",
        "Closeup Ever Fresh", "Pepsodent Germicheck",
        "Sensodyne Rapid Relief", "Sensodyne Repair & Protect",
        "Himalaya Sparkling White", "Dabur Meswak Complete",
        "Oral-B Pro Health", "Vicco Sugar Free", "Anchor White", "Babool Neem"};
            return brands;
        }

        if (productName == "toothbrush") {
            String brands[] = {"Oral-B", "Colgate", "Sensodyne", "Pepsodent", "Closeup",
        "Anchor", "Promise", "Aquafresh", "Dabur", "Vicco",
        "Himalaya", "Patanjali", "Amway Glister", "Reach", "Jordan",
        "Dr. Morepen", "Thermoseal", "Trisa", "Perfora", "Rustic Art",
        "Bentodent", "Oral-B Pro Health", "Colgate ZigZag",
        "Colgate Slim Soft", "Sensodyne Sensitive",
        "Pepsodent Complete Care", "Oral-B Indicator",
        "Colgate Super Flexi", "Sensodyne Deep Clean",
        "Oral-B CrossAction"};
            return brands;
        }

        if (productName == "rice") {
            String brands[] = {"India Gate", "Daawat", "Fortune", "Kohinoor", "Lal Qilla",
        "Aashirvaad", "Patanjali", "BB Royal", "24 Mantra Organic",
        "Organic Tattva", "Unity", "Sona Masoori", "Amira", "Royal",
        "Aeroplane", "Double Horse", "India Crown", "Shakti Bhog",
        "NatureLand", "Farm Gate", "Mother's Choice", "Fortune Rozana",
        "Daawat Rozana", "Kohinoor Charminar", "BB Popular",
        "Sri Lalitha", "Green World", "Eco Life", "Healthy Harvest",
        "Premium Choice"};
            return brands;
        }

        if (productName == "oil") {
            String brands[] = {  "Fortune", "Saffola", "Sunpure", "Dhara", "Gemini",
        "Freedom", "Gold Winner", "Sundrop", "Nature Fresh",
        "Engine", "VVD Gold", "Idhayam", "Aadhar", "Patanjali",
        "24 Mantra Organic", "Organic Tattva", "Oleev", "Nutrela",
        "Emami Healthy & Tasty", "Gokul", "Healthy Harvest",
        "Farm Naturelle", "Figaro", "Borges", "Del Monte",
        "Leonardo", "Disano", "Oleora", "Annapurna", "Premium Gold"};
            return brands;
        }

        if (productName == "milk") {
            String brands[] = {"Amul", "Nandini", "Mother Dairy", "Aavin", "Heritage",
        "Milky Mist", "Dodla", "Nestle Everyday", "Britannia Milk",
        "Parag Milk", "Gokul", "Akshayakalpa", "Country Delight",
        "Vijaya", "Saras", "Verka", "Sudha", "Warana", "Dynamix",
        "Schreiber Dynamix", "Jersey Milk", "Pride of Cows",
        "Namaste India", "Nova Dairy", "Thirumala Milk",
        "Kwality", "Reliance Dairy", "Fresh and Pure",
        "Farm Fresh", "Happy Milk"};
            return brands;
        }

        if (productName == "curd") {
            String brands[] = {"Nandini", "Amul", "Milky Mist", "Mother Dairy", "Heritage",
        "Dodla", "Aavin", "Nestle", "Britannia", "Country Delight",
        "Akshayakalpa", "Gokul", "Vijaya", "Saras", "Verka",
        "Sudha", "Warana", "Thirumala", "Nova Dairy", "Namaste India",
        "Pride of Cows", "Reliance Dairy", "Fresh and Pure",
        "Farm Fresh", "Happy Milk", "Schreiber Dynamix",
        "Jersey", "Parag", "Creamline", "Daily Fresh"};
            return brands;
        }

        if (productName == "butter") {
            String brands[] = {"Amul", "Nandini", "Britannia", "Mother Dairy", "Milky Mist",
        "Heritage", "Dodla", "Aavin", "Gokul", "Saras",
        "Verka", "Warana", "Vijaya", "Nova Dairy", "Country Delight",
        "Akshayakalpa", "Pride of Cows", "Parag", "Schreiber Dynamix",
        "Jersey", "Thirumala", "Nestle", "President", "Lurpak",
        "Anchor", "Devondale", "Daily Fresh", "Farm Fresh",
        "Happy Cow", "Pure Gold"};
            return brands;
        }

        if (productName == "cheese") {
            String brands[] = {"Amul", "Britannia", "Go Cheese", "Mother Dairy", "Milky Mist",
        "Heritage", "Dodla", "Aavin", "Gokul", "Saras",
        "Verka", "Warana", "Vijaya", "Nova Dairy", "Country Delight",
        "Akshayakalpa", "Pride of Cows", "Parag", "Schreiber Dynamix",
        "Jersey", "Thirumala", "Nestle", "President", "Laughing Cow",
        "Anchor", "Kraft", "Arla", "Daily Fresh", "Farm Fresh",
        "Happy Cow"};
            return brands;
        }

        if (productName == "tea") {
            String brands[] = {"Tata Tea", "Red Label", "Brooke Bond", "Taj Mahal", "Tetley",
        "Wagh Bakri", "Society Tea", "3 Roses", "AVT Tea", "Girnar",
        "Lipton", "Typhoo", "Organic India", "Twinings",
        "Tetley Green Tea", "Tata Gold", "Brooke Bond Taaza",
        "Red Label Natural Care", "Society Masala Tea",
        "Wagh Bakri Premium", "Girnar Masala Tea",
        "Lipton Yellow Label", "Typhoo Green Tea",
        "Organic India Tulsi Tea", "Twinings English Breakfast",
        "AVT Premium", "Tata Agni", "Brooke Bond Taj Mahal Gold",
        "Society Leaf Tea", "Premium Choice Tea"};
            return brands;
        }

        if (productName == "coffee") {
            String brands[] = {"Nescafe", "Bru", "Continental", "Tata Coffee", "Davidoff",
        "Sleepy Owl", "Rage Coffee", "Country Bean", "Blue Tokai",
        "Levista", "Cothas", "Narasu's", "Leo Coffee", "Lavazza",
        "Starbucks", "Costa Coffee", "CCD", "Seven Beans",
        "Third Wave Coffee", "Bayar's Coffee", "Sidapur",
        "Flying Squirrel", "Araku Coffee", "Black Baza",
        "Slay Coffee", "Bevzilla", "Colombian Brew",
        "Classic Coffee", "Premium Gold Coffee", "Daily Fresh Coffee"
    };
            return brands;
        }

        if (productName == "salt") {
            String brands[] = { "Tata Salt", "Aashirvaad", "Catch", "Captain Cook", "Annapurna",
        "Saffola Salt", "Naturel", "Nirma Shudh", "i-Shakti", "Patanjali",
        "Organic Tattva", "24 Mantra Organic", "Keya", "Urban Platter",
        "NutraBay", "Himalayan Pink Salt", "Sendha Namak", "Sambhar Salt",
        "Tata Rock Salt", "Catch Rock Salt", "Aashirvaad Rock Salt",
        "Naturel Low Sodium", "Saffola Low Sodium", "Organic India Salt",
        "BB Royal Salt", "Pure and Sure", "Healthy Alternatives",
        "Eco Life Salt", "Premium Choice Salt", "Daily Fresh Salt"};
            return brands;
        }

        if (productName == "sugar") {
            String brands[] = {"Madhur", "Dhampur", "Trust", "Tata Sugar", "Parry's",
        "Uttam Sugar", "Dwarikesh", "Balrampur", "Bajaj Sugar",
        "Organic Tattva", "24 Mantra Organic", "Patanjali",
        "Naturel", "BB Royal", "Aashirvaad", "Pure and Sure",
        "Healthy Alternatives", "Eco Life", "Farm Fresh",
        "Daily Fresh", "Annapurna Sugar", "Sampoorna Sugar",
        "Premium Choice Sugar", "Natural Sweet",
        "Healthy Harvest Sugar", "Green World Sugar",
        "Urban Platter Sugar", "NutraBay Sugar",
        "Organic India Sugar", "Golden Crystal Sugar"};
            return brands;
        }

        if (productName == "pen") {
            String brands[] = {"Reynolds", "Cello", "Parker", "Pilot", "Linc",
        "Flair", "Lexi", "Add Gel", "Classmate", "Montex",
        "Pierre Cardin", "Camlin", "Pentonic", "Hauser",
        "Uniball", "Faber-Castell", "Luxor", "Rotomac",
        "Hero", "Cross", "Sheaffer", "Waterman",
        "Pelikan", "Schneider", "Zebra", "Bic",
        "Paper Mate", "Staedtler", "Pentel", "Pilot V7"};
            return brands;
        }

        if (productName == "pencil") {
            String brands[] = {"Apsara", "Nataraj", "Faber-Castell", "Camlin", "Classmate",
        "DOMS", "Staedtler", "Luxor", "Maped", "Schneider",
        "Bic", "Pilot", "Pentel", "Koh-i-Noor", "Lyra",
        "Mitsubishi", "Tombow", "Derwent", "General's",
        "Paper Mate", "Crayola", "Reynolds", "Cello",
        "Flair", "Montex", "Artline", "Faber-Castell Gold",
        "Apsara Platinum", "Nataraj Neon", "Premium Choice Pencil"};
            return brands;
        }

        if (productName == "notebook") {
            String brands[] = {"Classmate", "Navneet", "Camlin", "Longbook", "Luxor",
        "Paperkraft", "Nightingale", "Solo", "Sundaram", "Mead",
        "Five Star", "Kokuyo", "Mintra", "Oddy", "Pidilite",
        "Reynolds", "Cello", "DOMS", "Faber-Castell", "Flair",
        "Montex", "Bilt", "JK Paper", "ITC Paperboards",
        "Premium Choice Notebook", "Daily Fresh Notebook",
        "Eco Life Notebook", "Smart Study Notebook",
        "Student Choice Notebook", "Golden Book"};
            return brands;
        }

        if (productName == "bag") {
            String brands[] = {"Skybags", "Wildcraft", "American Tourister", "VIP", "Safari",
        "Samsonite", "Puma", "Adidas", "Nike", "F Gear",
        "Gear", "Lavie", "Baggit", "Tommy Hilfiger", "Allen Solly",
        "Peter England", "Lenovo", "HP", "Dell", "Amazon Basics",
        "Mi", "Realme", "Targus", "Swiss Gear", "Aristocrat",
        "Priority", "President", "Urban Tribe", "Eco Life Bag",
        "Premium Choice Bag"};
            return brands;
        }

        if (productName == "bottle") {
            String brands[] = {"Milton", "Cello", "Tupperware", "Signoraware", "Borossil",
        "Prestige", "Pigeon", "CamelBak", "Nalgene", "Bisleri",
        "Aquafina", "Kinley", "Faber-Castell", "Amazon Basics",
        "Solara", "Hydro Flask", "Thermos", "Jaypee",
        "Lock & Lock", "Wonderchef", "Home Puff", "Plastic Omnium",
        "Nilkamal", "Princeware", "Pearlpet", "Vaya",
        "Eco Life Bottle", "Premium Choice Bottle",
        "Daily Fresh Bottle", "Smart Bottle"};
            return brands;
        }

        if (productName == "fan") {
            String brands[] = {"Usha", "Orient", "Havells", "Crompton", "Bajaj",
        "Khaitan", "V-Guard", "Atomberg", "Polycab",
        "Luminous", "Anchor", "Panasonic", "Philips",
        "Surya", "RR Kabel", "Goldmedal", "GM",
        "Syska", "Eveready", "Mitashi", "Kenstar",
        "Almonard", "Sameer", "Activa", "Superfan",
        "Butterfly", "Longway", "iBELL",
        "Premium Choice Fan", "Smart Air Fan"};
            return brands;
        }

        if (productName == "tv") {
            String brands[] = {"Samsung", "LG", "Sony", "Panasonic", "Philips",
        "TCL", "Mi", "OnePlus", "Realme", "Vu",
        "Onida", "Sansui", "Haier", "Hisense", "Kodak",
        "Thomson", "Motorola", "Nokia", "Sharp", "Toshiba",
        "BPL", "Weston", "Intex", "Micromax", "Acer",
        "iFFALCON", "CloudWalker", "Foxsky", "Croma",
        "Premium Choice TV"};
            return brands;
        }

        if (productName == "mobile") {
            String brands[] = {"Samsung", "Apple", "OnePlus", "Xiaomi", "Realme",
        "Vivo", "Oppo", "Motorola", "Nokia", "Google Pixel",
        "iQOO", "Poco", "Nothing", "Honor", "Huawei",
        "Asus", "Lenovo", "Infinix", "Tecno", "Micromax",
        "Lava", "Karbonn", "Sony Xperia", "HTC", "BlackBerry",
        "LG", "Panasonic", "Alcatel", "Coolpad",
        "Premium Choice Mobile"};
            return brands;
        }

        if (productName == "laptop") {
            String brands[] = {"HP", "Dell", "Lenovo", "Apple", "Asus",
        "Acer", "MSI", "Samsung", "LG", "Microsoft",
        "Razer", "Alienware", "Toshiba", "Sony", "Panasonic",
        "Huawei", "Honor", "Fujitsu", "Vaio", "Xiaomi",
        "Realme", "Avita", "Chuwi", "Dynabook", "Gigabyte",
        "Infinix", "iBall", "Micromax", "Zebronics",
        "Premium Choice Laptop"};
            return brands;
        }

        if (productName == "keyboard") {
            String brands[] = {"Logitech", "HP", "Dell", "Lenovo", "Microsoft",
        "Asus", "Razer", "Corsair", "SteelSeries", "Redragon",
        "Zebronics", "iBall", "Amkette", "Targus", "Gigabyte",
        "HyperX", "Cooler Master", "Acer", "MSI", "Apple",
        "Portronics", "Offbeat", "Lapcare", "Quantum", "Dragon War",
        "Intex", "Frontech", "Ant Esports", "Amazon Basics",
        "Premium Choice Mouse"};
            return brands;
        }

        if (productName == "mouse") {
            String brands[] = { "Logitech", "HP", "Dell", "Lenovo", "Microsoft",
        "Asus", "Acer", "MSI", "Razer", "Corsair",
        "SteelSeries", "Redragon", "HyperX", "Cooler Master", "Gigabyte",
        "Zebronics", "iBall", "Amkette", "Portronics", "Lapcare",
        "Targus", "Amazon Basics", "Ant Esports", "Dragon War", "Frontech",
        "Intex", "Quantum", "Offbeat", "Apple", "Premium Choice Mouse"};
            return brands;
        }

        if (productName == "speaker") {
            String brands[] = {"JBL", "Boat", "Sony", "Logitech", "HP",
        "Dell", "Sennheiser", "Bose", "Skullcandy", "HyperX",
        "Corsair", "Razer", "Asus", "Lenovo", "Beats",
        "Philips", "Zebronics", "iBall", "Amkette", "Portronics",
        "Realme", "OnePlus", "Noise", "Boult", "Infinity",
        "Harman Kardon", "Jabra", "AKG", "Panasonic", "Premium Choice Headset"};
            return brands;
        }

        if (productName == "headset") {
            String brands[] = {"Boat", "JBL", "Sony", "Sennheiser", "Bose",
        "Skullcandy", "Logitech", "HP", "Dell", "Asus",
        "Lenovo", "Razer", "Corsair", "HyperX", "Beats",
        "Philips", "Zebronics", "iBall", "Amkette", "Portronics",
        "Realme", "OnePlus", "Noise", "Boult", "Infinity",
        "Jabra", "AKG", "Panasonic", "Harman Kardon", "Premium Choice Headset"};
            return brands;
        }

        if (productName == "charger") {
            String brands[] = {"Samsung", "MI", "Realme", "Apple", "OnePlus",
        "Vivo", "Oppo", "Motorola", "Nokia", "Google",
        "Huawei", "Honor", "Infinix", "Tecno", "Lava",
        "Micromax", "Asus", "Lenovo", "Sony", "LG",
        "HTC", "BlackBerry", "IQOO", "Poco", "Redmi",
        "Nothing", "Meizu", "ZTE", "Coolpad", "Premium Choice Mobile"};
            return brands;
        }
		if (productName == "printer") {
    String brands[] = {"HP", "Canon", "Epson", "Brother", "Samsung", "Xerox", "Ricoh", "Lexmark", "Kyocera", "Konica Minolta", "Fujifilm", "Panasonic", "Dell", "OKI", "Sharp", "Toshiba", "Zebra", "Honeywell", "Kodak", "Pantum", "Dymo", "Roland", "Mimaki", "Mutoh", "Sato", "Brady", "Citizen", "Olivetti", "Tally Genicom", "Riso"};
    return brands;
}
		if (productName == "speaker") {
    String brands[] = {"JBL", "Sony", "Bose", "Marshall", "Logitech", "Harman Kardon", "Sonos", "Edifier", "Boat", "Zebronics", "Creative", "Klipsch", "Polk Audio", "Focal", "Kef", "Bowers & Wilkins", "Bang & Olufsen", "Denon", "Yamaha", "Onkyo", "Pioneer", "Mivi", "Portronics", "Anker", "Soundcore", "Ultimate Ears", "Tribit", "Audioengine", "Mackie", "PreSonus"};
    return brands;
}


		if (productName == "microwave") {
    String brands[] = {"LG", "Samsung", "Panasonic", "Whirlpool", "IFB", "Godrej", "Haier", "Sharp", "Kenmore", "Toshiba", "Breville", "Farberware", "Black+Decker", "Hamilton Beach", "Galanz", "Cuisinart", "Oster", "Magic Chef", "Emerson", "Dacor", "Bosch", "Miele", "Electrolux", "Beko", "Lloyd", "Voltas", "Bajaj", "Morphy Richards", "Borosil", "Croma"};
    return brands;
}


		if (productName == "vacuumcleaner") {
    String brands[] = {"Dyson", "Shark", "Bissell", "Hoover", "Miele", "iRobot", "Samsung", "LG", "Eureka Forbes", "Kent", "Panasonic", "Black+Decker", "Tineco", "Roborock", "Eufy", "Xiaomi", "Dreame", "Karcher", "Vax", "Electrolux", "Nilfisk", "Kenmore", "Dirt Devil", "Oreck", "Rainbow", "Philips", "Bosch", "Agaro", "Deerma", "Neato"};
    return brands;
}


		if (productName == "smarthome") {
    String brands[] = {"Philips Hue", "TP-Link", "Wipro", "Syska", "Mi", "Yeelight", "LIFX", "Sengled", "Wyze", "Ring", "Arlo", "Nest", "Ecobee", "August", "Yale", "Lutron", "Nanoleaf", "Govee", "Meross", "Shelly", "Sonoff", "Belkin", "Eve", "Broadlink", "D-Link", "Netatmo", "Tado", "Aqara", "Eufy", "Energizer"};
    return brands;
}


		if (productName == "gaming") {
    String brands[] = {"Sony", "Microsoft", "Nintendo", "Razer", "Logitech", "Corsair", "SteelSeries", "HyperX", "Asus ROG", "MSI", "Alienware", "Turtle Beach", "Astro", "Scuf", "Thrustmaster", "Mad Catz", "Zowie", "Glorious", "Redragon", "Cooler Master", "Cougar", "Hori", "PowerA", "PDP", "8BitDo", "Steam", "Valve", "Nvidia", "Oculus", "Pico"};
    return brands;
}


		if (productName == "monitor") {
    String brands[] = {"Dell", "LG", "Samsung", "Asus", "Acer", "HP", "BenQ", "MSI", "AOC", "ViewSonic", "Lenovo", "Gigabyte", "Philips", "Sceptre", "Viotek", "Alienware", "NEC", "Eizo", "Huawei", "Xiaomi", "Apple", "Iiyama", "Hanns-G", "Planar", "Westinghouse", "Pixio", "Monoprice", "Innocn", "Dark Matter", "Prism+"};
    return brands;
}


		if (productName == "router") {
    String brands[] = {"TP-Link", "Netgear", "Asus", "Linksys", "D-Link", "Tenda", "Mercusys", "Ubiquiti", "MikroTik", "Cisco", "Huawei", "ZTE", "Xiaomi", "Google Nest", "Eero", "Amazon", "Synology", "Buffalo", "Totolink", "Digisol", "DrayTek", "ZyXEL", "Arris", "Motorola", "Nokia", "Netis", "EnGenius", "Trendnet", "GL.iNet", "Peplink"};
    return brands;
}


		if (productName == "kitchenappliance") {
    String brands[] = {"Prestige", "Preethi", "Bajaj", "Philips", "Butterfly", "KitchenAid", "Vitamix", "Ninja", "Nutribullet", "Bosch", "Panasonic", "Kenwood", "Morphy Richards", "Usha", "Maharani", "Suja", "Glen", "Faber", "Sunflame", "Wonderchef", "Hamilton Beach", "Cuisinart", "Breville", "Oster", "Black+Decker", "Braun", "Magimix", "Smeg", "Russell Hobbs", "Beko"};
    return brands;
}

		if (productName == "grooming") {
    String brands[] = {"Philips", "Braun", "Panasonic", "Wahl", "Remington", "Mi", "Realme", "Beardo", "Ustraa", "Bombay Shaving Co", "Nova", "Syska", "Andis", "Babyliss", "Conair", "Gillette", "Schick", "Haryali", "VGR", "Kubra", "Lifelong", "Havells", "Vega", "Enzo", "Kemei", "Surker", "Flyco", "Groomiist", "Zlade", "ManCompany"};
    return brands;
}
if (productName=="soap") {
            String soapBrand[] = {
                "Dove", "Lux", "Pears", "Lifebuoy", "Dettol",
                "Cinthol", "Fiama", "Himalaya", "Medimix", "Santoor",
                "Nivea", "Palmolive", "Johnson’s Baby Soap", "Ayush", "Godrej No.1",
                "Wild Stone", "Park Avenue", "Yardley", "Old Spice", "Irish Spring",
                "Camay", "Imperial Leather", "Olay", "Neutrogena", "Cetaphil",
                "Aveeno", "Sebamed", "Biotique", "Khadi", "Forest Essentials"
            };
            return soapBrand;
        }

        if (productName == "shampoo") {
            String brands[] = {"Clinic Plus", "Pantene", "Sunsilk", "Head & Shoulders", "Dove",
        "Tresemme", "Loreal Paris", "Garnier Fructis", "Himalaya", "Meera",
        "Chik", "Vatika", "WOW Skin Science", "Biotique", "Khadi Natural",
        "Mamaearth", "Indulekha", "Nyle", "Clinic All Clear", "Rejoice",
        "Fiama", "Ayush", "Patanjali Kesh Kanti", "Forest Essentials",
        "Sebamed", "Matrix", "Wella", "Schwarzkopf", "Herbal Essences",
        "Johnson’s Baby Shampoo"};
            return brands;
        }

        if (productName == "toothpaste") {
            String brands[] = {"Colgate", "Closeup", "Pepsodent", "Sensodyne", "Dabur Red",
        "Meswak", "Patanjali Dant Kanti", "Oral-B", "Vicco Vajradanti",
        "Himalaya Complete Care", "Promise", "Anchor", "Babool",
        "Amway Glister", "Aquafresh", "Crest", "Parodontax",
        "Colgate MaxFresh", "Colgate Strong Teeth", "Colgate Total",
        "Closeup Ever Fresh", "Pepsodent Germicheck",
        "Sensodyne Rapid Relief", "Sensodyne Repair & Protect",
        "Himalaya Sparkling White", "Dabur Meswak Complete",
        "Oral-B Pro Health", "Vicco Sugar Free", "Anchor White", "Babool Neem"};
            return brands;
        }

        if (productName == "toothbrush") {
            String brands[] = {"Oral-B", "Colgate", "Sensodyne", "Pepsodent", "Closeup",
        "Anchor", "Promise", "Aquafresh", "Dabur", "Vicco",
        "Himalaya", "Patanjali", "Amway Glister", "Reach", "Jordan",
        "Dr. Morepen", "Thermoseal", "Trisa", "Perfora", "Rustic Art",
        "Bentodent", "Oral-B Pro Health", "Colgate ZigZag",
        "Colgate Slim Soft", "Sensodyne Sensitive",
        "Pepsodent Complete Care", "Oral-B Indicator",
        "Colgate Super Flexi", "Sensodyne Deep Clean",
        "Oral-B CrossAction"};
            return brands;
        }

        if (productName == "rice") {
            String brands[] = {"India Gate", "Daawat", "Fortune", "Kohinoor", "Lal Qilla",
        "Aashirvaad", "Patanjali", "BB Royal", "24 Mantra Organic",
        "Organic Tattva", "Unity", "Sona Masoori", "Amira", "Royal",
        "Aeroplane", "Double Horse", "India Crown", "Shakti Bhog",
        "NatureLand", "Farm Gate", "Mother's Choice", "Fortune Rozana",
        "Daawat Rozana", "Kohinoor Charminar", "BB Popular",
        "Sri Lalitha", "Green World", "Eco Life", "Healthy Harvest",
        "Premium Choice"};
            return brands;
        }

        if (productName == "oil") {
            String brands[] = {  "Fortune", "Saffola", "Sunpure", "Dhara", "Gemini",
        "Freedom", "Gold Winner", "Sundrop", "Nature Fresh",
        "Engine", "VVD Gold", "Idhayam", "Aadhar", "Patanjali",
        "24 Mantra Organic", "Organic Tattva", "Oleev", "Nutrela",
        "Emami Healthy & Tasty", "Gokul", "Healthy Harvest",
        "Farm Naturelle", "Figaro", "Borges", "Del Monte",
        "Leonardo", "Disano", "Oleora", "Annapurna", "Premium Gold"};
            return brands;
        }

        if (productName == "milk") {
            String brands[] = {"Amul", "Nandini", "Mother Dairy", "Aavin", "Heritage",
        "Milky Mist", "Dodla", "Nestle Everyday", "Britannia Milk",
        "Parag Milk", "Gokul", "Akshayakalpa", "Country Delight",
        "Vijaya", "Saras", "Verka", "Sudha", "Warana", "Dynamix",
        "Schreiber Dynamix", "Jersey Milk", "Pride of Cows",
        "Namaste India", "Nova Dairy", "Thirumala Milk",
        "Kwality", "Reliance Dairy", "Fresh and Pure",
        "Farm Fresh", "Happy Milk"};
            return brands;
        }

        if (productName == "curd") {
            String brands[] = {"Nandini", "Amul", "Milky Mist", "Mother Dairy", "Heritage",
        "Dodla", "Aavin", "Nestle", "Britannia", "Country Delight",
        "Akshayakalpa", "Gokul", "Vijaya", "Saras", "Verka",
        "Sudha", "Warana", "Thirumala", "Nova Dairy", "Namaste India",
        "Pride of Cows", "Reliance Dairy", "Fresh and Pure",
        "Farm Fresh", "Happy Milk", "Schreiber Dynamix",
        "Jersey", "Parag", "Creamline", "Daily Fresh"};
            return brands;
        }

        if (productName == "butter") {
            String brands[] = {"Amul", "Nandini", "Britannia", "Mother Dairy", "Milky Mist",
        "Heritage", "Dodla", "Aavin", "Gokul", "Saras",
        "Verka", "Warana", "Vijaya", "Nova Dairy", "Country Delight",
        "Akshayakalpa", "Pride of Cows", "Parag", "Schreiber Dynamix",
        "Jersey", "Thirumala", "Nestle", "President", "Lurpak",
        "Anchor", "Devondale", "Daily Fresh", "Farm Fresh",
        "Happy Cow", "Pure Gold"};
            return brands;
        }

        if (productName == "cheese") {
            String brands[] = {"Amul", "Britannia", "Go Cheese", "Mother Dairy", "Milky Mist",
        "Heritage", "Dodla", "Aavin", "Gokul", "Saras",
        "Verka", "Warana", "Vijaya", "Nova Dairy", "Country Delight",
        "Akshayakalpa", "Pride of Cows", "Parag", "Schreiber Dynamix",
        "Jersey", "Thirumala", "Nestle", "President", "Laughing Cow",
        "Anchor", "Kraft", "Arla", "Daily Fresh", "Farm Fresh",
        "Happy Cow"};
            return brands;
        }

        if (productName == "tea") {
            String brands[] = {"Tata Tea", "Red Label", "Brooke Bond", "Taj Mahal", "Tetley",
        "Wagh Bakri", "Society Tea", "3 Roses", "AVT Tea", "Girnar",
        "Lipton", "Typhoo", "Organic India", "Twinings",
        "Tetley Green Tea", "Tata Gold", "Brooke Bond Taaza",
        "Red Label Natural Care", "Society Masala Tea",
        "Wagh Bakri Premium", "Girnar Masala Tea",
        "Lipton Yellow Label", "Typhoo Green Tea",
        "Organic India Tulsi Tea", "Twinings English Breakfast",
        "AVT Premium", "Tata Agni", "Brooke Bond Taj Mahal Gold",
        "Society Leaf Tea", "Premium Choice Tea"};
            return brands;
        }

        if (productName == "coffee") {
            String brands[] = {"Nescafe", "Bru", "Continental", "Tata Coffee", "Davidoff",
        "Sleepy Owl", "Rage Coffee", "Country Bean", "Blue Tokai",
        "Levista", "Cothas", "Narasu's", "Leo Coffee", "Lavazza",
        "Starbucks", "Costa Coffee", "CCD", "Seven Beans",
        "Third Wave Coffee", "Bayar's Coffee", "Sidapur",
        "Flying Squirrel", "Araku Coffee", "Black Baza",
        "Slay Coffee", "Bevzilla", "Colombian Brew",
        "Classic Coffee", "Premium Gold Coffee", "Daily Fresh Coffee"
    };
            return brands;
        }

        if (productName == "salt") {
            String brands[] = { "Tata Salt", "Aashirvaad", "Catch", "Captain Cook", "Annapurna",
        "Saffola Salt", "Naturel", "Nirma Shudh", "i-Shakti", "Patanjali",
        "Organic Tattva", "24 Mantra Organic", "Keya", "Urban Platter",
        "NutraBay", "Himalayan Pink Salt", "Sendha Namak", "Sambhar Salt",
        "Tata Rock Salt", "Catch Rock Salt", "Aashirvaad Rock Salt",
        "Naturel Low Sodium", "Saffola Low Sodium", "Organic India Salt",
        "BB Royal Salt", "Pure and Sure", "Healthy Alternatives",
        "Eco Life Salt", "Premium Choice Salt", "Daily Fresh Salt"};
            return brands;
        }

        if (productName == "sugar") {
            String brands[] = {"Madhur", "Dhampur", "Trust", "Tata Sugar", "Parry's",
        "Uttam Sugar", "Dwarikesh", "Balrampur", "Bajaj Sugar",
        "Organic Tattva", "24 Mantra Organic", "Patanjali",
        "Naturel", "BB Royal", "Aashirvaad", "Pure and Sure",
        "Healthy Alternatives", "Eco Life", "Farm Fresh",
        "Daily Fresh", "Annapurna Sugar", "Sampoorna Sugar",
        "Premium Choice Sugar", "Natural Sweet",
        "Healthy Harvest Sugar", "Green World Sugar",
        "Urban Platter Sugar", "NutraBay Sugar",
        "Organic India Sugar", "Golden Crystal Sugar"};
            return brands;
        }

        if (productName == "pen") {
            String brands[] = {"Reynolds", "Cello", "Parker", "Pilot", "Linc",
        "Flair", "Lexi", "Add Gel", "Classmate", "Montex",
        "Pierre Cardin", "Camlin", "Pentonic", "Hauser",
        "Uniball", "Faber-Castell", "Luxor", "Rotomac",
        "Hero", "Cross", "Sheaffer", "Waterman",
        "Pelikan", "Schneider", "Zebra", "Bic",
        "Paper Mate", "Staedtler", "Pentel", "Pilot V7"};
            return brands;
        }

        if (productName == "pencil") {
            String brands[] = {"Apsara", "Nataraj", "Faber-Castell", "Camlin", "Classmate",
        "DOMS", "Staedtler", "Luxor", "Maped", "Schneider",
        "Bic", "Pilot", "Pentel", "Koh-i-Noor", "Lyra",
        "Mitsubishi", "Tombow", "Derwent", "General's",
        "Paper Mate", "Crayola", "Reynolds", "Cello",
        "Flair", "Montex", "Artline", "Faber-Castell Gold",
        "Apsara Platinum", "Nataraj Neon", "Premium Choice Pencil"};
            return brands;
        }

        if (productName == "notebook") {
            String brands[] = {"Classmate", "Navneet", "Camlin", "Longbook", "Luxor",
        "Paperkraft", "Nightingale", "Solo", "Sundaram", "Mead",
        "Five Star", "Kokuyo", "Mintra", "Oddy", "Pidilite",
        "Reynolds", "Cello", "DOMS", "Faber-Castell", "Flair",
        "Montex", "Bilt", "JK Paper", "ITC Paperboards",
        "Premium Choice Notebook", "Daily Fresh Notebook",
        "Eco Life Notebook", "Smart Study Notebook",
        "Student Choice Notebook", "Golden Book"};
            return brands;
        }

        if (productName == "bag") {
            String brands[] = {"Skybags", "Wildcraft", "American Tourister", "VIP", "Safari",
        "Samsonite", "Puma", "Adidas", "Nike", "F Gear",
        "Gear", "Lavie", "Baggit", "Tommy Hilfiger", "Allen Solly",
        "Peter England", "Lenovo", "HP", "Dell", "Amazon Basics",
        "Mi", "Realme", "Targus", "Swiss Gear", "Aristocrat",
        "Priority", "President", "Urban Tribe", "Eco Life Bag",
        "Premium Choice Bag"};
            return brands;
        }

        if (productName == "bottle") {
            String brands[] = {"Milton", "Cello", "Tupperware", "Signoraware", "Borossil",
        "Prestige", "Pigeon", "CamelBak", "Nalgene", "Bisleri",
        "Aquafina", "Kinley", "Faber-Castell", "Amazon Basics",
        "Solara", "Hydro Flask", "Thermos", "Jaypee",
        "Lock & Lock", "Wonderchef", "Home Puff", "Plastic Omnium",
        "Nilkamal", "Princeware", "Pearlpet", "Vaya",
        "Eco Life Bottle", "Premium Choice Bottle",
        "Daily Fresh Bottle", "Smart Bottle"};
            return brands;
        }

        if (productName == "fan") {
            String brands[] = {"Usha", "Orient", "Havells", "Crompton", "Bajaj",
        "Khaitan", "V-Guard", "Atomberg", "Polycab",
        "Luminous", "Anchor", "Panasonic", "Philips",
        "Surya", "RR Kabel", "Goldmedal", "GM",
        "Syska", "Eveready", "Mitashi", "Kenstar",
        "Almonard", "Sameer", "Activa", "Superfan",
        "Butterfly", "Longway", "iBELL",
        "Premium Choice Fan", "Smart Air Fan"};
            return brands;
        }

        if (productName == "tv") {
            String brands[] = {"Samsung", "LG", "Sony", "Panasonic", "Philips",
        "TCL", "Mi", "OnePlus", "Realme", "Vu",
        "Onida", "Sansui", "Haier", "Hisense", "Kodak",
        "Thomson", "Motorola", "Nokia", "Sharp", "Toshiba",
        "BPL", "Weston", "Intex", "Micromax", "Acer",
        "iFFALCON", "CloudWalker", "Foxsky", "Croma",
        "Premium Choice TV"};
            return brands;
        }

        if (productName == "mobile") {
            String brands[] = {"Samsung", "Apple", "OnePlus", "Xiaomi", "Realme",
        "Vivo", "Oppo", "Motorola", "Nokia", "Google Pixel",
        "iQOO", "Poco", "Nothing", "Honor", "Huawei",
        "Asus", "Lenovo", "Infinix", "Tecno", "Micromax",
        "Lava", "Karbonn", "Sony Xperia", "HTC", "BlackBerry",
        "LG", "Panasonic", "Alcatel", "Coolpad",
        "Premium Choice Mobile"};
            return brands;
        }

        if (productName == "laptop") {
            String brands[] = {"HP", "Dell", "Lenovo", "Apple", "Asus",
        "Acer", "MSI", "Samsung", "LG", "Microsoft",
        "Razer", "Alienware", "Toshiba", "Sony", "Panasonic",
        "Huawei", "Honor", "Fujitsu", "Vaio", "Xiaomi",
        "Realme", "Avita", "Chuwi", "Dynabook", "Gigabyte",
        "Infinix", "iBall", "Micromax", "Zebronics",
        "Premium Choice Laptop"};
            return brands;
        }

        if (productName == "keyboard") {
            String brands[] = {"Logitech", "HP", "Dell", "Lenovo", "Microsoft",
        "Asus", "Razer", "Corsair", "SteelSeries", "Redragon",
        "Zebronics", "iBall", "Amkette", "Targus", "Gigabyte",
        "HyperX", "Cooler Master", "Acer", "MSI", "Apple",
        "Portronics", "Offbeat", "Lapcare", "Quantum", "Dragon War",
        "Intex", "Frontech", "Ant Esports", "Amazon Basics",
        "Premium Choice Mouse"};
            return brands;
        }

        if (productName == "mouse") {
            String brands[] = { "Logitech", "HP", "Dell", "Lenovo", "Microsoft",
        "Asus", "Acer", "MSI", "Razer", "Corsair",
        "SteelSeries", "Redragon", "HyperX", "Cooler Master", "Gigabyte",
        "Zebronics", "iBall", "Amkette", "Portronics", "Lapcare",
        "Targus", "Amazon Basics", "Ant Esports", "Dragon War", "Frontech",
        "Intex", "Quantum", "Offbeat", "Apple", "Premium Choice Mouse"};
            return brands;
        }

        if (productName == "speaker") {
            String brands[] = {"JBL", "Boat", "Sony", "Logitech", "HP",
        "Dell", "Sennheiser", "Bose", "Skullcandy", "HyperX",
        "Corsair", "Razer", "Asus", "Lenovo", "Beats",
        "Philips", "Zebronics", "iBall", "Amkette", "Portronics",
        "Realme", "OnePlus", "Noise", "Boult", "Infinity",
        "Harman Kardon", "Jabra", "AKG", "Panasonic", "Premium Choice Headset"};
            return brands;
        }

        if (productName == "headset") {
            String brands[] = {"Boat", "JBL", "Sony", "Sennheiser", "Bose",
        "Skullcandy", "Logitech", "HP", "Dell", "Asus",
        "Lenovo", "Razer", "Corsair", "HyperX", "Beats",
        "Philips", "Zebronics", "iBall", "Amkette", "Portronics",
        "Realme", "OnePlus", "Noise", "Boult", "Infinity",
        "Jabra", "AKG", "Panasonic", "Harman Kardon", "Premium Choice Headset"};
            return brands;
        }

        if (productName == "charger") {
            String brands[] = {"Samsung", "MI", "Realme", "Apple", "OnePlus",
        "Vivo", "Oppo", "Motorola", "Nokia", "Google",
        "Huawei", "Honor", "Infinix", "Tecno", "Lava",
        "Micromax", "Asus", "Lenovo", "Sony", "LG",
        "HTC", "BlackBerry", "IQOO", "Poco", "Redmi",
        "Nothing", "Meizu", "ZTE", "Coolpad", "Premium Choice Mobile"};
            return brands;
        }
		if (productName == "printer") {
    String brands[] = {"HP", "Canon", "Epson", "Brother", "Samsung", "Xerox", "Ricoh", "Lexmark", "Kyocera", "Konica Minolta", "Fujifilm", "Panasonic", "Dell", "OKI", "Sharp", "Toshiba", "Zebra", "Honeywell", "Kodak", "Pantum", "Dymo", "Roland", "Mimaki", "Mutoh", "Sato", "Brady", "Citizen", "Olivetti", "Tally Genicom", "Riso"};
    return brands;
}
		if (productName == "speaker") {
    String brands[] = {"JBL", "Sony", "Bose", "Marshall", "Logitech", "Harman Kardon", "Sonos", "Edifier", "Boat", "Zebronics", "Creative", "Klipsch", "Polk Audio", "Focal", "Kef", "Bowers & Wilkins", "Bang & Olufsen", "Denon", "Yamaha", "Onkyo", "Pioneer", "Mivi", "Portronics", "Anker", "Soundcore", "Ultimate Ears", "Tribit", "Audioengine", "Mackie", "PreSonus"};
    return brands;
}


		if (productName == "microwave") {
    String brands[] = {"LG", "Samsung", "Panasonic", "Whirlpool", "IFB", "Godrej", "Haier", "Sharp", "Kenmore", "Toshiba", "Breville", "Farberware", "Black+Decker", "Hamilton Beach", "Galanz", "Cuisinart", "Oster", "Magic Chef", "Emerson", "Dacor", "Bosch", "Miele", "Electrolux", "Beko", "Lloyd", "Voltas", "Bajaj", "Morphy Richards", "Borosil", "Croma"};
    return brands;
}


		if (productName == "vacuumcleaner") {
    String brands[] = {"Dyson", "Shark", "Bissell", "Hoover", "Miele", "iRobot", "Samsung", "LG", "Eureka Forbes", "Kent", "Panasonic", "Black+Decker", "Tineco", "Roborock", "Eufy", "Xiaomi", "Dreame", "Karcher", "Vax", "Electrolux", "Nilfisk", "Kenmore", "Dirt Devil", "Oreck", "Rainbow", "Philips", "Bosch", "Agaro", "Deerma", "Neato"};
    return brands;
}


		if (productName == "smarthome") {
    String brands[] = {"Philips Hue", "TP-Link", "Wipro", "Syska", "Mi", "Yeelight", "LIFX", "Sengled", "Wyze", "Ring", "Arlo", "Nest", "Ecobee", "August", "Yale", "Lutron", "Nanoleaf", "Govee", "Meross", "Shelly", "Sonoff", "Belkin", "Eve", "Broadlink", "D-Link", "Netatmo", "Tado", "Aqara", "Eufy", "Energizer"};
    return brands;
}


		if (productName == "gaming") {
    String brands[] = {"Sony", "Microsoft", "Nintendo", "Razer", "Logitech", "Corsair", "SteelSeries", "HyperX", "Asus ROG", "MSI", "Alienware", "Turtle Beach", "Astro", "Scuf", "Thrustmaster", "Mad Catz", "Zowie", "Glorious", "Redragon", "Cooler Master", "Cougar", "Hori", "PowerA", "PDP", "8BitDo", "Steam", "Valve", "Nvidia", "Oculus", "Pico"};
    return brands;
}


		if (productName == "monitor") {
    String brands[] = {"Dell", "LG", "Samsung", "Asus", "Acer", "HP", "BenQ", "MSI", "AOC", "ViewSonic", "Lenovo", "Gigabyte", "Philips", "Sceptre", "Viotek", "Alienware", "NEC", "Eizo", "Huawei", "Xiaomi", "Apple", "Iiyama", "Hanns-G", "Planar", "Westinghouse", "Pixio", "Monoprice", "Innocn", "Dark Matter", "Prism+"};
    return brands;
}


		if (productName == "router") {
    String brands[] = {"TP-Link", "Netgear", "Asus", "Linksys", "D-Link", "Tenda", "Mercusys", "Ubiquiti", "MikroTik", "Cisco", "Huawei", "ZTE", "Xiaomi", "Google Nest", "Eero", "Amazon", "Synology", "Buffalo", "Totolink", "Digisol", "DrayTek", "ZyXEL", "Arris", "Motorola", "Nokia", "Netis", "EnGenius", "Trendnet", "GL.iNet", "Peplink"};
    return brands;
}


		if (productName == "kitchenappliance") {
    String brands[] = {"Prestige", "Preethi", "Bajaj", "Philips", "Butterfly", "KitchenAid", "Vitamix", "Ninja", "Nutribullet", "Bosch", "Panasonic", "Kenwood", "Morphy Richards", "Usha", "Maharani", "Suja", "Glen", "Faber", "Sunflame", "Wonderchef", "Hamilton Beach", "Cuisinart", "Breville", "Oster", "Black+Decker", "Braun", "Magimix", "Smeg", "Russell Hobbs", "Beko"};
    return brands;
}

		if (productName == "grooming") {
    String brands[] = {"Philips", "Braun", "Panasonic", "Wahl", "Remington", "Mi", "Realme", "Beardo", "Ustraa", "Bombay Shaving Co", "Nova", "Syska", "Andis", "Babyliss", "Conair", "Gillette", "Schick", "Haryali", "VGR", "Kubra", "Lifelong", "Havells", "Vega", "Enzo", "Kemei", "Surker", "Flyco", "Groomiist", "Zlade", "ManCompany"};
    return brands;
}
if (productName=="soap") {
            String soapBrand[] = {
                "Dove", "Lux", "Pears", "Lifebuoy", "Dettol",
                "Cinthol", "Fiama", "Himalaya", "Medimix", "Santoor",
                "Nivea", "Palmolive", "Johnson’s Baby Soap", "Ayush", "Godrej No.1",
                "Wild Stone", "Park Avenue", "Yardley", "Old Spice", "Irish Spring",
                "Camay", "Imperial Leather", "Olay", "Neutrogena", "Cetaphil",
                "Aveeno", "Sebamed", "Biotique", "Khadi", "Forest Essentials"
            };
            return soapBrand;
        }

        if (productName == "shampoo") {
            String brands[] = {"Clinic Plus", "Pantene", "Sunsilk", "Head & Shoulders", "Dove",
        "Tresemme", "Loreal Paris", "Garnier Fructis", "Himalaya", "Meera",
        "Chik", "Vatika", "WOW Skin Science", "Biotique", "Khadi Natural",
        "Mamaearth", "Indulekha", "Nyle", "Clinic All Clear", "Rejoice",
        "Fiama", "Ayush", "Patanjali Kesh Kanti", "Forest Essentials",
        "Sebamed", "Matrix", "Wella", "Schwarzkopf", "Herbal Essences",
        "Johnson’s Baby Shampoo"};
            return brands;
        }
		return null;
    }
}


