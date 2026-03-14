package hva;

public class Spring extends Season{    
    public Spring(Hotel hotel){
        super(hotel, 0);
    }

    public void advanceSeason(){
        Hotel hotel = this.getHotel();
        hotel.setSeason(new Summer(hotel));
    }

    public boolean equals(Object object){
        return (object instanceof Spring);
    }
}
