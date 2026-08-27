package patterns.factory.gui;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import patterns.factory.gui.Components.ActionListener;
import patterns.factory.gui.Components.Component;

import java.util.LinkedList;
import java.util.List;

public class FXComponentsStrategy implements ComponentStrategy {
    @Override
    public Components.Frame newFrame(String title) {
        return new ComponentsFX.FrameFX(title);
    }

    @Override
    public Components.Button newButton(String label, ActionListener listener) {
        return new ComponentsFX.ButtonFX(label, listener);
    }

    @Override
    public Components.Field newField(int width, boolean enabled) {
        return new ComponentsFX.FieldFX(width, enabled);
    }

    @Override
    public Components.Label newLabel(String text) {
        return new ComponentsFX.LabelFX(text);
    }
}
