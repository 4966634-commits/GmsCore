package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/s5a;", "Lcom/oplus/aiunit/vision/zhe;", "<init>", "()V", "Lcom/oplus/aiunit/vision/yhe;", StravaActivity.READ_SCOPE, "()Lcom/oplus/aiunit/vision/yhe;", "state", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/yhe;)V", "Lcom/oplus/aiunit/vision/yhe;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class s5a implements zhe {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public PhoneSportSessionIdState state = new PhoneSportSessionIdState(0, false, 3, null);

    @Override // com.oplus.aiunit.vision.zhe
    public void a(@NotNull PhoneSportSessionIdState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    @Override // com.oplus.aiunit.vision.zhe
    @NotNull
    /* renamed from: read, reason: from getter */
    public PhoneSportSessionIdState getState() {
        return this.state;
    }
}
