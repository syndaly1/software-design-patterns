interface Content {
    void render();
}

class Quiz implements Content {
    public void render() {
        System.out.println("Rendering a Quiz...");
    }
}

class Video implements Content {
    public void render() {
        System.out.println("Playing a Video...");
    }
}

class Assignment implements Content {
    public void render() {
        System.out.println("Displaying an Assignment...");
    }
}

abstract class ContentFactory {
    public abstract Content createContent();
}

class QuizFactory extends ContentFactory {
    public Content createContent() {
        return new Quiz();
    }
}

class VideoFactory extends ContentFactory {
    public Content createContent() {
        return new Video();
    }
}

class AssignmentFactory extends ContentFactory {
    public Content createContent() {
        return new Assignment();
    }
}

