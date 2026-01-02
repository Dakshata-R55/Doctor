package Doctor;
import java.util.Scanner;
public class Main {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter symptoms for patient");
        String sym=sc.nextLine();
        System.out.println("Enter doctor type for patient");
        String doctyp=sc.nextLine();

        PatientInt pat=new Patient();
        pat.setSym(sym);
        pat.setDocTyp(doctyp);

        System.out.println("Enter symptoms for patient");
        String sym1=sc.nextLine();
        System.out.println("Enter doctor type for patient");
        String doctyp1=sc.nextLine();

        PatientInt pat1=new Patient();
        pat1.setSym(sym1);

        if(pat.getDocTyp().equals("gendoc")){
            DocInt gd=new GenDoc(254,200);
            System.out.println("PATIENT 1");
            pat.setDi(gd);
            gd.setPat(pat);
            gd.bookapp();
            System.out.println(pat.getDi().getAppId());
            System.out.println(pat.getDi().getConFee());


        }
        else {
            DocInt gd = new GenDoc();
            gd.setAppId(23);
            gd.setConFee(200);
            System.out.println("PATIENT 1");
            pat.setDi(gd);
            gd.setPat(pat);
            gd.bookapp();
            System.out.println(pat.getDi().getAppId());
            System.out.println(pat.getDi().getConFee());

        }
        if(pat1.getDocTyp().equals("spldoc")){
            DocInt sd=new SplDoc(24,300);
            System.out.println("PATIENT 2");
            pat1.setDi(sd);
            sd.setPat(pat1);
            sd.bookapp();
            System.out.println(pat1.getDi().getAppId());
            System.out.println(pat1.getDi().getConFee());
        }
        else {
            DocInt sd = new SplDoc();
            sd.setAppId(23);
            sd.setConFee(200);
            System.out.println("PATIENT 2");
            pat.setDi(sd);
            sd.setPat(pat1);
            sd.bookapp();
            System.out.println(pat1.getDi().getAppId());
            System.out.println(pat1.getDi().getConFee());
        }
    }

}
