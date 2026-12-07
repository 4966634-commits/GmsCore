package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/l0k;", "", "<init>", "()V", "", "expectedDeviceId", "", "b", "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/n0k;", "Lcom/oplus/aiunit/vision/n0k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/n0k;", "state", "Lcom/oplus/aiunit/vision/hxk;", "c", "Lcom/oplus/aiunit/vision/hxk;", "commandClient", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class l0k {

    @NotNull
    public static final l0k a = new l0k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final n0k state = new n0k();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final hxk commandClient = new hxk();
    public static final int d = 8;

    @NotNull
    public final n0k a() {
        return state;
    }

    public final boolean b(@Nullable String expectedDeviceId) {
        zzj.a.g();
        return state.j(expectedDeviceId, commandClient.b());
    }
}
