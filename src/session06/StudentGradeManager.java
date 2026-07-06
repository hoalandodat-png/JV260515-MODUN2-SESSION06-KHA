package session06;

import java.util.Scanner;

public class StudentGradeManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Khai báo mảng 1 chiều để lưu trữ điểm
        float[] grades = null;
        int choice = 0;

        do {
            // Hiển thị Menu Console
            System.out.println("****************QUẢN LÝ ĐIỂM SV****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = 0; // Bắt lỗi nếu người dùng nhập chữ thay vì số
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(scanner.nextLine());
                    if (n > 0) {
                        grades = new float[n]; // Khởi tạo mảng với kích thước n
                        for (int i = 0; i < n; i++) {
                            System.out.print("Nhập điểm của sinh viên thứ " + (i + 1) + ": ");
                            grades[i] = Float.parseFloat(scanner.nextLine());
                        }
                        System.out.println("Đã nhập điểm thành công!");
                    } else {
                        System.out.println("Số lượng sinh viên phải lớn hơn 0.");
                    }
                    break;

                case 2:
                    if (kiemTraMangTonTai(grades)) {
                        System.out.print("Danh sách điểm sinh viên: ");
                        for (float grade : grades) {
                            System.out.print(grade + "  ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    if (kiemTraMangTonTai(grades)) {
                        float sum = 0;
                        for (float grade : grades) {
                            sum += grade;
                        }
                        float avg = sum / grades.length;
                        System.out.printf("Điểm trung bình của sinh viên: %.2f\n", avg);
                    }
                    break;

                case 4:
                    if (kiemTraMangTonTai(grades)) {
                        // Khởi tạo max, min bằng phần tử đầu tiên của mảng
                        float max = grades[0];
                        float min = grades[0];

                        // Thuật toán tìm kiếm tuần tự
                        for (int i = 1; i < grades.length; i++) {
                            if (grades[i] > max) max = grades[i];
                            if (grades[i] < min) min = grades[i];
                        }
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 5:
                    if (kiemTraMangTonTai(grades)) {
                        int passed = 0;
                        int failed = 0;
                        for (float grade : grades) {
                            if (grade >= 5) {
                                passed++;
                            } else {
                                failed++;
                            }
                        }
                        System.out.println("Số lượng sinh viên ĐẠT (>= 5): " + passed);
                        System.out.println("Số lượng sinh viên TRƯỢT (< 5): " + failed);
                    }
                    break;

                case 6:
                    if (kiemTraMangTonTai(grades)) {
                        // Sử dụng thuật toán sắp xếp nổi bọt (Bubble Sort) để sắp xếp mảng
                        for (int i = 0; i < grades.length - 1; i++) {
                            for (int j = i + 1; j < grades.length; j++) {
                                if (grades[i] > grades[j]) {
                                    // Hoán vị
                                    float temp = grades[i];
                                    grades[i] = grades[j];
                                    grades[j] = temp;
                                }
                            }
                        }
                        System.out.println("Đã sắp xếp điểm theo thứ tự TĂNG DẦN! (Chọn chức năng số 2 để xem lại)");
                    }
                    break;

                case 7:
                    if (kiemTraMangTonTai(grades)) {
                        int excellent = 0;
                        for (float grade : grades) {
                            if (grade >= 8) {
                                excellent++;
                            }
                        }
                        System.out.println("Số lượng sinh viên Đạt loại GIỎI và XUẤT SẮC (>= 8): " + excellent);
                    }
                    break;

                case 8:
                    System.out.println("Đã thoát chương trình quản lý. Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại (1-8).");
            }

            System.out.println(); // Dòng trống để phân cách các lần hiển thị menu

        } while (choice != 8);

        scanner.close();
    }

    /**
     * Hàm phụ trợ kiểm tra xem người dùng đã nhập điểm (chức năng 1) chưa
     * trước khi thực hiện các chức năng tính toán khác.
     */
    private static boolean kiemTraMangTonTai(float[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Dữ liệu trống! Vui lòng chọn chức năng số 1 để nhập điểm trước.");
            return false;
        }
        return true;
    }
}
