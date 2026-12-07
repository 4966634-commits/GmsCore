package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.RecommendProto;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/oi7;", "", "<init>", "()V", "", "data", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Ljava/util/Set;", "b", "I", "c", "()I", "serviceId", "commandId", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class oi7 {

    @NotNull
    public static final oi7 a = new oi7();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int serviceId = 4;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int commandId = 90;

    @NotNull
    public final Set<Integer> a(@Nullable byte[] data) {
        if (data == null) {
            data = new byte[0];
        }
        List<Integer> sportList = RecommendProto.WatchFatmaxSports.parseFrom(data).getSportList();
        Intrinsics.checkNotNullExpressionValue(sportList, "getSportList(...)");
        return CollectionsKt.toSet(sportList);
    }

    public final int b() {
        return commandId;
    }

    public final int c() {
        return serviceId;
    }
}
