public class ArrayAlgorithms {
    private ArrayAlgorithms(){

    }
    public static double average(int[] numList){
        double count = 0;
        for(int i=0; i<numList.length; i++){
            count+=numList[i];
        }
        return count/numList.length;
    }
    public static int minimum(int[] numList){
        int min = numList[0];
        for(int i=0; i<numList.length; i++){
            if(numList[i]<min){
                min = numList[i];
            }
        }
        return min;
    }
    public static int howManyContain(String[] strList, String target){
        int count =0;
        for(int i=0; i<strList.length; i++){
            if(strList[i].contains(target)){
                count++;
            }
        }
        return count;
    }
    public static String[] stringToArray(String mystr){
        String[] array = new String[mystr.length()];
        for(int i=0; i<mystr.length(); i++){
            String letter = mystr.substring(i, i+1);
            array[i] = letter;
        }
        return array;
    }
    public static void introduceAdults(Person[] people){

    }
}
