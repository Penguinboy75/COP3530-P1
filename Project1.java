import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/** holds the body of the program, and all the accompanying methods within 
 *  @author Sean Wilford, N01620374
 *  @version 1.0
 *  @since 2026-10-01
 */
public class Project1 {
        /** displays a string for debugging purposes, can be commented out to the debugging messages to be removed from the console output
         *  @param display the string to display for debugging
         *  @return void
         */
        public static void debugDisplay(String display){
        //System.out.printf("You've reached: %s\n", display);
    }
        /** Prints in the format [A, B, C, D]
         *  @param strArray the array of strings to display
         *  @return void
         * 
         */
        public static void printListA(String[] strArray){
            System.out.print("[");
            for (int i = 0; i < strArray.length; i++) {
                System.out.printf("%s", strArray[i]);
                if (i < strArray.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        /** Prints each string on a separate line
         *  @param strArray the array of strings to display
         *  @return void
         */
        public static void printListB(String[] strArray){
            for (int i = 0; i < strArray.length; i++) {
                System.out.printf("%s\n", strArray[i]);
            }
        }
        /** displays all the options for the user to select from
         *  @param none
         *  @return void
         */
        public static void printOptions(){
        System.out.println("Please select one of the following:");
        System.out.println("[1] Display List Ordered");
        System.out.println("[2] Display Full Names");
        System.out.println("[3] Display Single Names");
        System.out.println("[4] Display Name Statistics");
        System.out.println("[5] Display Names with Even Length");
        System.out.println("[6] Display Names with Odd Length");
        System.out.println("[7] Display Names not Capitalized");
        System.out.println("[8] Display Most Frequent Name");
        System.out.println("[9] Enter new list of Names");
        System.out.println("[0] Quit Program");
    }
        // begin Functional Methods
    /** displays the list of names in alphabetical order, ignoring case
     * @param listNames the array of strings to display
     * @return void
     */
/*1*/   public static void displayListOrdered(String[] listNames){ /*FUNCTIONAL*/
        debugDisplay("displayListOrdered");
        String[] temparray = listNames.clone();
        Arrays.sort(temparray, String.CASE_INSENSITIVE_ORDER);
        printListA(temparray);
    } // end displayListOrdered
    /** only displays full names
     * @param listNames the array of strings to display
     * @return void
     */
/*2*/   public static void displayFullNames(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayFullNames");
        // this currently has to use 2 temp lists, and idk if i like it so i may fix it later
        String[] tempList = new String[listNames.length];
        int j = 0;
        for (String Name : listNames) {
            if (Name.contains(" ")){
                tempList[j] = Name;
                j++;
            }
        }
        if (j == 0){
            System.out.println("No Full Names Found");
            return;
        }
        // j represents the desired length of the new array, so we need to create a new array with that length
        // im opting to do it this way, because we hadn't learned about ArrayLists yet, and redoing it would require a lot of refactoring perfectly useable code
        String[] finalList = new String[j];
        for (int i = 0; i < tempList.length; i++) {
            if (tempList[i] != null) {
                finalList[i] = tempList[i];
            }
        }
        printListB(finalList);
    } // end displayFullNames
    /** only displays single names
     * @param listNames the array of strings to display
     * @return void
     */
/*3*/   public static void displaySingleNames(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displaySingleNames");
        // this currently has to use 2 temp lists, and idk if i like it so i may fix it later
        String[] tempList = new String[listNames.length];
        int j = 0;
        for (int i = 0; i < listNames.length; i++) {
            if (!listNames[i].contains(" ")){
                tempList[j] = listNames[i];
                j++;
            }
        }
        // j represents the desired length of the new array, so we need to create a new array with that length
        if (j == 0){
            System.out.println("No Single Names Found");
            return;
        }
        String[] finalList = new String[j];
        for (int i = 0; i < tempList.length; i++) {
            if (tempList[i] != null) {
                finalList[i] = tempList[i];
            }
        }
        printListB(finalList);
    } // end displaySingleNames
    /** displays various statistics about the lists
     * including the number of names, the total number of letters, the average name length, the shortest name,
     * the longest name, and the population standard deviation of the name lengths
     * @param listNames the array of strings to display
     * @return void
     */
/*4*/   public static void displayNameStatistics(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayNameStatistics");
        // Name Count: 10
        int nameCount = listNames.length;
        System.out.println("Name Count: " + nameCount);
        // Letter Count Total: 82
        int letterCount = 0;
        for (int i = 0; i < listNames.length; i++) {
            letterCount += listNames[i].length(); // Currently includes spaces THATS BAD
            if (listNames[i].contains(" ")) {
                letterCount -= 1; // remove the space from the count
            }
        }
        System.out.println("Letter Count Total: " + letterCount);
        // Avg Name Length: 8.20
        double avgNameLength = (double) letterCount / nameCount;
        System.out.printf("Avg Name Length: %.2f\n", avgNameLength);
        // Shortest Name: Noah
        String shortestName = listNames[0];
        for (int i = 1; i < listNames.length; i++) {
            if (listNames[i].length() < shortestName.length()) {
                shortestName = listNames[i];
            }
        }
        System.out.println("Shortest Name: " + shortestName);
        // Longest Name: Isabella Martinez
        String longestName = listNames[0];
        for (int i = 1; i < listNames.length; i++) {
            if (listNames[i].length() > longestName.length()) {
                longestName = listNames[i];
            }
        }
        System.out.println("Longest Name: " + longestName);
        // Population Standard Deviation: 3.66
        double variance = 0.0;
        double stdDev;

        // rename the variables so it looks cleaner
        double μ = avgNameLength;
        int n = listNames.length;
        // Calculate Σ(xi - μ)²
        for (int i = 0; i < listNames.length; i++) {
            int xi = listNames[i].replace(" ", "").length(); // discounts spaces
            variance += Math.pow(xi - μ, 2);
        }

        // Calculate σ² = Σ(xi - μ)² / n
        variance = variance / n;

        // Calculate σ = √variance
        stdDev = Math.sqrt(variance);

        System.out.printf("Population Standard Deviation: %.2f%n", stdDev);
    } // end displayNameStatistics
    /** only displays names with even length
     * @param listNames the array of strings to display
     * @return void
     */
/*5*/   public static void displayNamesEvenLength(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayNamesEven");
        String[] tempList = new String[listNames.length];
        // HELPER LIST
        int[] nameLengths = new int[listNames.length];
        for (int i = 0; i < listNames.length; i++) {
            nameLengths[i] = listNames[i].replace(" ", "").length();
        }
        // END HELPER LIST
        int j = 0;
        for (int i = 0; i < listNames.length; i++) {
            if (nameLengths[i] % 2 == 0){
                tempList[j] = listNames[i];
                j++;
            }
        }
        if (j == 0){
            System.out.println("No Names with Even Length Found");
            return;
        }
        // j represents the desired length of the new array, so we need to create a new array with that length
        String[] finalList = new String[j];
        for (int i = 0; i < tempList.length; i++) {
            if (tempList[i] != null) {
                finalList[i] = tempList[i];
            }
        }
        printListB(finalList);
    } // end displayNamesEven
    /** only displays names with odd length
     * @param listNames the array of strings to display
     * @return void
     */
/*6*/   public static void displayNamesOddLength(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayNamesOdd");
        String[] tempList = new String[listNames.length];
        // HELPER LIST
        int[] nameLengths = new int[listNames.length];
        for (int i = 0; i < listNames.length; i++) {
            nameLengths[i] = listNames[i].replace(" ", "").length();
        }
        // END HELPER LIST
        int j = 0;
        for (int i = 0; i < listNames.length; i++) {
            if (nameLengths[i] % 2 == 1){
                tempList[j] = listNames[i];
                j++;
            }
        }
        if (j == 0){
            System.out.println("No Odd Length Names Found");
            return;
        }
        // j represents the desired length of the new array, so we need to create a new array with that length
        String[] finalList = new String[j];
        for (int i = 0; i < tempList.length; i++) {
            if (tempList[i] != null) {
                finalList[i] = tempList[i];
            }
        }
        printListB(finalList);
    } // end displayNamesOdd
    /** only displays names in lowercase
     * @param listNames the array of strings to display
     * @return void
     */
/*7*/   public static void displayNamesLowerCase(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayNamesLowerCase");
        // step 1, break up the original array into each individual word, and store them in a new array
        // step 2, check if each word is lowercase, if it is, add it to a new array
        // I'm actually using an arraylist here, because I don't know how many words will be lowercase, and I we learend about arrayLists already.
        ArrayList<String> lowerCaseList = new ArrayList<>();
        for (String name : listNames) {
            String[] words = name.split(" ");
            for (String word : words) {
                if (word.equals(word.toLowerCase())) {
                    lowerCaseList.add(word);
                } // if the word is already lowercase, add it to the list
            }
        }
        for (String name : lowerCaseList) {
            System.out.println(name);
        }
    } // end displayNamesLowerCase
    /** displays the most frequent name, and its quantity
     * @param listNames the array of strings to display
     * @return void
     */
/*8*/   public static void displayMostFrequent(String[] listNames){/*FUNCTIONAL*/
        debugDisplay("displayMostFrequent");
        int maxFreq = 0;
        String mostFrequentName = "";
        for (int i = 0; i < listNames.length; i++){
            int currFreq = 0;
            for (int j = 0; j < listNames.length; j++){
                if (listNames[i].equals(listNames[j])){
                    currFreq++;
                }
            }
            if (currFreq > maxFreq){
                maxFreq = currFreq;
                mostFrequentName = listNames[i];
            }
        }
        if (maxFreq == 1){
            System.out.println("No Most Frequent Name");
        }
        else System.out.printf("Most Frequent Name: %s, Occurrences: %d\n", mostFrequentName, maxFreq);
    } // end displayMostFrequent
    /** enters new names from user input
     * @return array of strings containing the new names
     */
/*9*/   public static String[] enterNewNames(){/*FUNCTIONAL*/
        Scanner scnr = new Scanner(System.in);
        debugDisplay("enterNewNames");
        // Input: List of names in a single string, whether it's just First or First + Last
        // Comma Separated Values
        System.out.println("Please enter a list of names, separated by commas");
        String UI = scnr.nextLine();
        String[] listNames = UI.split(",");
        return listNames;
    } // end enterNewNames
    /** quits the program
     * @return void
     */
/*0*/   public static void quitProgram(){/*FUNCTIONAL*/
        debugDisplay("quitProgram");
        System.out.println("Exiting Program...");
    } // end quitProgram
    // end Useful Methods
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] listNames = enterNewNames();
        int userChoice = -1; // sets it to an invalid number, since we're using 0 to quit the program
        // alternatively, we could use a do-while loop, but I don't particularly enjoy them, and I think this is more readable
        printOptions();
        while (userChoice != 0){ // begin userChoice
            System.out.println("Please provide your choice [0-9]");
            userChoice = sc.nextInt();
            switch (userChoice){
                case 1 -> displayListOrdered(listNames);
                case 2 -> displayFullNames(listNames);
                case 3 -> displaySingleNames(listNames);
                case 4 -> displayNameStatistics(listNames);
                case 5 -> displayNamesEvenLength(listNames);
                case 6 -> displayNamesOddLength(listNames);
                case 7 -> displayNamesLowerCase(listNames);
                case 8 -> displayMostFrequent(listNames);
                case 9 -> listNames = enterNewNames();
                case 0 -> quitProgram();
                default -> System.out.println("Invalid Choice, please select again");
            } // end switch
        } // end while(userInput != 0)        
        sc.close(); // close the scanner object
    } // end main
} // end class project1