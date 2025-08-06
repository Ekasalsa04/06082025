//Object Class
public class Friend {
    //property class
    String nmlengkap;
    String sekolah;
    char jk;
    int umur;

    //constructor
    public Friend (String n,
    String s, char j, int u) {
        nmlengkap = n;
        sekolah = s;
        jk = j;
        umur = u;
    }

    //getter
    //ssetter
    //method
    public void cetak() {
    System.out.println
    (nmlengkap);
    System.out.println
    (sekolah);
    System.out.println
    (umur + "tahun");
    System.out.println
    ("jenis kelamin : " + jk);
    
    }
}

