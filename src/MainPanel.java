
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class MainPanel extends JPanel implements Runnable {
    int a = 1;
    double FPS = 60;
    KeyHandler keyH = new KeyHandler(this);
    MyMouseHandler mouseListener = new MyMouseHandler(this);

    public final int screenWith = Toolkit.getDefaultToolkit().getScreenSize().width;
    public final int screenHeight = Toolkit.getDefaultToolkit().getScreenSize().height;

    Thread mainThread;
    ArrayList<String> names = new ArrayList<>(Arrays.asList("Monika", "Ewa", "Anna", "Piotr", "Asia"));
    ArrayList<int[]> days = new ArrayList<>();
    ArrayList<int[]> daysCopy = new ArrayList<>();

    public MainPanel() {
        this.setPreferredSize(new Dimension(screenWith, screenHeight));
        this.setDoubleBuffered(true);

        this.addKeyListener(keyH);
        this.addMouseListener(mouseListener);
        this.setFocusable(true);

        int[] row1 = new int[31];
        days.add(row1);
        int[] row2 = new int[31];
        days.add(row2);
        int[] row3 = new int[31];
        days.add(row3);
        int[] row4 = new int[31];
        days.add(row4);
        int[] row5 = new int[31];
        days.add(row5);

        threadRun();
    }

    public void threadRun() {
        mainThread = new Thread(this);
        mainThread.start();
    }


    @Override
    public void run() {
        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (mainThread != null) {

            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                repaint();
                delta--;
                drawInterval++;
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Tahoma", Font.PLAIN, 12));

        drawMainView(g2);

        for (int i = 0; i < 31; i++) {
            g2.drawString(String.valueOf(i + 1), 115 + (i * 45), 290);
        }

        for (int i = 0; i < names.size(); i++) {
            g2.drawString(names.get(i), 40, 325 + (i * 45));
        }

        for (int i = 0; i < 31; i++) {
            for (int j = 0; j < names.size(); j++) {
                g2.drawLine(100 + (i * 45), 300 + (j * 45), 145 + (i * 45), 300 + (j * 45));
                g2.drawLine(100 + (i * 45), 345 + (j * 45), 145 + (i * 45), 345 + (j * 45));
                g2.drawLine(100 + (i * 45), 300 + (j * 45), 100 + (i * 45), 345 + (j * 45));
                g2.drawLine(145 + (i * 45), 300 + (j * 45), 145 + (i * 45), 345 + (j * 45));
            }
        }

        g2.setFont(new Font("Tahoma", Font.PLAIN, 12));
        for (int i = 0; i < names.size(); i++) {
            int[] currentArray = days.get(i);
            for (int j = 0; j < 31; j++) {
                if (currentArray[j] == 0) {
                    g2.drawString("", 120 + (j * 45), 320 + (i * 45));
                } else if (currentArray[j] == 1) {
                    g2.drawString("D / U", 110 + (j * 45), 325 + (i * 45));
                } else if (currentArray[j] == 2) {
                    g2.drawString("N / U", 110 + (j * 45), 325 + (i * 45));
                } else if (currentArray[j] == 3) {
                    g2.drawString("U", 110 + (j * 45), 325 + (i * 45));
                } else if (currentArray[j] == 4) {
                    g2.drawString("W", 110 + (j * 45), 325 + (i * 45));
                } else if (currentArray[j] == 8) {
                    g2.drawString("D", 110 + (j * 45), 325 + (i * 45));
                } else if (currentArray[j] == 9) {
                    g2.drawString("N", 110 + (j * 45), 325 + (i * 45));
                }
            }

        }
    }

    private void drawMainView(Graphics2D g2) {
        g2.setFont(new Font("Tahoma", Font.BOLD, 42));
        g2.drawString("GRAFIK", (Toolkit.getDefaultToolkit().getScreenSize().width / 2) - 100, 150);
        g2.setFont(new Font("Tahoma", Font.BOLD, 14));
        int WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width;
        int HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height;
        String[] buttonsNames = {"1 - Stwórz grafik", "2 - Predyspozycje", "3/ESC - Wyjście"};

        for (int i = 1; i < 4; i++) {
            g2.drawRect((WIDTH / 10) * (2 * i) - 5, (HEIGHT / 15) * 11 - 5, (WIDTH / 10) + 10, (HEIGHT / 15) + 10);
            g2.setColor(Color.GRAY);
            g2.fillRect((WIDTH / 10) * (2 * i), (HEIGHT / 15) * 11, (WIDTH / 10), (HEIGHT / 15));
            g2.setColor(Color.BLACK);
            g2.drawString(buttonsNames[i - 1], ((WIDTH / 10) * (2 * i)) + 15, ((HEIGHT / 15) * 11) + 30);
        }
    }

    public void click(int X, int Y) {
        if (X >= 100 && X <= 1500) {
            if (Y >= 300 && Y <= 525) {
                int xValue = X - 100;
                int yValue = Y - 300;
                int xMultiplier = xValue / 45;
                int yMultiplier = yValue / 45;
                int[] presentArray = days.get(yMultiplier);
                if (presentArray[xMultiplier] == 0) {
                    presentArray[xMultiplier] = 1; //  D/U
                } else if (presentArray[xMultiplier] == 1) {
                    presentArray[xMultiplier] = 2; //  N/U
                } else if (presentArray[xMultiplier] == 2) {
                    presentArray[xMultiplier] = 3; // U
                } else if (presentArray[xMultiplier] == 3) {
                    presentArray[xMultiplier] = 4; // W
                } else if (presentArray[xMultiplier] == 4) {
                    presentArray[xMultiplier] = 8; // W
                } else if (presentArray[xMultiplier] == 8) {
                    presentArray[xMultiplier] = 9; // W
                } else if (presentArray[xMultiplier] == 9) {
                    presentArray[xMultiplier] = 0; // W
                }
                days.set(yMultiplier, presentArray);
            }
        }
        if (X >= 310 && X <= 455) {
            if (Y >= 630 && Y <= 680) {
                randomGeneric();

            }
        }
        if (X >= 615 && X <= 760) {
            if (Y >= 630 && Y <= 680) {
                System.out.println("Włączono przycisk 2");
            }
        }
        if (X >= 920 && X <= 1060) {
            if (Y >= 630 && Y <= 680) {
                int exitChoose = JOptionPane.showConfirmDialog(null, "Czy chcesz zamknac aplikacje?",
                        "Zamkniecie", JOptionPane.YES_NO_OPTION);
                if (exitChoose == 0) {
                    System.exit(0);
                }
            }
        }
    }

    private void randomGeneric() {
        // 0 - Dowolne
        // 1 - D/U
        // 2 - N/U
        // 3 - U
        // 4 - W
        // 8 - D
        // 9 - N
        daysCopy = days;
        int[] numbersOfShifts = new int[names.size()];
        Random rand = new Random();
        ArrayList<String> availablePersons = new ArrayList<>();
        for (int i = 1; i < 5; i++) {
            availablePersons.add(names.get(i));
        }

        int randomPerson;
        boolean[] isDayInMonth = new boolean[31];
        boolean[] isNightInMonth = new boolean[31];
        for (int i = 0; i < names.size(); i++) {
            for (int j = 0; j < days.get(i).length; j++) {
                if (days.get(i)[j] == 8) {
                    isDayInMonth[j] = true;
                }
                if (days.get(i)[j] == 9) {
                    isNightInMonth[j] = true;
                }
            }
        }

        for (int i = 0; i < 31; i++) {
            if (!isNightInMonth[i]) {
                do {
                    randomPerson = rand.nextInt(availablePersons.size());
                    if (numbersOfShifts[randomPerson + 1] < 14) {
                        if (days.get(randomPerson + 1)[i] != 1 && days.get(randomPerson + 1)[i] != 3 && days.get(randomPerson + 1)[i] != 4 && days.get(randomPerson + 1)[i] != 8) {
                            if(i==0){
                                days.get(randomPerson + 1)[i] = 9;
                                numbersOfShifts[randomPerson + 1]++;
                                isNightInMonth[i] = true;
                            }else if(days.get(randomPerson + 1)[i-1] != 8){
                                days.get(randomPerson + 1)[i] = 9;
                                numbersOfShifts[randomPerson + 1]++;
                                isNightInMonth[i] = true;
                            }
                        }
                    }
                } while (!isNightInMonth[i]);
            }
        }
        for (int i = 0; i < 31; i++) {
            if (!isDayInMonth[i]) {
                do {
                    if (numbersOfShifts[1] == 14 && numbersOfShifts[2] == 14 && numbersOfShifts[3] == 14 && numbersOfShifts[4] == 14) {
                        randomPerson = -1;
                    } else {
                        randomPerson = rand.nextInt(availablePersons.size());
                    }

                    if (numbersOfShifts[randomPerson + 1] < 14) {
                        if (days.get(randomPerson + 1)[i] != 2 && days.get(randomPerson + 1)[i] != 3 && days.get(randomPerson + 1)[i] != 4 && days.get(randomPerson + 1)[i] != 9) {
                            if(i==0){
                                days.get(randomPerson + 1)[i] = 8;
                                numbersOfShifts[randomPerson + 1]++;
                                isDayInMonth[i] = true;
                            }else if(days.get(randomPerson + 1)[i-1] != 9){
                                days.get(randomPerson + 1)[i] = 8;
                                numbersOfShifts[randomPerson + 1]++;
                                isDayInMonth[i] = true;
                            }
                        }
                    }
                    if (availablePersons.isEmpty()) {
                        days.get(0)[i] = 8;
                        numbersOfShifts[randomPerson + 1]++;
                        isDayInMonth[i] = true;
                    }
                } while (!isDayInMonth[i]);
            }
        }

        System.out.println("Ilość zmian:");
        System.out.println(names.get(0) + ": " + numbersOfShifts[0]);
        System.out.println(names.get(1) + ": " + numbersOfShifts[1]);
        System.out.println(names.get(2) + ": " + numbersOfShifts[2]);
        System.out.println(names.get(3) + ": " + numbersOfShifts[3]);
        System.out.println(names.get(4) + ": " + numbersOfShifts[4]);
    }
}
