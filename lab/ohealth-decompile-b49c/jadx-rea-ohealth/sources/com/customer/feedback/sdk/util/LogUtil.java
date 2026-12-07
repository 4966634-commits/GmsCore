package com.customer.feedback.sdk.util;

import android.content.Context;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.z6q;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ol0.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0006\u001a\u00020\u0002H\u0003J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0007J\u001a\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u001a\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J$\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0007R\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00078\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0003\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/customer/feedback/sdk/util/LogUtil;", "", "", "isDebugMode", "", "setIsDebugMode", "checkDebug", "", "tag", "", "e", "debugInfo", "v", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "w", "Ljava/lang/Exception;", "SEPRATEOR", "Ljava/lang/String;", "special", "TAG", "Z", "()Z", "setDebugMode", "(Z)V", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes9.dex */
public final class LogUtil {

    @NotNull
    public static final LogUtil INSTANCE = new LogUtil();

    @NotNull
    private static final String SEPRATEOR = "->";

    @NotNull
    public static final String TAG = "feedbackSDK";
    private static boolean isDebugMode;

    @NotNull
    private static final String special;

    static {
        Context context = z6q.f;
        special = Intrinsics.stringPlus(TAG, "14.0.6");
        isDebugMode = checkDebug();
    }

    private LogUtil() {
    }

    @JvmStatic
    private static final boolean checkDebug() {
        return StringsKt.equals(d.e("persist.sys.assert.panic", "false"), "true", true) || StringsKt.equals(d.e("persist.sys.assert.enable", "false"), "true", true);
    }

    @JvmStatic
    public static final void d(@Nullable String tag, @NotNull String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.d(tag, special + SEPRATEOR + debugInfo);
        }
    }

    @JvmStatic
    public static final void e(@Nullable String tag, @NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (isDebugMode) {
            Log.e(tag, special + SEPRATEOR + e);
        }
    }

    @JvmStatic
    public static final void i(@Nullable String tag, @NotNull String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.i(tag, special + SEPRATEOR + debugInfo);
        }
    }

    @JvmStatic
    public static final void setIsDebugMode(boolean isDebugMode2) {
        isDebugMode = isDebugMode2;
    }

    @JvmStatic
    public static final void v(@Nullable String tag, @NotNull String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.v(tag, special + SEPRATEOR + debugInfo);
        }
    }

    @JvmStatic
    public static final void w(@Nullable String tag, @NotNull String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.w(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public final boolean isDebugMode() {
        return isDebugMode;
    }

    public final void setDebugMode(boolean z) {
        isDebugMode = z;
    }

    @JvmStatic
    public static final void e(@Nullable String tag, @NotNull String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.e(tag, special + SEPRATEOR + debugInfo);
        }
    }

    @JvmStatic
    public static final void e(@Nullable String tag, @NotNull String debugInfo, @Nullable Exception e) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.e(tag, special + SEPRATEOR + debugInfo, e);
        }
    }
}
