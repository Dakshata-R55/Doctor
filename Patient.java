package Doctor;

public class Patient implements PatientInt{
    private String Sym;
    private String docTyp;
    private DocInt di;

    Patient(String sym,String docTyp){
        this.setSym(sym);
        this.setDocTyp(docTyp);
    }
    Patient(){}

    public String getSym() {
        return Sym;
    }

    public void setSym(String sym) {
        Sym = sym;
    }

    public String getDocTyp() {
        return docTyp;
    }

    public void setDocTyp(String docTyp) {
        this.docTyp = docTyp;
    }

    public DocInt getDi() {
        return di;
    }

    public void setDi(DocInt di) {
        this.di = di;
    }
}
