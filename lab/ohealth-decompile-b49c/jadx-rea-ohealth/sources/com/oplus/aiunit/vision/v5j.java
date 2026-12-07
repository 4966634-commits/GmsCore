package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/v5j;", "", "<init>", "()V", "", "sleepInTime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "sleepOutTime", "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class v5j {

    @NotNull
    public static final v5j a = new v5j();

    public final int a(int sleepInTime) {
        if (sleepInTime >= 1200) {
            return sleepInTime;
        }
        if (sleepInTime >= 720) {
            return sleepInTime + 1440;
        }
        return -1;
    }

    public final int b(int sleepOutTime) {
        return sleepOutTime < 1200 ? sleepOutTime + 1440 : sleepOutTime;
    }
}
