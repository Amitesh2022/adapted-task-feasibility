package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Scanning desk reach layout","Work design team","Workstation","Proposed","TASK-17",LocalDate.now().plusDays(2),"Check whether the most used controls are within easy reach.",4));
  repo.insert("2",new DeskRecord.Input("Shorter afternoon rota","Rota planner","Hours","Reviewing","TASK-18",LocalDate.now().plusDays(6),"Compare the proposed rota with desk coverage.",3));
  repo.insert("3",new DeskRecord.Input("Stock intake task split","Operations reviewer","Task allocation","Trial agreed","TASK-19",LocalDate.now().plusDays(10),"The work design group agreed to trial two task groups for a week.",8));
  repo.insert("4",new DeskRecord.Input("Seated document checking","Work design team","Workstation","Proposed","TASK-21",LocalDate.now().plusDays(14),"Confirm space for the seated work surface.",6));
  repo.insert("5",new DeskRecord.Input("Training desk start window","Rota planner","Hours","Reviewing","TASK-22",LocalDate.now().plusDays(18),"Check overlap with the public desk opening time.",2));
  repo.insert("6",new DeskRecord.Input("Packing duties trial","Operations reviewer","Task allocation","Trial agreed","TASK-23",LocalDate.now().plusDays(22),"The team agreed to split label checking and packing during the trial.",5));
  }};
 }
}
