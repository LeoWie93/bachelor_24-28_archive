/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */
package jdraw.std;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;

import jdraw.figures.GroupFigure;
import jdraw.figures.decorators.*;
import jdraw.framework.*;
import jdraw.grids.Gridx20;
import jdraw.grids.Gridx50;

/**
 * The StdContext class provides a standard implementation of the DrawContext
 * interface for the JDraw application. It manages the interaction between the
 * user interface and the drawing model, including the creation and handling of
 * menus, tools, and file operations. The context also initializes and manages
 * the available drawing tools, and sets up menu actions for editing and
 * managing figures within the drawing.
 * <p>
 * StdContext includes standard implementations of common menu items such as
 * Undo, Redo, Select All, and Clear. It also supports file operations such as
 * Open and Save through the use of file choosers with specific filters for
 * supported file formats.
 * <p>
 * This class acts as a central controller within the JDraw application,
 * facilitating the coordination of user actions, tool management, and model
 * updates.
 *
 * @author Dominik Gruntz &amp; Christoph Denzler
 * @version 2.6
 * @see DrawView
 * @see DrawModel
 * @see DrawTool
 * @see Figure
 * @see MyDrawCommandHandler
 */
@SuppressWarnings("serial")
public class StdContext extends AbstractContext {

    /**
     * Constructs a standard context with a default set of drawing tools.
     *
     * @param view the view that is displaying the actual drawing
     */
    public StdContext(DrawView view) {
        this(view, null, null);
    }

    /**
     * Constructs a standard context. The drawing tools available can be customized
     * by providing a list of tool factories.
     *
     * @param view          the view that is displaying the actual drawing
     * @param toolFactories a list of DrawToolFactories that are available to the
     *                      user
     */
    public StdContext(DrawView view, List<DrawToolFactory> toolFactories, List<DecoratorFactory> decoratorFactories) {
        super(view, toolFactories, decoratorFactories);
    }

    /**
     * Creates and initializes the "Edit" menu, providing options for undoing and
     * redoing actions, selecting all figures, clearing the drawing, and adjusting
     * the order of figures within the model.
     *
     * @return the initialized "Edit" menu
     */
    @Override
    protected JMenu createEditMenu() {
        JMenu editMenu = new JMenu("Edit");

        final JMenuItem undo = new JMenuItem("Undo");
        undo.setAccelerator(KeyStroke.getKeyStroke("control Z"));
        editMenu.add(undo);
        undo.addActionListener(e -> {
            final DrawCommandHandler h = getModel().getDrawCommandHandler();
            if (h.undoPossible()) {
                h.undo();
            }
        });

        final JMenuItem redo = new JMenuItem("Redo");
        redo.setAccelerator(KeyStroke.getKeyStroke("control Y"));
        editMenu.add(redo);
        redo.addActionListener(e -> {
            final DrawCommandHandler h = getModel().getDrawCommandHandler();
            if (h.redoPossible()) {
                h.redo();
            }
        });

        editMenu.addSeparator();

        JMenuItem sa = new JMenuItem("Select All");
        sa.setAccelerator(KeyStroke.getKeyStroke("control A"));
        editMenu.add(sa);
        sa.addActionListener(e -> {
            getModel().getFigures().forEachOrdered(f -> getView().addToSelection(f));
            getView().repaint();
        });

        editMenu.addSeparator();

        editMenu.add("Cut").setEnabled(false);
        editMenu.add("Copy").setEnabled(false);
        editMenu.add("Paste").setEnabled(false);

        editMenu.addSeparator();

        JMenuItem clear = new JMenuItem("Clear");
        editMenu.add(clear);
        clear.addActionListener(e -> {
            getModel().removeAllFigures();
        });

        editMenu.addSeparator();

        JMenuItem group = new JMenuItem("Group");
        editMenu.addChangeListener(e -> group.setEnabled(this.getView().getSelection().size() > 1));
        group.addActionListener(e -> {
            List<Figure> selection = this.getView().getSelection();

            if (selection != null && selection.size() > 1) {
                this.getModel().getDrawCommandHandler().beginScript();
                GroupFigure groupFigure = new GroupFigure(selection);

                selection.forEach(f -> {
                    this.getModel().getDrawCommandHandler().addCommand(new RemoveFigureCommand(getModel(), f));
                    this.getModel().removeFigure(f);
                });
                this.getView().clearSelection();

                this.getModel().getDrawCommandHandler().addCommand(new AddFigureCommand(getModel(), groupFigure));

                this.getModel().addFigure(groupFigure);
                this.getView().addToSelection(groupFigure);

                this.getModel().getDrawCommandHandler().endScript();
            }
        });

        editMenu.add(group);

        JMenuItem ungroup = new JMenuItem("Ungroup");
        editMenu.addChangeListener(e -> ungroup.setEnabled(!this.getView().getSelection().isEmpty()));
        ungroup.addActionListener(e -> {
            List<Figure> selection = this.getView().getSelection();
            if (selection != null && !selection.isEmpty()) {
                for (Figure selectedFigure : selection) {
                    //TODO handle and unpack decorators? LWI 01.12.2025
                    if (selectedFigure instanceof GroupFigure) {
                        this.getView().removeFromSelection(selectedFigure);
                        this.getModel().removeFigure(selectedFigure);

                        ((GroupFigure) selectedFigure).getFigureParts().forEach(f -> {
                            this.getModel().addFigure(f);
                        });

                    }
                }
            }
        });

        editMenu.add(ungroup);

        editMenu.addSeparator();

        JMenu orderMenu = new JMenu("Order...");
        JMenuItem frontItem = new JMenuItem("Bring To Front");
        frontItem.addActionListener(e -> bringToFront(getView().getModel(), getView().getSelection()));
        orderMenu.add(frontItem);
        JMenuItem backItem = new JMenuItem("Send To Back");
        backItem.addActionListener(e -> sendToBack(getView().getModel(), getView().getSelection()));
        orderMenu.add(backItem);
        editMenu.add(orderMenu);

        JMenu gridMenu = new JMenu("Grid...");
        JMenuItem noGrid = new JMenuItem("No Grid");
        noGrid.addActionListener(e -> {
            this.getView().setGrid(null);
            System.out.println("Set grid to null");
        });
        gridMenu.add(noGrid);

        JMenuItem fiveGrid = new JMenuItem("Gridx50");
        DrawGrid gridx50 = new Gridx50();
        fiveGrid.addActionListener(e -> {
            this.getView().setGrid(gridx50);
            System.out.println("Set grid to gridx50");
        });
        gridMenu.add(fiveGrid);

        JMenuItem twentyGrid = new JMenuItem("Gridx20");
        DrawGrid gridx20 = new Gridx20();
        twentyGrid.addActionListener(e -> {
            this.getView().setGrid(gridx20);
            System.out.println("Set grid to gridx50");
        });
        gridMenu.add(twentyGrid);

        //TODO snapgrid? interface needs to be extended

        editMenu.add(gridMenu);

        //Decorators
        JMenu decsMenu = new JMenu("Decorators...");
        this.getDecoratorFactories().forEach(decoratorFactory -> {
            JMenuItem item = new JMenuItem(decoratorFactory.getName());
            item.addActionListener(decoratorFactory.createActionListener(this));
            decsMenu.add(item);
        });

        editMenu.add(decsMenu);

        JMenuItem colorRedDecoratorItem = new JMenuItem("Color Red Decorator");
        colorRedDecoratorItem.addActionListener(e -> {
            List<Figure> selected = this.getView().getSelection();
            this.getView().clearSelection();

            for (Figure figure : selected) {
                this.getView().getModel().removeFigure(figure);
                ColorRedDecorator colorRedDec = new ColorRedDecorator(figure);
                this.getView().getModel().addFigure(colorRedDec);
            }
        });

        JMenuItem immovableDecoratorItem = new JMenuItem("Immovable Decorator");
        immovableDecoratorItem.addActionListener(e -> {
            List<Figure> selected = this.getView().getSelection();
            this.getView().clearSelection();

            for (Figure figure : selected) {
                this.getView().getModel().removeFigure(figure);
                ImmovableFigureDecorator immovableDecorator = new ImmovableFigureDecorator(figure);
                this.getView().getModel().addFigure(immovableDecorator);
            }
        });

        JMenuItem animatedDecorator = new JMenuItem("Animated Decorator");
        animatedDecorator.addActionListener(e -> {
            List<Figure> selected = this.getView().getSelection();
            this.getView().clearSelection();

            for (Figure figure : selected) {
                this.getView().getModel().removeFigure(figure);
                AnimatedFigureDecorator animatedFigureDecorator = new AnimatedFigureDecorator(figure);
                this.getView().getModel().addFigure(animatedFigureDecorator);
            }
        });


        return editMenu;
    }

    /**
     * Creates and initializes the "File" menu, providing options for opening, saving,
     * and exiting the application. It sets up file choosers with filters for supported
     * file formats to manage file input and output operations.
     *
     * @return the initialized "File" menu
     */
    @Override
    protected JMenu createFileMenu() {
        JMenu fileMenu = new JMenu("File");

        JMenuItem open = new JMenuItem("Open");
        fileMenu.add(open);
        open.setAccelerator(KeyStroke.getKeyStroke("control O"));
        open.addActionListener(e -> doOpen());

        JMenuItem save = new JMenuItem("Save");
        save.setAccelerator(KeyStroke.getKeyStroke("control S"));
        fileMenu.add(save);
        save.addActionListener(e -> doSave());

        JMenuItem exit = new JMenuItem("Exit");
        fileMenu.add(exit);
        exit.addActionListener(e -> System.exit(0));

        return fileMenu;
    }

    /**
     * Registers the default drawing tools available in the context, starting with the
     * rectangle tool. Additional tools can be added as needed.
     */
    @Override
    protected void doRegisterDrawTools() {
        this.getToolFactories().forEach(drawToolFactory -> {
            addTool(drawToolFactory.createTool(this));
        });
    }

    /**
     * Adjusts the order of figures by moving the selected figures to the front of
     * the drawing. This operation repositions the selected figures at the end of
     * the figure list such that it will be drawn last.
     *
     * @param model     the drawing model where the order is adjusted
     * @param selection the figures to be moved to the front
     */
    public void bringToFront(DrawModel model, List<Figure> selection) {
        // the figures in the selection are ordered according to the order in the model
        List<Figure> orderedSelection = model.getFigures().filter(f -> selection.contains(f)).collect(Collectors.toList());
        Collections.reverse(orderedSelection);
        int pos = (int) model.getFigures().count();
        for (Figure f : orderedSelection) {
            model.setFigureIndex(f, --pos);
        }
    }

    /**
     * Adjusts the order of figures by moving the selected figures to the back of
     * the drawing. This operation repositions the selected figures at the beginning
     * of the figure list such that it will be drawn first.
     *
     * @param model     the drawing model where the order is adjusted
     * @param selection the figures to be moved to the back
     */
    public void sendToBack(DrawModel model, List<Figure> selection) {
        // the figures in the selection are ordered according to the order in the model
        List<Figure> orderedSelection = model.getFigures().filter(f -> selection.contains(f)).collect(Collectors.toList());
        int pos = 0;
        for (Figure f : orderedSelection) {
            model.setFigureIndex(f, pos++);
        }
    }

    /**
     * Handles the saving of a drawing to a file. Opens a file chooser dialog that
     * allows the user to select a location and format for saving the current
     * drawing. The writing of a graphics needs to be implemented.
     */
    private void doSave() {
        JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
        chooser.setDialogTitle("Save Graphic");
        chooser.setDialogType(JFileChooser.SAVE_DIALOG);

        chooser.setFileFilter(new FileNameExtensionFilter("JDraw Graphics (*.draw)", "draw"));
        chooser.addChoosableFileFilter(new FileNameExtensionFilter("JDraw Graphics (*.xml)", "xml"));
        chooser.addChoosableFileFilter(new FileNameExtensionFilter("JDraw Graphics (*.json)", "json"));

        int res = chooser.showSaveDialog(this);

        if (res == JFileChooser.APPROVE_OPTION) {
            // save graphic
            File file = chooser.getSelectedFile();
            FileFilter filter = chooser.getFileFilter();
            if (filter instanceof FileNameExtensionFilter fnef) {
                var ext = fnef.getExtensions()[0];
                if (!fnef.accept(file)) {
                    file = new File(chooser.getCurrentDirectory(), file.getName() + "." + ext);
                }
                switch (fnef.getExtensions()[0]) {
                    case "draw":
                        List<Figure> clones = getModel().getFigures().map(f -> f.clone()).toList();
                        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                            for (Figure f : clones) {
                                oos.writeObject(f);
                            }
                            oos.writeObject(null);
                        } catch (IOException e) {
                            System.out.println(e);
                        }
                        break;

                    default:
                        System.out.printf("save current graphic to file %s using format %s%n", file.getName(), ext);
                }
            } else {
                System.out.println("Graphic cannot be saved: unknown filter");
            }
        }
    }

    /**
     * Handles the opening of a new drawing from a file. Opens a file chooser dialog
     * that allows the user to select a drawing file to open. Currently, this dialog
     * accepts files with the .draw extension, but the real import needs to be
     * implemented.
     */
    private void doOpen() {
        JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
        chooser.setDialogTitle("Open Graphic");
        chooser.setDialogType(JFileChooser.OPEN_DIALOG);
        chooser.setFileFilter(new FileNameExtensionFilter("JDraw Graphics (*.draw)", "draw"));
        int res = chooser.showOpenDialog(this);

        if (res == JFileChooser.APPROVE_OPTION) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(chooser.getSelectedFile()));
                DrawModel m = getModel();
                m.removeAllFigures();
                while (true) {
                    try {
                        Object x = ois.readObject();
                        if (x == null) {
                            break;
                        }
                        m.addFigure((Figure) x);
                    } catch (ClassNotFoundException e) {
                        // ignore unknown figures
                        System.out.println("Figure not found, " + e.getMessage());
                    }
                }
                ois.close();
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }

}
