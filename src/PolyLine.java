public class PolyLine {
    private Point[] points;

    public PolyLine() {
        this.points = new Point[0];
    }

    public PolyLine(Point[] points) {
        if (points == null) {
            this.points = new Point[0];
        } else {
            this.points = new Point[points.length];
            for (int i = 0; i < points.length; i++) {
                this.points[i] = points[i];
            }
        }
    }

    public String toString() {
        if (points.length == 0) {
            return "Линия []";
        }

        StringBuilder result = new StringBuilder("Линия [");
        for (int i = 0; i < points.length; i++) {
            result.append(points[i]);
            if (i < points.length - 1) {
                result.append(",");
            }
        }
        result.append("]");
        return result.toString();
    }

    public Line[] getLines() {
        if (points.length < 2) {
            return new Line[0];
        }

        Line[] lines = new Line[points.length - 1];
        for (int i = 0; i < points.length - 1; i++) {
            lines[i] = new Line(points[i], points[i + 1]);
        }
        return lines;
    }

    public double getLength() {
        if (points.length < 2) {
            return 0.0;
        }

        double totalLength = 0.0;
        for (int i = 0; i < points.length - 1; i++) {
            Line line = new Line(points[i], points[i + 1]);
            totalLength += line.getLength();
        }
        return totalLength;
    }

    public Point getPoint(int index) {
        if (index >= 0 && index < points.length) {
            return points[index];
        }
        return null;
    }

    public void setPoint(int index, Point newPoint) {
        if (index >= 0 && index < points.length && newPoint != null) {
            points[index] = newPoint;
        }
    }
}