package Projects.DocumentEditor;

public class DocumentEditor {

    abstract class DocumentUpdator {

        abstract void add();

    }

    public class AddText extends DocumentUpdator {

        @Override
        
        public void add() {

            System.out.println("Adding text to the document");

        }

    }

    public class AddImage extends DocumentUpdator {

        @Override

        public void add() {

            System.out.println("Adding Image to the document");

        }

    }

    public class Editor {

        DocumentUpdator documentUpdator;

        public Editor(DocumentUpdator documentUpdator){

            this.documentUpdator = documentUpdator;

        }

        void save() {

            documentUpdator.add();

        }
    }


    public static void main() {

        DocumentEditor documentEditor = new DocumentEditor();
        DocumentEditor.DocumentUpdator addText= documentEditor.new AddText();
        DocumentEditor.DocumentUpdator addImage= documentEditor.new AddImage();

        DocumentEditor.Editor textEditor = documentEditor.new Editor(addText);
        textEditor.save();
        DocumentEditor.Editor imageEditor = documentEditor.new Editor(addImage);
        imageEditor.save();
        
    }

}
