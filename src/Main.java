public class Main {
    public static void main(String[] args) {
        Point[] points = {
                new Point(1, 5),
                new Point(2, 8),
                new Point(5, 3),
                new Point(8, 9)
        };
        PolyLine polyLine = new PolyLine(points);

        System.out.println("Созданная ломаная:");
        System.out.println(polyLine);
        System.out.println();

        double polyLineLength = polyLine.getLength();
        System.out.println("Длина ломаной: " + polyLineLength);

        Line[] lines = polyLine.getLines();
        System.out.println("Массив линий ломаной:");
        for (int i = 0; i < lines.length; i++) {
            System.out.println((i + 1) + ". " + lines[i]);
        }

        double linesLength = 0.0;
        for (Line line : lines) {
            linesLength += line.getLength();
        }
        System.out.println("Длина массива линий: " + linesLength);

        System.out.println("Сравнение длин:");
        System.out.println("Длина ломаной: " + polyLineLength);
        System.out.println("Сумма длин линий: " + linesLength);
        boolean lengthsEqual = Math.abs(polyLineLength - linesLength) < 0.0001;
        System.out.println("Длины " + (lengthsEqual ? "совпадают" : "не совпадают"));
        System.out.println();

        Point pointBeforeChange = polyLine.getPoint(1);
        Line firstLineBefore = lines[0];
        Line secondLineBefore = lines[1];

        System.out.println("До изменения точки:");
        System.out.println("Точка [1]: " + pointBeforeChange);
        System.out.println("Линия 1: " + firstLineBefore);
        System.out.println("Линия 2: " + secondLineBefore);

        Point newPoint = new Point(12, 8);
        polyLine.setPoint(1, newPoint);

        Point pointAfterChange = polyLine.getPoint(1);
        lines = polyLine.getLines();
        Line firstLineAfter = lines[0];
        Line secondLineAfter = lines[1];

        System.out.println();
        System.out.println("После изменения точки {2;8} на {12;8}:");
        System.out.println("Точка [1]: " + pointAfterChange);
        System.out.println("Линия 1: " + firstLineAfter);
        System.out.println("Линия 2: " + secondLineAfter);
        System.out.println("Обновленная ломаная: " + polyLine);

        System.out.println();
        System.out.println("Проверка изменений:");
        boolean pointChanged = pointAfterChange.getX() == 12 && pointAfterChange.getY() == 8;
        boolean firstLineChanged = !firstLineBefore.toString().equals(firstLineAfter.toString());
        boolean secondLineChanged = !secondLineBefore.toString().equals(secondLineAfter.toString());

        System.out.println("Точка изменилась: " + pointChanged);
        System.out.println("Линия 1 изменилась: " + firstLineChanged);
        System.out.println("Линия 2 изменилась: " + secondLineChanged);

        boolean allChangesPropagated = pointChanged && firstLineChanged && secondLineChanged;
        System.out.println();
        System.out.println("Все изменения отразились: " + allChangesPropagated);
        System.out.println("Задача " + (allChangesPropagated ? "решена верно" : "не решена"));
    }
}