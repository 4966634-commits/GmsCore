package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/u08;", "", "<init>", "()V", "", "currentScreenX", "targetScreenX", "b", "(II)I", "liveScreenX", "pendingIntendedScreenX", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILjava/lang/Integer;)I", "layoutX", "thresholdPx", "", "d", "(III)Z", "c", "(ILjava/lang/Integer;I)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class u08 {

    @NotNull
    public static final u08 a = new u08();

    public static /* synthetic */ boolean e(u08 u08Var, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 48;
        }
        return u08Var.d(i, i2, i3);
    }

    public final int a(int liveScreenX, @Nullable Integer pendingIntendedScreenX) {
        return (pendingIntendedScreenX == null || liveScreenX == pendingIntendedScreenX.intValue()) ? liveScreenX : pendingIntendedScreenX.intValue();
    }

    public final int b(int currentScreenX, int targetScreenX) {
        return targetScreenX - currentScreenX;
    }

    public final boolean c(int layoutX, @Nullable Integer pendingIntendedScreenX, int targetScreenX) {
        if (pendingIntendedScreenX != null) {
            int iIntValue = pendingIntendedScreenX.intValue();
            if (Math.abs(layoutX - iIntValue) <= 1 && Math.abs(targetScreenX - iIntValue) <= 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(int layoutX, int liveScreenX, int thresholdPx) {
        return Math.abs(layoutX - liveScreenX) >= thresholdPx;
    }
}
