package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/c4e;", "", "<init>", "()V", "", "versionName", "", "b", "(Ljava/lang/String;)I", TypedValues.Custom.S_STRING, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class c4e {

    @NotNull
    public static final c4e a = new c4e();

    @Nullable
    public final String a(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return p6b.b(string);
    }

    public final int b(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        List listSplit$default = StringsKt.split$default((CharSequence) versionName, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3) {
            return (Integer.parseInt((String) listSplit$default.get(0)) * 10000) + (Integer.parseInt((String) listSplit$default.get(1)) * 100) + Integer.parseInt((String) listSplit$default.get(2));
        }
        throw new RuntimeException("watch face version name format error.eg:x.x.x");
    }
}
