package august.daily;


import java.util.HashMap;
import java.util.Map;

public class Class1189 {

    public static void main(String[] args) {
        System.out.println(maxNumberOfBalloons("krhizmmgmcrecekgyljqkldocicziihtgpqwbticmvuyznragqoyrukzopfmjhjjxemsxmrsxuqmnkrzhgvtgdgtykhcglurvppvcwhrhrjoislonvvglhdciilduvuiebmffaagxerjeewmtcwmhmtwlxtvlbocczlrppmpjbpnifqtlninyzjtmazxdbzwxthpvrfulvrspycqcghuopjirzoeuqhetnbrcdakilzmklxwudxxhwilasbjjhhfgghogqoofsufysmcqeilaivtmfziumjloewbkjvaahsaaggteppqyuoylgpbdwqubaalfwcqrjeycjbbpifjbpigjdnnswocusuprydgrtxuaojeriigwumlovafxnpibjopjfqzrwemoinmptxddgcszmfprdrichjeqcvikynzigleaajcysusqasqadjemgnyvmzmbcfrttrzonwafrnedglhpudovigwvpimttiketopkvqw"));
    }

    public static int maxNumberOfBalloons(String text) {
        String balloon = "balloon";
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < balloon.length(); i++) {
            map.put(balloon.charAt(i), 0);
        }
        for (char c : text.toCharArray()) {
            if (map.containsKey(c))
                map.put(c, map.get(c) + 1);
        }
        int n1 = 0;
        n1 = Math.min(map.get('b'), map.get('a'));
        n1 = Math.min(n1, map.get('n'));
        n1 = Math.min(n1, map.get('l') / 2);
        n1 = Math.min(n1, map.get('o') / 2);
        return n1;
    }

    public static int maxNumberOfBalloons2(String text) {
        String balloon = "balloon";
        String temp = "balloon";
        int ans = 0;
        for (int i = 0; i < text.length(); i++) {
            int K = temp.indexOf(text.charAt(i));
            if (K >= 0) {
                temp = temp.substring(0, K) + temp.substring(K + 1);
            }
            if (temp.length()==0) {
                ans++;
                temp = "balloon";
            }
        }
        return ans;
    }
}
