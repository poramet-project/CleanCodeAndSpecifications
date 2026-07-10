package lab;

/**
 * ==========================================================================
 *  ส่วน B — ฝึกเขียน Spec (JavaDoc) เอง
 * --------------------------------------------------------------------------
 *  โค้ดข้างล่างนี้ "ทำงานถูกต้องแล้ว" — ห้ามแก้ตัวโค้ด
 *  หน้าที่ของนิสิต: อ่านโค้ด แล้วเติม JavaDoc ให้แต่ละเมธอด
 *
 *  ต้องมีอย่างน้อย:
 *    - บรรทัดสรุปว่าเมธอด "ทำอะไร" (what, ไม่ใช่ how)
 *    - @param   ของทุกพารามิเตอร์ พร้อมข้อจำกัด (pre-condition)
 *    - @return  อธิบายค่าที่คืน (post-condition)
 *    - @throws  ทุก exception ที่โยน พร้อมเงื่อนไข
 * ==========================================================================
 */
public class Specs {

    /**
     * หา index ใน Array จากตัวเลขที่ผู้ใช้กรอกเข้ามา
     * @param arr Array ประเภทตัวเลข, ต้องไม่เป็น null
     * @param key ตัวเลข, ต้องไม่เป็น null
     * @return index ที่มีค่าตรงกับตัวเลขที่ผู้ใช้กรอกเข้ามา
     * @throws IllegalArgumentException เมื่อ arr มีค่าเป็น null
     */
    // TODO ข้อ 4: เขียน JavaDoc ให้เมธอดนี้
    public static int firstIndexOf(int[] arr, int key) {
        if (arr == null) throw new IllegalArgumentException("arr must not be null");
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) return i;
        return -1;
    }


    // TODO ข้อ 5: เขียน JavaDoc ให้เมธอดนี้
    /**
     * คำนวณพื้นที่วงกลม
     * @param radius เลขทศนิยม,ต้องมีค่าเป็นบวก
     * @return พื้นที่วงกลม
     * @throws IllegalArgumentException เมื่อ radius < 0
     */
    public static double circleArea(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        return Math.PI * radius * radius;
    }

    // TODO ข้อ 6: เขียน JavaDoc ให้เมธอดนี้
    //   (เมธอดนี้ตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก;
    //    input null ให้คืน string ว่าง)
    /**
     * รับข้อความจากผู้ใช้พร้อมตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก
     * @param s ข้อความ,ต้องไม่เป็นค่า null
     * @return "" เมื่อ s มีค่าเป็น null
     * @retutn ชุดข้อความพิมพ์เล็กที่ตัดช่องว่างหน้าหลัง
     */
    public static String normalize(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }
}
