package Projects.DocumentEditor;

public class DocumentEditor {

    interface DocumentElement {

        void render();

    }

    public static class TextElement implements DocumentElement {

        @Override
        
        public void render() {

            System.out.println("Adding text to the document");

        }

    }

    public static class ImageElement implements DocumentElement {

        @Override

        public void render() {

            System.out.println("Adding Image to the document");

        }

    }

    public static class Editor {

        void add(DocumentElement documentElement) {

            documentElement.render();
            
        }
    }


    public static void main() {

        Editor editor = new Editor();
        editor.add(new TextElement());
        editor.add(new ImageElement());
        
    }

}
