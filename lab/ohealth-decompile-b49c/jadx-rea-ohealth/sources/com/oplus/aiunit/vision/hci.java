package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/hci;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "shareId", "", "source", "previewPath", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Activity;JLjava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hci {

    @NotNull
    public static final hci a = new hci();

    public static /* synthetic */ void b(hci hciVar, Activity activity, long j, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        hciVar.a(activity, j, str, str2);
    }

    public final void a(@NotNull Activity activity, long shareId, @NotNull String source, @Nullable String previewPath) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(source, "source");
        if (shareId <= 0) {
            return;
        }
        u1.c().a("/watch_face/main/ShareDetailActivity").withLong("extra_share_id", shareId).withString("extra_source", source).withString("extra_preview_path", previewPath).navigation(activity);
    }
}
