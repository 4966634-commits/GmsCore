package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/gth;", "", "<init>", "()V", "", "b", "I", "()I", "serviceId", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "capabilityCommandId", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class gth {

    @NotNull
    public static final gth a = new gth();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int serviceId = ScreenMirrorSportProto.ScreenMirrorServiceId.SCREEN_MIRROR_SERVICE_ID_SPORT_CAST.getNumber();

    /* renamed from: c, reason: from kotlin metadata */
    public static final int capabilityCommandId = ScreenMirrorSportProto.ScreenMirrorCommandId.SCREEN_MIRROR_COMMAND_ID_CAPABILITY.getNumber();

    public final int a() {
        return capabilityCommandId;
    }

    public final int b() {
        return serviceId;
    }
}
