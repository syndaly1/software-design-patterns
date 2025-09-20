interface ThemedQuiz {
    void render();
}
interface ThemedVideo {
    void render();
}
interface ThemedAssignment {
    void render();
}

class STEMQuiz implements ThemedQuiz {
    public void render() {
        System.out.println("Rendering STEM Quiz with equations and formulas...");
    }
}
class STEMVideo implements ThemedVideo {
    public void render() {
        System.out.println("Playing STEM Video with scientific animations...");
    }
}
class STEMAssignment implements ThemedAssignment {
    public void render() {
        System.out.println("Displaying STEM Assignment with problem sets...");
    }
}

class ArtsQuiz implements ThemedQuiz {
    public void render() {
        System.out.println("Rendering Arts Quiz with creative questions...");
    }
}
class ArtsVideo implements ThemedVideo {
    public void render() {
        System.out.println("Playing Arts Video with visuals and storytelling...");
    }
}
class ArtsAssignment implements ThemedAssignment {
    public void render() {
        System.out.println("Displaying Arts Assignment with essay topics...");
    }
}

interface CourseThemeFactory {
    ThemedQuiz createQuiz();
    ThemedVideo createVideo();
    ThemedAssignment createAssignment();
}

class STEMFactory implements CourseThemeFactory {
    public ThemedQuiz createQuiz() { return new STEMQuiz(); }
    public ThemedVideo createVideo() { return new STEMVideo(); }
    public ThemedAssignment createAssignment() { return new STEMAssignment(); }
}

class ArtsFactory implements CourseThemeFactory {
    public ThemedQuiz createQuiz() { return new ArtsQuiz(); }
    public ThemedVideo createVideo() { return new ArtsVideo(); }
    public ThemedAssignment createAssignment() { return new ArtsAssignment(); }
}
