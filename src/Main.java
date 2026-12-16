import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tekst = sc.nextLine();

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        for (int i = 0; i < tekst.length(); i++) {
            char znak=tekst.charAt(i);

            if ( znak>='a' && znak <='z' +'š'+'č'+'ć'+'ž') {
                slova++;
                 }else if   (znak>='A' && znak <='Z' +'Š'+'Ć'+'Č'+'Đ'+'Ž'){
                    slova++;
                 }else if ( znak>='0' && znak<='9') {
                brojevi++;
                 }else {
                ostali++;
            }
            }
            System.out.println("slova:"+slova);
            System.out.println("brojevi:"+brojevi);
            System.out.println("ostalo:"+ostali);
        }

    }
