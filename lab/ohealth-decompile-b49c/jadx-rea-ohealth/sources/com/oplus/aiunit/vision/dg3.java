package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/dg3;", "", "<init>", "()V", "", "colorArgb", "", "tones", "", "treatDefaultBlackAsEmpty", "eyedropperArgb", "d", "(Ljava/lang/Integer;Ljava/util/List;ZLjava/lang/Integer;)I", "b", "(I)Z", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class dg3 {

    @NotNull
    public static final dg3 a = new dg3();

    public final boolean a(int a2, int b) {
        return oin.b(a2) == oin.b(b);
    }

    public final boolean b(int colorArgb) {
        return (colorArgb & ViewCompat.MEASURED_SIZE_MASK) == (16777215 & otm.a.b());
    }

    public final boolean c(int colorArgb) {
        int i = colorArgb & ViewCompat.MEASURED_SIZE_MASK;
        return i == 0 || i == 16777215;
    }

    public final int d(@Nullable Integer colorArgb, @NotNull List<Integer> tones, boolean treatDefaultBlackAsEmpty, @Nullable Integer eyedropperArgb) {
        Intrinsics.checkNotNullParameter(tones, "tones");
        if (colorArgb == null) {
            return 1;
        }
        if (treatDefaultBlackAsEmpty && b(colorArgb.intValue())) {
            return 1;
        }
        if (eyedropperArgb == null || !a(colorArgb.intValue(), eyedropperArgb.intValue())) {
            return c(colorArgb.intValue()) ? 3 : 0;
        }
        return 1;
    }
}
