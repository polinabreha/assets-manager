package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> myAssets = new ArrayList<>();
        House myHouse = new House("my house ", "04/03/1980", 400000.00,
                "Pittsburgh", 1 , 1000, 1900 );
        House myProperty = new House("my property ", "04/03/1956", 900000.00,
                "Pittsburgh", 2 , 10000000, 4000000 );

        Vehicle myCar = new Vehicle("my car", "05/05/2020", 20000.00,
                "Toyota", 2020, 20000);
        Vehicle myCar2 = new Vehicle("my car", "05/05/2024", 40000.00,
                "Toyota", 2024, 10000);
        myAssets.add(myHouse);
        myAssets.add(myProperty);
        myAssets.add(myCar);
        myAssets.add(myCar2);

        for (Asset asset : myAssets) {
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: $" + asset.getOriginalCost());
            System.out.println("Current Value: $" + asset.getValue());

            if (asset instanceof House house) {
                System.out.println("House at: " + house.getAddress());
            } else if (asset instanceof Vehicle vehicle) {
                System.out.println("Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel());
            }
            System.out.println("-------------------------");

        }



    }
}
