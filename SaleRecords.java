
public class SaleRecords {
	
     private String name;
     private int saleAmount;
     private int rating;
     
     public SaleRecords(int saleAmount , int rating , String name){
    	 this.name = name;
    	 this.saleAmount = saleAmount;
    	 this.rating = rating;
    	 
     }
     
     public String getterName () {
    	 return this.name;
     }
     
     public int gettersaleAmount() {
    	 return this.saleAmount;
     }
     
     public int getterRating() {
    	 return this.rating;
     }
     

}
