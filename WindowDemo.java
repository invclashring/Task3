package ru.vsu.cs.course1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Deque;

public class WindowDemo extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JRadioButton customQueueRadio;
    private JRadioButton standardQueueRadio;

    public WindowDemo() {
        setTitle("Перестановка элементов очереди");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Ввод данных"));

        inputArea = new JTextArea(3, 40);
        inputArea.setText("5 -3 0 8 -2 0 7 -1 4");
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputPanel.add(inputScroll, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton processButton = new JButton("Обработать");
        JButton loadFileButton = new JButton("Загрузить из файла");

        buttonPanel.add(processButton);
        buttonPanel.add(loadFileButton);

        JPanel radioPanel = new JPanel(new FlowLayout());
        customQueueRadio = new JRadioButton("Самописная очередь", true);
        standardQueueRadio = new JRadioButton("Стандартная очередь");

        ButtonGroup group = new ButtonGroup();
        group.add(customQueueRadio);
        group.add(standardQueueRadio);

        radioPanel.add(customQueueRadio);
        radioPanel.add(standardQueueRadio);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBorder(BorderFactory.createTitledBorder("Результат"));

        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputPanel.add(outputScroll, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(radioPanel, BorderLayout.CENTER);
        mainPanel.add(outputPanel, BorderLayout.SOUTH);

        add(mainPanel);

        processButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processData();
            }
        });

        loadFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadFromFile();
            }
        });
    }

    private void processData() {
        try {
            String input = inputArea.getText().trim();
            if (input.isEmpty()) {
                return;
            }

            String[] tokens = input.split("\\s+");

            Deque<Integer> queue;
            if (customQueueRadio.isSelected()) {
                queue = new SimpleDeque<>();
            } else {
                queue = new java.util.ArrayDeque<>();
            }

            for (String token : tokens) {
                try {
                    queue.add(Integer.parseInt(token));
                } catch (NumberFormatException ex) {
                }
            }

            outputArea.setText("Исходная: " + queueToString(queue) + "\n");

            // Вызываем метод из TaskLogic
            TaskLogic.rearrangeQueue(queue);

            outputArea.append("Результат: " + queueToString(queue));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
        }
    }

    private void loadFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append(" ");
                }
                reader.close();
                inputArea.setText(content.toString().trim());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка чтения файла");
            }
        }
    }

    private String queueToString(Deque<Integer> queue) {
        if (queue.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Integer num : queue) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(num);
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new WindowDemo().setVisible(true);
            }
        });
    }
}