package hva;

public class Winter extends Season{
    public Winter(Hotel hotel){
        super(hotel, 3);
    }

    public void advanceSeason(){
        Hotel hotel = this.getHotel();
        hotel.setSeason(new Spring(hotel));
    }
    
    public boolean equals(Object object){
        return (object instanceof Winter);
    }
}
