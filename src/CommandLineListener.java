import labs.GradeTracker;
import labs.ScreenTimeTracker;
import labs.StudyTracker;

import java.util.Scanner;

public class CommandLineListener {
    private final Scanner scanner = new Scanner(System.in);
    private final CommandController commandController = new CommandController(scanner);
    private final StudyTracker studyTracker = new StudyTracker(scanner);
    private final GradeTracker gradeTracker = new GradeTracker(scanner);
    private final ScreenTimeTracker screenTimeTracker = new ScreenTimeTracker(scanner);


    public void listen() {

        while (true) {
            System.out.print("\nInput command: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String cmd = scanner.nextLine();
            try {
                CommandEnum commandEnum = CommandEnum.valueOf(cmd.toUpperCase());
                switch (commandEnum) {

                    case STUDYPLANNER:
                        studyTracker.run();
                        break;

                    case GRADETRACKER:
                        gradeTracker.run();
                        break;

                    case SCREENTIMETRACKER:
                        screenTimeTracker.run();
                        break;

                    case PRINTTRIANGLE:
                        commandController.printTriangles();
                        break;

                }


            } catch (IllegalArgumentException exception) {
                System.out.println("Unknown command , please use help  ");
            }
        }
    }
}
