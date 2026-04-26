public class ProfileCard {
    public static void main(String[] args) {
        // Personal information stored in named String variables
        String name = "Frank Isdory";                 // The student's full name
        String studentID = "2024-04-02454";           // Unique academic identification number
        String yearOfStudy = "2nd year";            // Current level of the degree program
        String background = "I know C from CS 174.";       // Prior experience with programming languages
        String Goal = "Master Java OOP and build\n\t\t an app using it.";    // What I hope to achieve in this course
        String funFact = "I can play video games\n\t\t the whole day.";       // An interesting personal detail

        // Printing the profile card with a visible border
        System.out.println("==========================================");
        System.out.println("             STUDENT PROFILE              ");
        System.out.println("==========================================");
        System.out.println(" Name           : " + name);
        System.out.println(" Student ID     : " + studentID);
        System.out.println(" Year           : " + yearOfStudy);
        System.out.println("___________________________________________");
        System.out.println(" Background     : " + background);
        System.out.println("___________________________________________");
        System.out.println(" Goal           : " + Goal);
        System.out.println("___________________________________________");
        System.out.println(" Fun Fact       : " + funFact);
        System.out.println("==========================================");
    }
}