package LeetCode.Arrays.Miscellaneous;

public class Minimum_Lights_to_Illuminate_a_Road {

    public static void main(String[] args) {
        Minimum_Lights_to_Illuminate_a_Road classObj = new Minimum_Lights_to_Illuminate_a_Road();
        int res = classObj.minLights(new int[]{0,0,0,0});
        System.out.println("Res : " + res);
    }

    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] workingBulbs = new boolean[n];

        // fill all the existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                workingBulbs[i] = true;
                fillWorkingBulbs(lights, workingBulbs, i);
            }
        }

        int additionalBulbs = 0;

        for (int i = 0; i < n; i++) {
            if (i <= n-2 && !workingBulbs[i] && !workingBulbs[i+1]) {
                additionalBulbs++;
                workingBulbs[i] = true;
                workingBulbs[i+1] = true;
                if (i+2 < n) {
                    workingBulbs[i+2] = true;
                }
            }
            else if (!workingBulbs[i]) {
                additionalBulbs++;
                workingBulbs[i] = true;
            }
        }

        return additionalBulbs;
    }

    public void fillWorkingBulbs(int[] lights, boolean[] workingBulbs, int indx) {

        int v = lights[indx];

        for (int i = Math.max(0, indx - v); i < indx; i++) {
            workingBulbs[i] = true;
        }

        for (int i = indx + 1; i <= Math.min(lights.length - 1, indx + v); i++) {
            workingBulbs[i] = true;
        }

    }

}
