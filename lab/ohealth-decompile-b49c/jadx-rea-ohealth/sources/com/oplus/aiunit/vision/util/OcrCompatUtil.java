package com.oplus.aiunit.vision.util;

import android.content.Context;
import com.oplus.aiunit.vision.r1;
import com.oplus.aiunit.vision.s1;
import com.oplus.aiunit.vision.u9o;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/util/OcrCompatUtil;", "", "()V", "TAG", "", "isCompatOcrSupported", "", "context", "Landroid/content/Context;", "isInternetConnect", "isOcr1Supported", "isOfflineCompatOcrSupported", "isOfflineOcr1Supported", "isOfflineOcr2Supported", "isOnlineOcrSupported", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OcrCompatUtil {

    @NotNull
    public static final OcrCompatUtil INSTANCE = new OcrCompatUtil();

    @JvmStatic
    public static final boolean isCompatOcrSupported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOfflineCompatOcrSupported(context)) {
            return true;
        }
        return s1.h(context) && isOnlineOcrSupported(context);
    }

    @JvmStatic
    public static final boolean isOcr1Supported(@NotNull Context context, boolean isInternetConnect) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOfflineOcr1Supported(context)) {
            return true;
        }
        return isInternetConnect && isOnlineOcrSupported(context);
    }

    @JvmStatic
    public static final boolean isOfflineCompatOcrSupported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isOfflineOcr2Supported(context) || isOfflineOcr1Supported(context);
    }

    @JvmStatic
    public static final boolean isOfflineOcr1Supported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r1.Companion.k(r1.INSTANCE, context, "offline_ocr", null, 4, null) || u9o.h(context);
    }

    @JvmStatic
    public static final boolean isOfflineOcr2Supported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r1.Companion.k(r1.INSTANCE, context, "ocr_ar", null, 4, null);
    }

    @JvmStatic
    public static final boolean isOnlineOcrSupported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return u9o.f(context);
    }

    @JvmStatic
    public static final boolean isOcr1Supported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOfflineOcr1Supported(context)) {
            return true;
        }
        return s1.h(context) && isOnlineOcrSupported(context);
    }

    @JvmStatic
    public static final boolean isCompatOcrSupported(@NotNull Context context, boolean isInternetConnect) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOfflineCompatOcrSupported(context)) {
            return true;
        }
        return isInternetConnect && isOnlineOcrSupported(context);
    }
}
