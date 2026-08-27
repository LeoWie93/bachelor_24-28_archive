        JMenuItem dec = new JMenuItem("Toggle Green Decorator");
        editMenu.add(dec);
        dec.addActionListener(e -> {
                List<Figure> s = getSelection();
                clearSelection();
                for (Figure f : s) {
                    Figure f2 = null;
                    if (f instanceof GreenDecorator greenDec) {
                        f2 = greenDec.getInner();
                    } else {
                        f2 = new GreenDecorator(f);
                    }
                    getModel().removeFigure(f);
                    getModel().addFigure(f2);
                    addToSelection(f2);
                }
            }
        );
