package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/dge;", "", "<init>", "()V", "", "sportMode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "", "b", "Ljava/util/Set;", "getSUPPORTED_MODES", "()Ljava/util/Set;", "SUPPORTED_MODES", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class dge {

    @NotNull
    public static final dge a = new dge();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> SUPPORTED_MODES = SetsKt.setOf((Object[]) new Integer[]{2, 10, 1, 19, 3});
    public static final int c = 8;

    public final boolean a(int sportMode) {
        return SUPPORTED_MODES.contains(Integer.valueOf(sportMode));
    }
}
