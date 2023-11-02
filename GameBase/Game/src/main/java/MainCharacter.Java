import board.Cell;

class MainCharacter{
    /**
     * The current cell where the character is located.
     */
    public Cell location;

    public MainCharacter(){

    }

    /**
     * Moves the character in the specified direction.
     *
     * @param direction The direction in which the character should move.
     */
    public void move(Direction direction){

    }

    /**
     * Interact with the cell. Changes task based on cell type at location.
     */
    public void interactWithCell(){

    }

    /**
     * Retrieves the current location of the character.
     *
     * @return The cell where the character is located.
     */
    public Cell getLocation(){
        return location;
    }
    
}