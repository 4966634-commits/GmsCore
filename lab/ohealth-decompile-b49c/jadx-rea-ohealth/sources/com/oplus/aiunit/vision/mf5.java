package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/mf5;", "Lcom/oplus/aiunit/vision/c2k;", "<init>", "()V", "", "message", "", "info", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, StravaActivity.ERROR, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class mf5 implements c2k {

    @NotNull
    public static final mf5 a = new mf5();

    @Override // com.oplus.aiunit.vision.c2k
    public void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.v("SportCastRecordCoordinator", message);
    }

    @Override // com.oplus.aiunit.vision.c2k
    public void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.g("SportCastRecordCoordinator", message);
    }

    @Override // com.oplus.aiunit.vision.c2k
    public void info(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.o("SportCastRecordCoordinator", message);
    }
}
