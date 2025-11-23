package ru.vsu.cs.cg.cherevko_d_e.task3.affineTransformation;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;

import javax.vecmath.Matrix4f;
import javax.vecmath.Vector4f;
import java.util.ArrayList;

public class ModelTransformer {

    public static void transformModel(Model model, Matrix4f m) {
        ArrayList<Vector3f> vertices = model.getVertices();

        for (int i = 0; i < vertices.size(); i++) {
            Vector3f v = vertices.get(i);

            Vector4f hv = new Vector4f(
                    v.getX(),
                    v.getY(),
                    v.getZ(),
                    1.0f
            );

            m.transform(hv);

            vertices.set(i, new Vector3f(hv.x, hv.y, hv.z));
        }
    }
}