    package ru.riskov.geometry;

    public class Triangle extends Figure {
        private Point2D p1, p2, p3;

        public Triangle(Point2D p1, Point2D p2, Point2D p3) {
            this.p1 = p1;
            this.p2 = p2;
            this.p3 = p3;
        }

        public Point2D getP1() { return p1; }
        public Point2D getP2() { return p2; }
        public Point2D getP3() { return p3; }

        public void setP1(Point2D p1) { this.p1 = p1; }
        public void setP2(Point2D p2) { this.p2 = p2; }
        public void setP3(Point2D p3) { this.p3 = p3; }

        private double distance(Point2D a, Point2D b) {
            return Math.sqrt(Math.pow(a.getX() - b.getX(), 2) + Math.pow(a.getY() - b.getY(), 2));
        }

        @Override
        public double square() {
            double a = distance(p1, p2);
            double b = distance(p2, p3);
            double c = distance(p3, p1);
            double p = (a + b + c) / 2;
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }

        @Override
        public String toString() {
            return "Треугольник (точки: " + p1 + ", " + p2 + ", " + p3 + ")";
        }
    }