package hva;

import java.io.*;
import hva.exceptions.*;

/**
 * Class that represents the hotel application.
 */
public class HotelManager{

    /** The current hotel. */
    private Hotel _hotel = new Hotel();
    
    /** The hotel manager. */
    private String _filename = null;
    
    /**
     * Returns the hotel.
     * 
     * @return the hotel.
     */
    public Hotel getHotel(){
        return _hotel;
    }

    /** 
     * Checks if the hotel has been changed.
     * 
     * @return {@code true} if the hotel has been changed, 
     *         {@code false} otherwise
     */
    public boolean isChanged(){
        return _hotel.isChanged();
    }
    
    /**
     * Resets the hotel.
     */
    public void newFile(){
        _hotel = new Hotel();
        _filename = null;
    }

    /**
     * Saves the serialized application's state into the file 
     * associated to the current hotel.
     *
     * @throws FileNotFoundException           if for some reason the 
     *                                         file cannot be created 
     *                                         or opened.
     * @throws MissingFileAssociationException if the current hotel 
     *                                         does not have a file.
     * @throws IOException                     if there is some error 
     *                                         while serializing the 
     *                                         state of the hotel to 
     *                                         disk.
     */
    public void save() throws FileNotFoundException, 
                              MissingFileAssociationException, 
                              IOException{
        if(_filename == null || _filename.trim().equals("")){
            throw new MissingFileAssociationException();
        }

        try(ObjectOutputStream oos = new ObjectOutputStream(
                                     new BufferedOutputStream(
                                     new FileOutputStream(_filename)))){
            oos.writeObject(_hotel);
            _hotel.setChanged(false);
        }
    }

    /**
     * Saves the serialized application's state into the file 
     * associated to the current hotel.
     *
     * @throws FileNotFoundException           if for some reason the 
     *                                         file cannot be created 
     *                                         or opened.
     * @throws MissingFileAssociationException if the current hotel 
     *                                         does not have a file.
     * @throws IOException                     if there is some error 
     *                                         while serializing 
     *                                         the state of the hotel 
     *                                         to disk.
     */
    public void saveAs(String filename) throws FileNotFoundException, 
                                               MissingFileAssociationException, 
                                               IOException{
        _filename = filename;
        save();
    }

    /**
     * @param filename name of the file containing the serialized 
     *                 application's state to load.
     * @throws UnavailableFileException if the specified file does 
     *                                  not exist or there is
     *                                  an error while processing 
     *                                  this file.
     */
    public void load(String filename) throws UnavailableFileException{
        try(ObjectInputStream ois = new ObjectInputStream(
                                    new BufferedInputStream(
                                    new FileInputStream(filename)))){
            _hotel = (Hotel) ois.readObject();
        }
        catch(IOException | ClassNotFoundException e){
            throw new UnavailableFileException(filename);
        }

        _filename = filename;
        _hotel.setChanged(false);
    }

    /**
     * Reads text input file.
     *
     * @param filename name of the text input file.
     * @throws ImportFileException
     */
    public void importFile(String filename) throws ImportFileException{
        _hotel.importFile(filename);
    }

    public int advanceSeason(){
        return _hotel.advanceSeason();
    }

    public int showGlobalSatisfaction(){
        return _hotel.showGlobalSatisfaction();
    }
}
