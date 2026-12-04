import java.util.Scanner;

class Sol2 {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         Phone[] arr=new Phone[4];
         for(int i=0;i< arr.length;i++){
             int a=sc.nextInt();sc.nextLine();
             String b=sc.nextLine();
             String c=sc.nextLine();
             int d=sc.nextInt();sc.nextLine();

             arr[i]= new Phone(a,b,c,d);
         }
         String brand=sc.nextLine();
         String os=sc.nextLine();
     }
    public static int findPriceForGivenBrand(Phone[] arr,String brand ){
        int sum=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i].getBrand().equals(brand)){
                sum=sum+arr[i].getPrice();
            }
        }
        if (sum>0)
            return sum;
        else
         return 0;
    }

            getPhoneIdBasedOnOs
}




class Phone{
    int phoneId;
    String os;
    String brand;
    int price;

    public int getPrice() {
        return price;
    }

    public int getPhoneId() {
        return phoneId;
    }

    public String getBrand() {
        return brand;
    }

    public String getOs() {
        return os;
    }

    public Phone(int price, String brand, String os, int phoneId) {
        this.price = price;
        this.brand = brand;
        this.os = os;
        this.phoneId = phoneId;
    }
}
