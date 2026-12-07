package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/hge;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/uyk;", "display", "", "paceSeconds", "sportMode", "", "isPaused", "metricBritish", "Lcom/oplus/aiunit/vision/fge;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/uyk;IIZLjava/lang/Boolean;)Lcom/oplus/aiunit/vision/fge;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class hge {

    @NotNull
    public static final hge a = new hge();

    public static /* synthetic */ PhoneSportDisplayData b(hge hgeVar, uyk uykVar, int i, int i2, boolean z, Boolean bool, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            bool = null;
        }
        return hgeVar.a(uykVar, i, i2, z, bool);
    }

    @NotNull
    public final PhoneSportDisplayData a(@NotNull uyk display, int paceSeconds, int sportMode, boolean isPaused, @Nullable Boolean metricBritish) {
        Intrinsics.checkNotNullParameter(display, "display");
        int mDistance = (int) (display.getMDistance() * 1000);
        tyk tykVar = tyk.a;
        Pair pairL = tyk.l(tykVar, sportMode, paceSeconds, metricBritish, false, 8, null);
        Pair<Boolean, String> pairM = tykVar.m(sportMode, paceSeconds, metricBritish);
        Pair<Boolean, String> pairP = tykVar.p(sportMode, (int) display.getStep());
        String strComponent1 = tykVar.c(String.valueOf((int) display.getMCalories())).component1();
        r6k r6kVar = r6k.a;
        return new PhoneSportDisplayData(r6kVar.c((long) display.getMDuration()), r6kVar.a(mDistance, metricBritish), mDistance, ((Boolean) pairL.getFirst()).booleanValue(), (String) pairL.getSecond(), pairM.getFirst().booleanValue(), pairM.getSecond(), pairP.getFirst().booleanValue(), pairP.getSecond(), strComponent1, sportMode, isPaused);
    }
}
