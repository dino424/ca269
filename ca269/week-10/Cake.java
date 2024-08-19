

class NoCakeFoundException extends Exception {
    NoCakeFoundException() {
        super();
    }

    NoCakeFoundException(String message) {
        super(message);
    }

    public String getMessage() {
        return super.getMessage();
    }

    public String toString() {
        return "The Cake is a Lie!";
    }
}

class Cake{

    public void getCake() throws NoCakeFoundException{
        throw new NoCakeFoundException();
    }

    public void eatCake() throws NoCakeFoundException{
        try{
            getCake();
        } catch(Exception E){
            throw new NoCakeFoundException();
        }
    }

}