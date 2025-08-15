package com.ex.TextEditor;

public class MementoPatternDemo {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.type("Hello ");
        history.push(editor.save());

        editor.type("World!");
        history.push(editor.save());

        editor.type(" This won't stay.");

        System.out.println("Current Text: " + editor.getText());

        // Undo
        editor.restore(history.pop());
        System.out.println("After Undo: " + editor.getText());

        editor.restore(history.pop());
        System.out.println("After Second Undo: " + editor.getText());
    }
}