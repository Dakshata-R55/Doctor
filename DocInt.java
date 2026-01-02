package Doctor;

public interface DocInt {
    int getAppId();
    void setAppId(int appId);
    int getConFee();
    void setConFee(int conFee);
    PatientInt getPat();
    void setPat(PatientInt pat);
    void bookapp();


}
