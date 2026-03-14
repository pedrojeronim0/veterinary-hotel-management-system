package hva;

public class Summer extends Season{
    public Summer(Hotel hotel){
        super(hotel, 1);
    }

    public void advanceSeason(){
        Hotel hotel = this.getHotel();
        hotel.setSeason(new Autumn(hotel));
    }

    public boolean equals(Object object){
        return (object instanceof Summer);
    }
}
