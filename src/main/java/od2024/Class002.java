package od2024;

import java.io.BufferedInputStream;
import java.util.Scanner;

/**
 * 002 【N进制减法】
 * 实现一个基于字符串的N机制的减法。
 * 需要对输入的两个字符串按照给定的N进制进行减法操作，输出正负符号和表示结果的字符串。
 * 输入描述:
 * 输入：三个参数。
 * 第一个参数是整数形式的进制N值，N值范围为大于等于2、小于等于35。
 * 第二个参数为被减数字符串；
 * 第三个参数为减数字符串。有效的字符包括09以及小写字母az，字符串有效字符个数最大为100个字符，另外还有结尾的\0。
 * 限制：
 * 输入的被减数和减数，除了单独的0以外，不能是以0开头的字符串。
 * 如果输入有异常或计算过程中有异常，此时应当输出-1表示错误。
 * 输出描述:
 * 输出：2个。
 * 其一为减法计算的结果，-1表示出错，0表示结果为整数，1表示结果为负数。
 * 其二为表示结果的字符串。
 * 示例1:
 * 输入
 * 2 11 1
 * 输出
 * 0 10
 * 说明
 * 按二进制计算 11 -1 ，计算正常，0表示符号为正数，结果为10
 * 示例2:
 * 输入
 * 8 07 1
 * 输出
 * -1
 * 说明
 * 按8进制，检查到减数不符合非0前导的要求，返回结果为-1，没有其他结果内容。
 */
public class Class002 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        String[] s1 = s.split(" ");

        int ANS_ABNORMAL = -1, ANS_INTEGER = 0, ANS_NAGATIVE = 1;

        if ((s1[1].length() > 1 && s1[1].startsWith("0")) ||
                (s1[2].length() > 1 && s1[2].startsWith("0"))) {
            System.out.println(ANS_ABNORMAL);
        } else {
            int jinzhi = Integer.parseInt(s1[0]);
            String sub1 = s1[1];
            String sub2 = s1[2];

            int i = Integer.parseInt(sub1, jinzhi);
            int j = Integer.parseInt(sub2, jinzhi);
            int ans = i - j;
            if (ans >= 0) {
                System.out.print(ANS_INTEGER + " ");
            } else {
                System.out.print(ANS_NAGATIVE + " ");
            }
            if (jinzhi == 2) {
                System.out.println(Integer.toBinaryString(ans));
            } else if (jinzhi == 8) {
                System.out.println(Integer.toOctalString(ans));
            } else if (jinzhi == 16) {
                System.out.println(Integer.toHexString(ans));
            } else {
                System.out.println(test(ans, jinzhi));
            }
        }
    }

    /*
     * 进制转换函数
     * value 需要转换的十进制数
     * base   需要转换的进制*/
    public static  String  test(int value,int base){
        char[]  baseCh={'0','1','2','3','4','6','6','7','8','9','a','b','c','d','e','f'};
        //短除法
        String s="";
        while(true){
            s+=baseCh[value%base];
            value/=base;
            if(value==0){
                break;
            }
        }
        char[] ch=s.toCharArray();
        //双指针,反转字符串
        int left=0,right=ch.length-1;
        while(left<right){
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        return new String(ch);
    }

}
