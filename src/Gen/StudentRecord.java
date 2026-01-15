package Gen;

public class StudentRecord <ID,NM,SC>{
    private ID id;
    private NM name;
    private SC score;

    public StudentRecord(ID id, NM name, SC score){
        this.id = id;
        this.name = name;
        this.score = score;
    }
    public ID getId(){
        return id;
    }
    public NM getName(){
        return name;
    }
    public SC getScore(){
        return score;
    }
    public void setId(ID id) {
        this.id = id;
    }
    public void setName(NM name) {
        this.name = name;
    }
    public void setScore(SC score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "StudentRecord{" +
                "id=" + id +
                ", name=" + name +
                ", score=" + score +
                '}';
    }
}
