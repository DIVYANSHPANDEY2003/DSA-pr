package IPA;

import java.util.*;

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TravelAgencies[] arr = new TravelAgencies[4];

        for (int i = 0; i < 4; i++) {
            int a = sc.nextInt();
            sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt();
            boolean e = sc.nextBoolean();
            sc.nextLine(); // consume newline

            arr[i] = new TravelAgencies(a, b, c, d, e);
        }

        int RegNo = sc.nextInt();
        sc.nextLine();
        String packageType = sc.nextLine();

        int max = findAgencyWithHighestPackagePrice(arr);
        System.out.println(max);

        TravelAgencies res = agencyDetailsforGivenIdAndType(arr, RegNo, packageType);

        if (res != null) {
            System.out.println(res.getAgencyName() + ":" + res.getPrice());
        }
    }

    public static int findAgencyWithHighestPackagePrice(TravelAgencies[] arr) {

        int max = arr[0].getPrice();

        for (TravelAgencies t : arr) {
            if (max < t.getPrice()) {
                max = t.getPrice();
            }
        }

        return max;
    }

    public static TravelAgencies agencyDetailsforGivenIdAndType(TravelAgencies[] arr, int RegNo, String packageType) {

        for (TravelAgencies t : arr) {

            if (t.getRegNo() == RegNo &&
                    t.getPakageType().equalsIgnoreCase(packageType) &&
                    t.isFlightFacility()) {

                return t;
            }
        }

        return null;
    }
}

class TravelAgencies {

    int RegNo;
    String agencyName;
    String pakageType;
    int price;
    boolean flightFacility;

    public TravelAgencies(int regNo, String agencyName, String pakageType, int price, boolean flightFacility) {
        this.RegNo = regNo;
        this.agencyName = agencyName;
        this.pakageType = pakageType;
        this.price = price;
        this.flightFacility = flightFacility;
    }

    public int getRegNo() {
        return RegNo;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public String getPakageType() {
        return pakageType;
    }

    public int getPrice() {
        return price;
    }

    public boolean isFlightFacility() {
        return flightFacility;
    }
}