package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/uj3;", "", "<init>", "()V", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Landroid/content/Context;", "", "b", "()Z", "c", "", "Ljava/lang/String;", "TAG", "RO_CRYPTO_TYPE", "FBE", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class uj3 {
    public static final uj3 d = new uj3();

    /* renamed from: a, reason: from kotlin metadata */
    public static final String TAG = "CommonUtil";

    /* renamed from: b, reason: from kotlin metadata */
    public static final String RO_CRYPTO_TYPE = "ro.crypto.type";

    /* renamed from: c, reason: from kotlin metadata */
    public static final String FBE = "file";

    @NotNull
    public final Context a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Logger.b(upn.b(), TAG, "currentBuildVersion is " + Build.VERSION.SDK_INT + ", isFBEVersion:" + b(), null, null, 12, null);
        if (!b()) {
            return context;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        Intrinsics.checkExpressionValueIsNotNull(contextCreateDeviceProtectedStorageContext, "context.createDeviceProtectedStorageContext()");
        return contextCreateDeviceProtectedStorageContext;
    }

    public final boolean b() {
        return FBE.equals(nim.b.b(RO_CRYPTO_TYPE));
    }

    public final boolean c() {
        return Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
    }
}
