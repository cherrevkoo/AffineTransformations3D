package ru.vsu.cs.cg.cherevko_d_e.task3.affineTransformation;

import com.cgvsu.model.Model;
import com.cgvsu.math.Vector3f;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;
import com.min.matrix.Matrix4f;
import com.min.vect.Vector4f;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws Exception {
        String inputPath = "data/WrapSkull.obj";
        String outputPath = "data/WrapSkull_output.obj";

        String fileContent = Files.readString(Path.of(inputPath));

        Model model = ObjReader.read(fileContent);

        float sx = 1.2f, sy = 1.2f, sz = 1.2f;
        float angleXdeg = 30f, angleYdeg = 0f, angleZdeg = 0f;
        float tx = 2.0f, ty = 1.0f, tz = 0.5f;

        Matrix4f scaleM   = AffineTransforms.scale(sx, sy, sz);
        Matrix4f rotXM    = AffineTransforms.rotateX((float) Math.toRadians(angleXdeg));
        Matrix4f rotYM    = AffineTransforms.rotateY((float) Math.toRadians(angleYdeg));
        Matrix4f rotZM    = AffineTransforms.rotateZ((float) Math.toRadians(angleZdeg));
        Matrix4f transM   = AffineTransforms.translate(tx, ty, tz);

        ArrayList<Vector3f> vertices = model.getVertices();

        for (int i = 0; i < vertices.size(); i++) {
            Vector3f v = vertices.get(i);

            Vector4f vec = new Vector4f(v.getX(), v.getY(), v.getZ(), 1.0f);

            vec = scaleM.multiplyVec(vec);
            vec = rotXM.multiplyVec(vec);
            vec = rotYM.multiplyVec(vec);
            vec = rotZM.multiplyVec(vec);
            vec = transM.multiplyVec(vec);

            Vector3f newV = new Vector3f(vec.x, vec.y, vec.z);
            vertices.set(i, newV);
        }

        ObjWriter.write(model, outputPath);

        System.out.println("Готово! Результат записан в " + outputPath);
    }
}