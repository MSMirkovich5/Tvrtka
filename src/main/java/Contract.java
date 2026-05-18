import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate startDate;
    private int duration;
    private BigDecimal salary;

    @ManyToMany(mappedBy = "contracts")
    private Set<Person> ljudi = new HashSet<>();
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    public Contract() {}
    public Contract(LocalDate startDate, int duration, BigDecimal salary, Company company) {
        this.startDate = startDate;
        this.duration = duration;
        this.salary = salary;
        this.company = company;
    }
    public long getId() {
        return id;
    }
    public LocalDate getLocalDate() {
        return startDate;
    }
    public void  setLocalDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public BigDecimal getSalary() {
        return salary;
    }
    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
    public Set<Person> getLjudi() {
        return ljudi;
    }
    public Company getCompany(){
        return company;
    }
    public void setCompany(Company company){
        this.company = company;
    }
}
