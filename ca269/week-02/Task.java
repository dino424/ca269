import java.time.LocalDate;
import java.time.Period;

enum State {
    TODO, BEGN, HALT, WAIT, DONE;
}

class Task {
    final String title;
    String description;
    LocalDate scheduled;
    LocalDate deadline;
    State state;

    Task(String title, State state){
        this.title = title;
        this.state = state;
    }

    Task(String title, State state, String descrption, LocalDate scheduled, LocalDate deadline, State state){
        this.title = title;
        this.state = state;
        this.description = description;
        this.scheduled = scheduled;

    }
    
    Task(String title, State state){
        this.title = title;
        this.state = state;
    }
    Task(String title, State state){
        this.title = title;
        this.state = state;
    }

    Task(String title, State state){
        this.title = title;
        this.state = state;
    }


} 
