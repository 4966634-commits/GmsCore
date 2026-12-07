package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/y9i;", "", "<init>", "()V", "", "shareId", "", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/String;)Ljava/lang/String;", "b", "(Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class y9i {

    @NotNull
    public static final y9i a = new y9i();

    @NotNull
    public final String a(long shareId, @NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return "healthap://app/path=441?shareId=" + shareId + "&extra_launch_type=7&source=" + Uri.encode(source);
    }

    @NotNull
    public final String b(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return "healthap://app/path=423?extra_launch_type=7&source=" + Uri.encode(source);
    }
}
