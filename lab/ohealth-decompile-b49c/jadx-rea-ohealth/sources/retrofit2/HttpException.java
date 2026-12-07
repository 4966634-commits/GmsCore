package retrofit2;

import com.oplus.aiunit.vision.f1h;
import java.util.Objects;

/* loaded from: classes6.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient f1h<?> response;

    public HttpException(f1h<?> f1hVar) {
        super(getMessage(f1hVar));
        this.code = f1hVar.b();
        this.message = f1hVar.g();
        this.response = f1hVar;
    }

    private static String getMessage(f1h<?> f1hVar) {
        Objects.requireNonNull(f1hVar, "response == null");
        return "HTTP " + f1hVar.b() + " " + f1hVar.g();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public f1h<?> response() {
        return this.response;
    }
}
