package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/y22;", "c", "(Lcom/oplus/aiunit/vision/ztj;)Lcom/oplus/aiunit/vision/y22;", "Lcom/oplus/aiunit/vision/ypi;", "Lcom/oplus/aiunit/vision/x22;", "b", "(Lcom/oplus/aiunit/vision/ypi;)Lcom/oplus/aiunit/vision/x22;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ypi;", "okio"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "okio/Okio")
/* loaded from: classes12.dex */
public final /* synthetic */ class zed {
    @JvmName(name = "blackhole")
    @NotNull
    public static final ypi a() {
        return new pn1();
    }

    @NotNull
    public static final x22 b(@NotNull ypi ypiVar) {
        Intrinsics.checkNotNullParameter(ypiVar, "<this>");
        return new buffer(ypiVar);
    }

    @NotNull
    public static final y22 c(@NotNull ztj ztjVar) {
        Intrinsics.checkNotNullParameter(ztjVar, "<this>");
        return new buffer(ztjVar);
    }
}
