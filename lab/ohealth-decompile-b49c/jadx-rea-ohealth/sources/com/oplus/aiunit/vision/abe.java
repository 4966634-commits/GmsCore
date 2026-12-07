package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/abe;", "", "<init>", "()V", "", "isRtosDevice", "", "wfUnique", "", "wfVersionCode", "Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/lang/String;I)Lcom/oplus/aiunit/vision/ocd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class abe {

    @NotNull
    public static final abe a = new abe();

    @NotNull
    public final ocd<Integer> a(boolean isRtosDevice, @NotNull String wfUnique, int wfVersionCode) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        hnp.a("PayRequestUtil", "queryUserPayInfo stub isRtos=" + isRtosDevice + " unique=" + wfUnique + " version=" + wfVersionCode);
        ocd<Integer> ocdVarD0 = ocd.d0(2);
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "just(...)");
        return ocdVarD0;
    }
}
