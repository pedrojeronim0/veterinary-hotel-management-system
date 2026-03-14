package hva;

public class Autumn extends Season{
    public Autumn(Hotel hotel){
        super(hotel, 2);
    }

    public void advanceSeason(){
        Hotel hotel = this.getHotel();
        hotel.setSeason(new Winter(hotel));
    }

    public boolean equals(Object object){
        return (object instanceof Autumn);
    }
}
