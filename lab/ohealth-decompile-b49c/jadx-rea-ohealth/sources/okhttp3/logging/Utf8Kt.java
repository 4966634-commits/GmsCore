package okhttp3.logging;

import com.oplus.aiunit.vision.l22;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/l22;", "", "isProbablyUtf8", "(Lcom/oplus/aiunit/vision/l22;)Z", "okhttp-logging-interceptor"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(@NotNull l22 isProbablyUtf8) {
        Intrinsics.checkNotNullParameter(isProbablyUtf8, "$this$isProbablyUtf8");
        try {
            l22 l22Var = new l22();
            isProbablyUtf8.l0(l22Var, 0L, RangesKt.coerceAtMost(isProbablyUtf8.getSize(), 64L));
            for (int i = 0; i < 16; i++) {
                if (l22Var.c0()) {
                    return true;
                }
                int iW0 = l22Var.w0();
                if (Character.isISOControl(iW0) && !Character.isWhitespace(iW0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
