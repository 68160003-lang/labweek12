public class TestBottle1 {
    public static void main(String[] args) {

        Bottle1 b1 = new Bottle1(7, 0);    // ขวด 7 ลิตร
        Bottle1 b2 = new Bottle1(10, 0);   // ขวด 10 ลิตร

        System.out.println("----------- Start -----------");
        b1.showInfo();
        b2.showInfo();

        // Step 1 เติมน้ำเต็มขวด 10 ลิตร
        System.out.println("\nStep 1: Fill bottle 10 litre");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b2.filled();

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        // Step 2 เทจาก 10 ไป 7 จนเต็ม
        System.out.println("\nStep 2: Pour from 10L to 7L until full");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b2.pourUntilFull(b1);

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        // Step 3 เทน้ำจากขวด 7 ลิตรทิ้งให้หมด
        System.out.println("\nStep 3: Empty bottle 7 litre");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b1.pourAll();

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        // Step 4 เทน้ำจาก 10 ไป 7 ให้หมด
        System.out.println("\nStep 4: Pour all from 10L to 7L");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b2.pourAll(b1);

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        // Step 5 เติม 10 ลิตรอีกครั้ง
        System.out.println("\nStep 5: Fill bottle 10 litre again");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b2.filled();

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        // Step 6 เทจาก 10 ไป 7 จนเต็ม
        System.out.println("\nStep 6: Pour from 10L to 7L until full");
        System.out.println("Before:");
        b1.showInfo();
        b2.showInfo();

        b2.pourUntilFull(b1);

        System.out.println("After:");
        b1.showInfo();
        b2.showInfo();

        System.out.println("\nResult: Bottle 10 litre has 6 litres.");
    }
}
