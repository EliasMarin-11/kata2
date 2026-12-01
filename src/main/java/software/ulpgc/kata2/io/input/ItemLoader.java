package software.ulpgc.kata2.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface ItemLoader<T> {
    List<T> load(InputStream input) throws IOException;
}