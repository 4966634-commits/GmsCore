package autodispose2;

import com.oplus.aiunit.vision.zv0;

/* loaded from: classes9.dex */
public class OutsideScopeException extends RuntimeException {
    public OutsideScopeException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        if (!zv0.b) {
            return this;
        }
        return super.fillInStackTrace();
    }
}
