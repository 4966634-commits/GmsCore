package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.phone.PhoneSportEndSurfaceEffect;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/ige;", "", "<init>", "()V", "", "Lcom/heytap/sports/cast/phone/PhoneSportEndSurfaceEffect;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/Set;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ige {

    @NotNull
    public static final ige a = new ige();

    @NotNull
    public final Set<PhoneSportEndSurfaceEffect> a() {
        return SetsKt.setOf((Object[]) new PhoneSportEndSurfaceEffect[]{PhoneSportEndSurfaceEffect.DISMISS_FLOAT, PhoneSportEndSurfaceEffect.CANCEL_END_NOTIFICATION});
    }
}
