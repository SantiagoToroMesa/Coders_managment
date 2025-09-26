package utils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.util.Arrays;

public class JOptionPaneUtils {
    public static void ShowMessage(String message){
        JOptionPane.showMessageDialog(null, message);
    }

    public static void ShowMessageTimed(String message, int milliseconds) {
        JOptionPane pane = new JOptionPane(
                message,
                JOptionPane.INFORMATION_MESSAGE
        );
        JDialog dialog = pane.createDialog("Alerta");

        Timer timer = new Timer(milliseconds, e -> dialog.dispose());
        timer.setRepeats(false);
        timer.start();

        dialog.setVisible(true);
    }

    public static String InputString(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(message + ": ");

            if (input == null) {
                ShowMessage("Entrada cancelada.");
                return null;
            }

            if (input.trim().isEmpty()) {
                ShowMessage("Por favor, ingrese un texto válido.");
            } else {
                return input.trim();
            }
        }
    }

    public static int InputInt(String message) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(message + ": ");
                if (input == null) {
                    ShowMessage("Input cancelado ❌");
                    return -1;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                ShowMessage("Por favor, ingrese un número entero válido.");
            }
        }
    }

    public static double InputDouble(String message) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(message + ": ");
                if (input == null) {
                    ShowMessage("Entrada cancelada.");
                    return -1;
                }
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                ShowMessage("Por favor, ingrese un número decimal válido.");
            }
        }
    }

    public static boolean InputBoolean(String message) {
        int option = JOptionPane.showConfirmDialog(
                null,
                message,
                "Confirmación",
                JOptionPane.YES_NO_OPTION
        );
        return option == JOptionPane.YES_OPTION;
    }

    public static int InputOption(String message, String title, String[] options) {
        return JOptionPane.showOptionDialog(
                null,
                message,
                title,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );
    }

    public static void messagemenu(StringBuilder inventary, String title){
        JTextArea textArea = new JTextArea(inventary.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        JOptionPane.showMessageDialog(null, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }

    public static String InputOptionList(String message, String title, String[] options) {
        JList<String> list = new JList<>(options);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedIndex(0);

        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setPreferredSize(new java.awt.Dimension(250, 150));

        int result = JOptionPane.showConfirmDialog(
                null,
                new Object[]{message, scrollPane},
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION && list.getSelectedValue() != null) {
            return list.getSelectedValue();
        } else {
            ShowMessage("Selección cancelada ❌");
            return null;
        }
    }

    public static void messagemenu(String inventary, String title){
        JTextArea textArea = new JTextArea(inventary);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 300)); // 👈 Ajusta tamaño de ventana

        JOptionPane.showMessageDialog(null, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }


    public static String ShowInfoAndInput(StringBuilder inventary, String title, String mensajeInput) {
        // Área de texto para mostrar el inventario
        JTextArea textArea = new JTextArea(inventary.toString());
        textArea.setEditable(false);
        textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(600, 200)); // 👈 fuerza tamaño del inventario

        // Campo de entrada
        JTextField inputField = new JTextField();
        JPanel inputPanel = new JPanel(new java.awt.BorderLayout(5, 5));
        inputPanel.add(new JLabel(mensajeInput + ": "), java.awt.BorderLayout.WEST);
        inputPanel.add(inputField, java.awt.BorderLayout.CENTER);

        // Panel principal con inventario + input
        JPanel mainPanel = new JPanel(new java.awt.BorderLayout(10, 10));
        mainPanel.add(scrollPane, java.awt.BorderLayout.CENTER);
        mainPanel.add(inputPanel, java.awt.BorderLayout.SOUTH);

        // Mostrar todo en un solo JOptionPane
        int result = JOptionPane.showConfirmDialog(
                null,
                mainPanel,
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            return inputField.getText().trim();
        } else {
            ShowMessage("Selection cancelled ❌");
            return null;
        }
    }

    public static <E extends Enum<E>> String inputEnumOption(String message, String title, Class<E> enumClass) {
        E[] values = enumClass.getEnumConstants();
        String[] options = Arrays.stream(values)
                .map(Enum::name) // convierte cada enum a String (su nombre)
                .toArray(String[]::new);

        String selected = (String) JOptionPane.showInputDialog(
                null,
                message,
                title,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        return selected; // puede ser null si el usuario cancela
    }

    public static void showTable(String title, String[] columnNames, Object[][] data) {
        int lastCol = Math.max(0, columnNames.length - 1);
        showTable(title, columnNames, data, new int[]{lastCol});
    }

    // Método flexible: especificas qué columnas deben tener multi-línea (indices 0-based)
    public static void showTable(String title, String[] columnNames, Object[][] data, int[] multilineCols) {
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla no editable
            }
        };

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("Monospaced", Font.PLAIN, 12));
        table.setRowHeight(24); // altura mínima

        // Ajustes iniciales de ancho de columna (puedes adaptar estos valores)
        TableColumnModel colModel = table.getColumnModel();
        for (int i = 0; i < columnNames.length; i++) {
            int pref = 100; // valor por defecto
            if (i == 0) pref = 50;            // ID
            if (i == 1) pref = 180;           // Product
            if (i == 2) pref = 100;           // Price
            if (i == 3) pref = 80;            // Stock
            colModel.getColumn(i).setPreferredWidth(pref);
        }

        // Aplica renderer multi-línea en las columnas solicitadas
        for (int col : multilineCols) {
            if (col >= 0 && col < colModel.getColumnCount()) {
                colModel.getColumn(col).setCellRenderer(new TextAreaRenderer());
                // dar más ancho a la columna de descripción si queremos
                colModel.getColumn(col).setPreferredWidth(300);
            }
        }

        // Ajustar la altura de filas en función del contenido de las columnas multilínea
        // (usa prepareRenderer para obtener componente y su preferredSize)
        for (int row = 0; row < table.getRowCount(); row++) {
            int maxHeight = table.getRowHeight(); // empieza por la mínima
            for (int col : multilineCols) {
                if (col >= 0 && col < table.getColumnCount()) {
                    TableCellRenderer renderer = table.getCellRenderer(row, col);
                    Component comp = table.prepareRenderer(renderer, row, col);
                    int prefHeight = comp.getPreferredSize().height;
                    maxHeight = Math.max(maxHeight, prefHeight);
                }
            }
            if (maxHeight > table.getRowHeight()) {
                table.setRowHeight(row, maxHeight);
            }
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(900, 420));

        JOptionPane.showMessageDialog(null, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // Renderer que usa JTextArea para permitir wrap y varias líneas
    private static class TextAreaRenderer extends JTextArea implements TableCellRenderer {
        public TextAreaRenderer() {
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText(value == null ? "" : value.toString());
            setFont(table.getFont());

            if (isSelected) {
                setBackground(table.getSelectionBackground());
                setForeground(table.getSelectionForeground());
            } else {
                setBackground(table.getBackground());
                setForeground(table.getForeground());
            }

            // fijar el ancho del textArea para que el preferredSize calcule altura correcta
            int colWidth = table.getColumnModel().getColumn(column).getWidth();
            setSize(new Dimension(colWidth, Integer.MAX_VALUE));

            return this;
        }
    }




}
