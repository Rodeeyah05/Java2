package Gen;

public class Students <K,V>{
    private K studentID;
    private V results;

    public Students(K studentID, V results) {
        this.studentID = studentID;
        this.results = results;
    }
    public  K getStudentID() {
        return studentID;
    }
    public void setStudentID(K studentID) {
        this.studentID = studentID;
    }
    public V getResults() {
        return results;
    }
    public void setResults(V results) {
        this.results = results;
    }
}
//T Type
//E Element
//K Key
//V Value
//N Number
