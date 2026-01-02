package Doctor;

public abstract class Doctor implements DocInt {
    private int appId;
    private  int conFee;
    private PatientInt pat;


    public int getAppId() {
        return appId;
    }

    public void setAppId(int appId) {
        this.appId = appId;
    }

    public int getConFee() {
        return conFee;
    }

    public void setConFee(int conFee) {
        this.conFee = conFee;
    }

    public PatientInt getPat() {
        return pat;
    }

    public void setPat(PatientInt pat) {
        this.pat = pat;
    }
    public void bookapp(){
        System.out.println("Appointment booked for :" +pat.getSym());
    }


}
