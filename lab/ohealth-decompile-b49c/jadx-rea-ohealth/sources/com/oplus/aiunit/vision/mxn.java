package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r\"\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0012"}, d2 = {"Landroid/app/Activity;", "activity", "", "e", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "", "d", "(Landroid/content/Context;)Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", "dp8", "b", "dp4", "dp24", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mxn {
    public static final int a = w0h.b(8.0f);
    public static final int b = w0h.b(4.0f);
    public static final int c = w0h.b(24.0f);

    public static final int a() {
        return c;
    }

    public static final int b() {
        return b;
    }

    public static final int c() {
        return a;
    }

    public static final boolean d(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return com.heytap.health.base.resposiveui.config.a.m(activity).p().getValue() == NearUIConfig.Status.FOLD;
    }

    public static final void e(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.getRequestedOrientation() != 11) {
            if (d(activity)) {
                if (activity.getRequestedOrientation() != 1) {
                    activity.setRequestedOrientation(1);
                }
            } else if (activity.getRequestedOrientation() != 13) {
                activity.setRequestedOrientation(13);
            }
        }
    }
}
