package org.pyrite_engine;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.Gdx;

public class Utils {
    public static FileHandle getClassPath(String filepath) {
        return Gdx.files.classpath(filepath);
    }

    public static FileHandle getInternalPath(String filepath) {
        return Gdx.files.internal(filepath);
    }
}
