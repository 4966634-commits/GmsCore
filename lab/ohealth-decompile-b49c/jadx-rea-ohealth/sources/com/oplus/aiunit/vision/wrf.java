package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R+\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/wrf;", "Lcom/oplus/aiunit/vision/gw9;", "<init>", "()V", "", "j", "()Ljava/lang/String;", "<set-?>", "k", "Lcom/oplus/aiunit/vision/bnh;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "(Ljava/lang/String;)V", "recentlyStickersJson", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wrf implements gw9 {
    public static final /* synthetic */ KProperty<Object>[] j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(wrf.class, "recentlyStickersJson", "getRecentlyStickersJson()Ljava/lang/String;", 0))};

    @NotNull
    public static final wrf i = new wrf();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final bnh recentlyStickersJson = new bnh();
    public static final int l = bnh.a;

    @NotNull
    public final String a() {
        return recentlyStickersJson.getValue(this, j[0]);
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        recentlyStickersJson.setValue(this, j[0], str);
    }

    @Override // com.oplus.aiunit.vision.gw9
    @NotNull
    public String j() {
        return "watchface_recently_used_stickers";
    }
}
