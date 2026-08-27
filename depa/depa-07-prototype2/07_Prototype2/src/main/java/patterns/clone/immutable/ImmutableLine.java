package patterns.clone.immutable;

import java.awt.*;

public class ImmutableLine {
    private final Point start, end;

    public ImmutableLine(Point start, Point end) {
        this.start = (Point) start.clone();
        this.end = (Point) end.clone();
    }

    public ImmutableLine(ImmutableLine another) {
        this.start = (Point) another.start.clone();
        this.end = (Point) another.end.clone();
    }

    public ImmutableLine setStartPoint(Point point) {
        return new ImmutableLine(point, this.end);
    }

    public ImmutableLine setEndPoint(Point point) {
        return new ImmutableLine(this.start, point);
    }

    public Point getStartPoint() {
        return (Point) this.start.clone();
    }

    public Point getEndPoint() {
        return (Point) this.end.clone();
    }

    @Override
    public ImmutableLine clone() {
        return new ImmutableLine(this);
    }

    @Override
    public String toString() {
        return String.format("Line[start=%s, end=%s]", this.start, end);
    }
}
