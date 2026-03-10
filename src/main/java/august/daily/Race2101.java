package august.daily;

public class Race2101 {

    public static void main(String[] args) {
        int enegy[] = new int[]{1,1,1,1}; //{24,91,63,38,31,63,22,35,91,54,88,46,80,14,12,19,57,92};
        int expr[] = new int[]{1,1,1,50}; //{18,43,36,88,84,21,82,54,61,80,68,54,75,27,99,14,86,95};
        System.out.println(minNumberOfHours(1,1,enegy, expr));
    }

    public static int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        int count = 0;
        for (int i = 0; i < energy.length; i++) {
            int sum = 0;
            int newinitialEnergy = initialEnergy > energy[i] ? initialEnergy : energy[i] + 1;
            count += newinitialEnergy - initialEnergy;
        }
        return count;
    }

    public static int minNumberOfHours2(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        int sumenergy = 0;
        int maxexper = 0;
        for (int k : energy)
            sumenergy += k;
        int needenery = initialEnergy > sumenergy ? 0 : sumenergy + 1 - initialEnergy;
        for (int m : experience) {
            maxexper = Math.max(maxexper, m);
        }
        int needexper = 0;
        if (initialExperience > maxexper) {
            needexper = 0;
        } else {
            needexper = maxexper + 1 - initialExperience;
        }
        for (int i = 0; i < experience.length; i++) {
            if (experience[i] != maxexper) {
                needexper -= experience[i];
            } else {
                break;
            }
        }
        if (needexper > sumenergy) {
            return needexper;
        } else if (needenery > maxexper) {
            return needenery;
        } else {
            return needenery + needexper;
        }
    }




}
