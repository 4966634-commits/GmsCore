package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/it1;", "", "<init>", "()V", "", "spKey", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "value", "", "b", "(Ljava/lang/String;Z)V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class it1 {

    @NotNull
    public static final it1 a = new it1();

    public final boolean a(@NotNull String spKey) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        return hnh.m("SP_NAME_BLOOD_OXYGEN_").h(spKey, false);
    }

    public final void b(@NotNull String spKey, boolean value) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        hnh.m("SP_NAME_BLOOD_OXYGEN_").D(spKey, value);
    }
}
