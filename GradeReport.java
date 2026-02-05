public static void executeGradeReport(double score) {

    if (validateScore(score) == false) {
        System.out.println("Invalid Score");
        return;
    }

    char grade = calculateLetterGrade(score);
    displayPerformanceMessage(grade);
}
