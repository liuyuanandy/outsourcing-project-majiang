package com.majiang.majianglibrary;

import android.graphics.Path;
import android.graphics.PathMeasure;

import com.majiang.majianglibrary.bean.PathOption;

import java.util.ArrayList;

public class PathUtil {
    public static String pathToString(ArrayList<PathOption> options) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < options.size(); i ++) {
            sb.append(options.get(i).getOption()).append(",").append(options.get(i).getX()).append(",").append(options.get(i).getY()).append(";");
        }
        return sb.toString();
    }
    public static Path stringToPath(String pathString) {
        Path path = new Path();
        String[] points = pathString.split(";");
        for (String pointStr : points) {
            String[] coords = pointStr.split(",");
            String option = coords[0];
            float x = Float.parseFloat(coords[1]);
            float y = Float.parseFloat(coords[2]);
            if (option.equals("moveTo")) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }
        return path;
    }
}
