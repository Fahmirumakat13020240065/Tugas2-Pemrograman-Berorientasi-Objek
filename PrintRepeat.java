/*Nim : 13020240065
 Nama :	Fahmi Rumakat
 Tanggal & Waktu : 10 April 2026 / 00.26
*/
import java.util.Scanner;
public class PrintRepeat {
/**
* @param args
*/
public static void main(String[] args) {
// TODO Auto-generated method stub
/* Kamus : */
int N;
int i;
Scanner masukan=new Scanner(System.in);
/* Program */
System.out.print ("Nilai N >0 = ");
/* Inisialisasi */
N = masukan.nextInt();
i = 1;
/* First Elmt */
System.out.print ("Print i dengan REPEAT: \n");
do{
System.out.print (i+"\n"); /* Proses */
i++; /* Next Elmt */
}
while (i <= N); /* Kondisi pengulangan */
}
}