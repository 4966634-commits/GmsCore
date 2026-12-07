package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.os.BuildCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/content/Intent;", "", "requestCode", "Landroid/app/PendingIntent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;I)Landroid/app/PendingIntent;", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class oyc {
    @NotNull
    public static final PendingIntent a(@NotNull Intent intent, int i) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        PendingIntent activity = PendingIntent.getActivity(jf8.a(), i, intent, BuildCompat.isAtLeastS() ? 301989888 : 268435456);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public static /* synthetic */ PendingIntent b(Intent intent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return a(intent, i);
    }
}
