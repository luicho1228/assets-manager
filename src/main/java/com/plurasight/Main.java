package com.plurasight;

import java.awt.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Asset> assets = new ArrayList<>();
        Asset myHouse = new House("Luis's Mansion", "12/05/2020",200000,"4350 Dykes ave",1,3300,3);
        assets.add(myHouse);
        Asset vacationHouse = new House("Vacation's house","05/05/2022",150000,"34 Jersey Shore", 2,1500,2);
        assets.add(vacationHouse);
        Asset mainCar = new Vehicle("red, good condition","10/06/2017",6000,"Toyota Camry",2010,164000);
        assets.add(mainCar);

        for (Asset asset: assets){
            if ( asset instanceof Vehicle){
                System.out.println(((Vehicle) asset).getMakeModel() + ((Vehicle) asset).getYear() + "|" + asset.getDescription() + "|" + asset.getDateAcquired() + "|" + asset.getOriginalCost() + "|" + asset.getValue());
            } else if (asset instanceof House) {
                System.out.println(((House) asset).getAddress() + "|" + asset.getDescription() + "|" + asset.getDateAcquired() + "|" + asset.getOriginalCost() + "|" + asset.getValue());
            }

        }

    }
}