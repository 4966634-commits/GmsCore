package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/kek;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "layoutResId", "", "b", "()Z", "useFatBurnTrack", "Lcom/oplus/aiunit/vision/gka;", "Lcom/oplus/aiunit/vision/kka;", "Lcom/oplus/aiunit/vision/b0p;", "Lcom/oplus/aiunit/vision/c0p;", "Lcom/oplus/aiunit/vision/s3p;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface kek {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/kek$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/oplus/aiunit/vision/kek;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;)Lcom/oplus/aiunit/vision/kek;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.kek$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        @NotNull
        public final kek a(@NotNull WatchSportDisplayData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            boolean z = data.getSportMode() == 9;
            return (z && data.getIsCourseFatBurn()) ? gka.b : z ? kka.b : (data.getIsFatBurnMode() && HeartRateZoneHelper.a.m(data) == 2) ? b0p.b : data.getIsFatBurnMode() ? c0p.b : s3p.b;
        }
    }

    int a();

    boolean b();
}
