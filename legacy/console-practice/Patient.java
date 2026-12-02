public class Patient {

    private int p_id;
    private String p_name;
    private String mo_num;
    private String disease;
    private String admit_date;

    public Patient(int p_id,
                   String p_name,
                   String mo_num,
                   String disease,
                   String admit_date) {

        this.p_id = p_id;
        this.p_name = p_name;
        this.mo_num = mo_num;
        this.disease = disease;
        this.admit_date = admit_date;
    }

    public String getP_name() {
        return p_name;
    }

    public String getDisease() {
        return disease;
    }
}