import java.util.Scanner;
import java.util.ArrayList;

class MataKuliah{
    private String nama;
    private int sks;
    private String nilaiHuruf;
    
    public MataKuliah(String nama, int sks,String nilaiHuruf){
        this.nama = nama;
        this.sks = sks;
        this.nilaiHuruf = nilaiHuruf.toUpperCase();
    }
    public String Nama(){return nama;}
    public int Sks(){return sks;}
    
    public double Bobot(){
        switch (this.nilaiHuruf){
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }
    public double hitungNilaiMutu(){
        return this.sks*Bobot();
    }
}
public class Menghitung_IPS{
    public static void main(String[]args){
        Scanner scenner = new Scanner(System.in);
        ArrayList<MataKuliah>daftarMK = new ArrayList<>();
        
        System.out.print("Silahkan Masukkan jumlah Mata Kuliah:");
        int jumlah = scenner.nextInt();
        scenner.nextLine();
                
        for(int i = 0; i < jumlah; i++){
            System.out.println("\nData Mata Kuliah ke-" + (i+1));
            
            System.out.print("Nama Mata Kuliah: ");
            String nama = scenner.next();
            
            System.out.print("Jumlah SKS: ");
            int sks = scenner.nextInt();
            scenner.nextLine();
            
            System.out.print("Nilai Huruf: ");
            String nilai = scenner.next();
            
            MataKuliah MK = new MataKuliah(nama, sks, nilai);
            daftarMK.add(MK);
        }
        double totalNilaiMutu = 0;
        int totalSks = 0;
        
        for(MataKuliah mk : daftarMK){
            double nm = mk.hitungNilaiMutu();
            totalNilaiMutu += nm;
            totalSks += mk.Sks();
        }
        double ips = totalNilaiMutu / totalSks;
        
        System.out.println("Total SKS :" + totalSks);
        System.out.println("Total Nilai Mutu :" + totalNilaiMutu);
        System.out.println("Indeks Prestasi Semester (IPS) :" + String.format("%.2f",ips));
        
        scenner.close();
    }
}
        
        