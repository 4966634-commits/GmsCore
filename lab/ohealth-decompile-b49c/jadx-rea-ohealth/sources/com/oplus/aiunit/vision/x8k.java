package com.oplus.aiunit.vision;

import android.os.Process;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ+\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/x8k;", "", "<init>", "()V", "", "stage", "detail", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class x8k {

    @NotNull
    public static final x8k a = new x8k();

    public final void a(@NotNull String stage, @NotNull String detail, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        String strB = b(stage, detail);
        if (throwable != null) {
            f2b.h("SportFloatSwitchDiag", strB, throwable);
        } else {
            f2b.g("SportFloatSwitchDiag", strB);
        }
    }

    public final String b(String stage, String detail) {
        String str;
        if (detail.length() == 0) {
            str = "";
        } else {
            str = " " + detail;
        }
        return "[FloatSwitchDiag] pid=" + Process.myPid() + " " + stage + str;
    }

    public final void c(@NotNull String stage, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        f2b.o("SportFloatSwitchDiag", b(stage, detail));
    }

    public final void d(@NotNull String stage, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        f2b.v("SportFloatSwitchDiag", b(stage, detail));
    }
}
