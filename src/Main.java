/* Lab1.1
public class Main {
    public static void main(String[] args)
    {
        Turtle azakaza = new Turtle();
        for (int i = 0; i < 36; i++)
        {
            azakaza.forward(50);
            azakaza.left(100);
        }
        azakaza.up();
        azakaza.forward(50);
        azakaza.down();
        azakaza.penColor("orange");
        for (int i = 0; i < 3; i++)
        {
            azakaza.forward(60);
            azakaza.left(120);
        }
        azakaza.up();
        azakaza.forward(80);
        azakaza.down();
        azakaza.penColor("pink");
        for (int i = 0; i < 4; i++)
        {
            azakaza.forward(90);
            azakaza.left(90);
        }
    }
}
*/

//Lab1.2
public class Main {
    public static void main(String[] args) {
        Turtle azakaza = new Turtle();
        azakaza.speed(1);
        // ท้องฟ้า
        Turtle.bgcolor(new java.awt.Color(15, 25, 60));

        // หิมะตก
        for (int i = 0; i < 80; i++) {
            azakaza.up();
            azakaza.setPosition(Math.random() * 500 - 250, Math.random() * 400 - 150);
            azakaza.dot("white", 2 + Math.random() * 4);
        }

        // หิมะที่พื้น
        azakaza.penColor("white");
        azakaza.width(8);
        for (int y = -175; y >= -250; y -= 6) {
            azakaza.up();
            azakaza.setPosition(-250, y);
            azakaza.down();
            azakaza.setPosition(250, y);
        }

        // ต้น
        azakaza.penColor(new java.awt.Color(80, 45, 15));
        azakaza.width(3);
        for (int y = -170; y <= -120; y += 2) {
            azakaza.up();
            azakaza.setPosition(-20, y);
            azakaza.down();
            azakaza.setPosition(20, y);
        }

        // ใบไม้
        double[] base = {-120, -55, 10};
        double[] half = {130, 105, 80};
        int[] green = {90, 115, 140};
        for (int i = 0; i < 3; i++) {
            azakaza.penColor(new java.awt.Color(0, green[i], 45));
            for (int h = 0; h <= 110; h += 2) {
                double w = half[i] * (110 - h) / 110;
                azakaza.up();
                azakaza.setPosition(-w, base[i] + h);
                azakaza.down();
                azakaza.setPosition(w, base[i] + h);
            }
        }
        double[][] ribbon = {{-90, -100, 55, -65}, {-70, -40, 45, -5}, {-48, 25, 28, 60}};
        azakaza.penColor("gold");
        azakaza.width(4);
        for (double[] r : ribbon) {
            azakaza.up();
            azakaza.setPosition(r[0], r[1]);
            azakaza.down();
            azakaza.setPosition(r[2], r[3]);
        }

        // ลูกบอลประดับ
        double[][] ball = {{-65, -100}, {0, -95}, {65, -105}, {-35, -68}, {30, -90},
                {-45, -20}, {5, -38}, {55, -30}, {-20, 5}, {30, 20},
                {-25, 48}, {10, 70}, {-5, 92}};
        String[] color = {"red", "gold", "deepskyblue", "hotpink"};
        azakaza.up();
        for (int i = 0; i < ball.length; i++) {
            azakaza.setPosition(ball[i][0], ball[i][1]);
            azakaza.dot(color[i % 4], 14);
            azakaza.setPosition(ball[i][0] - 2, ball[i][1] + 2);
            azakaza.dot("white", 4);   // แสงสะท้อน
        }

        // กล่องของขวัญแดง
        azakaza.penColor("firebrick");
        azakaza.width(3);
        for (int y = -195; y <= -155; y += 2) {
            azakaza.up();
            azakaza.setPosition(-110, y);
            azakaza.down();
            azakaza.setPosition(-60, y);
        }

        // กล่องของขวัญเขียว
        azakaza.penColor("lime");
        for (int y = -195; y <= -165; y += 2) {
            azakaza.up();
            azakaza.setPosition(55, y);
            azakaza.down();
            azakaza.setPosition(100, y);
        }

        // ริบบิ้นบนกล่อง
        azakaza.penColor("gold");
        azakaza.width(6);
        azakaza.up();
        azakaza.setPosition(-85, -195);
        azakaza.down();
        azakaza.setPosition(-85, -155);
        azakaza.up();
        azakaza.setPosition(77, -195);
        azakaza.down();
        azakaza.setPosition(77, -165);

        // ดาว
        azakaza.width(4);
        azakaza.up();
        azakaza.setPosition(0, 155);
        azakaza.setDirection(288);
        azakaza.down();
        for (int i = 0; i < 5; i++) {
            azakaza.forward(44);
            azakaza.right(144);
        }
        azakaza.up();
        azakaza.setPosition(0, 132);
        azakaza.dot("gold", 20);

        // ซานต้า
        // รองเท้า
        azakaza.penColor("black");
        azakaza.width(3);
        for (int y = -178; y <= -158; y += 2) {
            azakaza.up();
            azakaza.setPosition(165, y);
            azakaza.down();
            azakaza.setPosition(179, y);
            azakaza.up();
            azakaza.setPosition(191, y);
            azakaza.down();
            azakaza.setPosition(205, y);
        }

        // ตัว
        azakaza.penColor("red");
        for (int h = 0; h <= 65; h += 2) {
            double w = 36 - h * 14 / 65.0;
            azakaza.up();
            azakaza.setPosition(185 - w, -155 + h);
            azakaza.down();
            azakaza.setPosition(185 + w, -155 + h);
        }

        // แขนขวา
        azakaza.width(12);
        azakaza.up();
        azakaza.setPosition(167, -100);
        azakaza.down();
        azakaza.setPosition(145, -128);
        azakaza.up();
        azakaza.setPosition(203, -100);
        azakaza.down();
        azakaza.setPosition(230, -75);

        // ขอบเสื้อ
        azakaza.penColor("white");
        azakaza.width(8);
        azakaza.up();
        azakaza.setPosition(150, -154);
        azakaza.down();
        azakaza.setPosition(220, -154);
        azakaza.up();
        azakaza.setPosition(185, -95);
        azakaza.down();
        azakaza.setPosition(185, -152);

        // เข็มขัด
        azakaza.penColor("black");
        azakaza.up();
        azakaza.setPosition(156, -130);
        azakaza.down();
        azakaza.setPosition(214, -130);
        azakaza.up();
        azakaza.setPosition(185, -130);
        azakaza.dot("gold", 12);   // หัวเข็มขัด

        // ถุงมือ
        azakaza.setPosition(145, -128);
        azakaza.dot("white", 14);
        azakaza.setPosition(230, -75);
        azakaza.dot("white", 14);

        // หน้า
        azakaza.setPosition(185, -75);
        azakaza.dot(new java.awt.Color(255, 215, 180), 40);

        // หนวด
        azakaza.setPosition(171, -87);
        azakaza.dot("white", 18);
        azakaza.setPosition(185, -93);
        azakaza.dot("white", 24);
        azakaza.setPosition(199, -87);
        azakaza.dot("white", 18);
        azakaza.setPosition(179, -82);
        azakaza.dot("white", 11);
        azakaza.setPosition(191, -82);
        azakaza.dot("white", 11);

        // ตา,จมูก
        azakaza.setPosition(178, -69);
        azakaza.dot("black", 5);
        azakaza.setPosition(192, -69);
        azakaza.dot("black", 5);
        azakaza.setPosition(185, -76);
        azakaza.dot("salmon", 8);

        // หมวก
        azakaza.penColor("red");
        azakaza.width(3);
        for (int h = 0; h <= 32; h += 2) {
            double w = 20 - h * 20 / 32.0;
            double x = 185 + h * 15 / 32.0;   // ปลายหมวกเอียงขวา
            azakaza.up();
            azakaza.setPosition(x - w, -60 + h);
            azakaza.down();
            azakaza.setPosition(x + w, -60 + h);
        }

        // ขอบหมวก,ปอมปอม
        azakaza.penColor("white");
        azakaza.width(8);
        azakaza.up();
        azakaza.setPosition(165, -59);
        azakaza.down();
        azakaza.setPosition(205, -59);
        azakaza.up();
        azakaza.setPosition(201, -27);
        azakaza.dot("white", 13);

        azakaza.hide();
    }
}