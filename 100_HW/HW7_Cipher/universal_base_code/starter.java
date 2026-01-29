/*
 *	Author:
 *	Date: 
 */

import pkg.*;    
import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. " + Cipher.encode("6v lvp u5vuy5 y1z5 qpsqy5r"));
        System.out.println("2. " + Cipher.encode("sv8vq17r 1r q25 85rq"));
        System.out.println("3. " + Cipher.encode("q25 z5l qv wpx85s f 1r gg"));
        System.out.println("4. " + Cipher.keyedEncode("z8r8v 6yzcc 64r8 oys sx z8r8v 6y4z6 ty 18t ovs 9yqz", 33));
        System.out.println("5. " + Cipher.encode("29y4 v4 v2q9w1r 05r5rl wpx85s 1r z5l qv d"));
        System.out.println("6. " + Cipher.keyedEncode("a8 1oy 92 1kx rxdj in 4", 9));
        System.out.println("7. " + Cipher.encode("54g9q94u8 q3t sxys0u3 q7u 2e vqb47y9u bq7yq71q 3q2u8",16));
        System.out.println("8. " + Cipher.encode("lvp05 rp775r4pyyI 7vxuy5q56 q25 41srq r57q1vw"));
        System.out.println("9. " + Cipher.keyedEncode("u4y i1e i5 i6ita5c 314c16i6e1 i5f 8yi6i5 hea5c 25i58 u4y", 9));
        System.out.println("10. " + Cipher.keyedEncode("amlb mhfp7fcj jlqg fo tap s9a bjlsl aflip lb hlg9b 210z t9ct", 9));
        System.out.print("Enter a message to encode: ");
        String msg = sc.nextLine();
        String encoded = Cipher.encode(msg);
        System.out.println("Encoded message: " + encoded);
        String encoded = "ef3atafpb tgq rmlrjpg tcp h5 ot8fclap 8tcltcit gthpb";
        System.out.println("Encoded: " + encoded + "\n");
        
        // Try a bunch of possible keys to find readable text
        for (int key = 0; key <= 40; key++) {
            String out = Cipher.keyedEncode(encoded, key);
            System.out.println("key " + key + " -> " + out);
        }


      
    }
}