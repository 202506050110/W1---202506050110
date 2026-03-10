/**
 * 温度转换程序：支持交互式、命令行参数、批量文件转换三种模式
 * 实现摄氏/华氏双向互转，含基础异常处理
 */
public class TemperatureConverter {
    // 摄氏转华氏公式：F = C × 9/5 + 32
    public static double celsiusToFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32.0;
    }

    // 华氏转摄氏公式：C = (F - 32) × 5/9
    public static double fahrenheitToCelsius(double f) {
        return (f - 32.0) * 5.0 / 9.0;
    }

    // 统一打印转换结果，避免代码重复
    private static void printResult(double value, String unit) {
        if (unit.startsWith("C")) {
            System.out.printf("%.1f °C = %.2f °F%n", value, celsiusToFahrenheit(value));
        } else if (unit.startsWith("F")) {
            System.out.printf("%.1f °F = %.2f °C%n", value, fahrenheitToCelsius(value));
        } else {
            System.out.println("未知单位，请使用 C 或 F");
        }
    }

    public static void main(String[] args) {
        // 加分项1：命令行参数模式（直接传 温度 单位）
        if (args.length >= 2 && !args[0].endsWith(".txt")) {
            try {
                printResult(Double.parseDouble(args[0]), args[1].toUpperCase());
            } catch (NumberFormatException e) {
                System.out.println("参数错误：第一个参数必须是数字（如 36.6）");
            }
            return;
        }

        // 加分项2：批量文件转换模式（传txt文件名，按行读取温度）
        if (args.length == 1 && args[0].endsWith(".txt")) {
            System.out.println("批量转换结果：");
            try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(args[0]))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;
                    String[] parts = line.split("\\s+");
                    if (parts.length >= 2) {
                        try {
                            printResult(Double.parseDouble(parts[0]), parts[1].toUpperCase());
                        } catch (NumberFormatException e) {
                            System.out.println("跳过无效行：" + line);
                        }
                    } else {
                        System.out.println("跳过无效行：" + line);
                    }
                }
            } catch (java.io.IOException e) {
                System.out.println("文件读取失败：" + e.getMessage());
            }
            return;
        }

        // 基础模式：交互式输入
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("请输入温度与单位（如 36.6 C）: ");
        String[] input = scanner.nextLine().trim().split("\\s+");
        scanner.close();

        if (input.length < 2) {
            System.out.println("输入格式错误，请按「数字 单位」输入");
            return;
        }
        try {
            printResult(Double.parseDouble(input[0]), input[1].toUpperCase());
        } catch (NumberFormatException e) {
            System.out.println("温度必须是有效数字！");
        }
    }
}