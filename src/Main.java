import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        System.out.println("Factory method pattern:");
        ContentFactory quizFactory = new QuizFactory();
        Content quiz = quizFactory.createContent();
        quiz.render();

        ContentFactory videoFactory = new VideoFactory();
        Content video = videoFactory.createContent();
        video.render();

        ContentFactory assignmentFactory = new AssignmentFactory();
        Content assignment = assignmentFactory.createContent();
        assignment.render();

        System.out.println("\nAbstract factory pattern:");
        System.out.println("\nSTEM related content");
        CourseThemeFactory stemFactory = new STEMFactory();
        ThemedQuiz stemQuiz = stemFactory.createQuiz();
        ThemedVideo stemVideo = stemFactory.createVideo();
        ThemedAssignment stemAssignment = stemFactory.createAssignment();

        stemQuiz.render();
        stemVideo.render();
        stemAssignment.render();

        System.out.println("\nArts related content");
        CourseThemeFactory artsFactory = new ArtsFactory();
        ThemedQuiz artsQuiz = artsFactory.createQuiz();
        ThemedVideo artsVideo = artsFactory.createVideo();
        ThemedAssignment artsAssignment = artsFactory.createAssignment();

        artsQuiz.render();
        artsVideo.render();
        artsAssignment.render();
    }
}
