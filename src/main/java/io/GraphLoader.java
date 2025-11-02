package io;
import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class GraphLoader {
    private static final Gson GSON = new Gson();

    public static Dataset load(String path) throws IOException {
        String json = Files.readString(Path.of(path));
        return GSON.fromJson(json, Dataset.class);
    }
}
