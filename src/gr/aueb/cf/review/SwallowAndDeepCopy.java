package gr.aueb.cf.review;

public class SwallowAndDeepCopy {

    public static void main(String[] args) {

    }

    public static int[] deepCopy(int[] arr) {
        int[] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }

    /**
     * Shallow copy of an array of Strings but it is safe
     * because String are immutable objects.
     *
     * @param arr the source array
     * @return the destination array
     */

    public static String[] shallowCopy(String[] arr) {
        String[] destinationArr = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }

    /**
     * Shallow copy of a two-dimensional array of ints.
     *
     * @param arr the source array.
     * @return the destination array.
     */

    public static int[][] swallowCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }

    /**
     * Deep copy of a two-dimensional array of ints.
     * @param arr the source array.
     * @return the destination array
     */

    public static int[][] deepCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                destinationArr[i][j] = arr[i][j];
            }
        }

        return destinationArr;
    }
}
