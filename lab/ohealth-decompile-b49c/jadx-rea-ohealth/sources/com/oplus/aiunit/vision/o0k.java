package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/o0k;", "", "<init>", "()V", "", "deviceNameFromCmd1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastDeviceDisplayNameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastDeviceDisplayNameResolver.kt\ncom/heytap/sports/cast/watch/protocol/SportCastDeviceDisplayNameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n1#2:18\n*E\n"})
/* loaded from: classes7.dex */
public final class o0k {

    @NotNull
    public static final o0k a = new o0k();

    @NotNull
    public final String a(@Nullable String deviceNameFromCmd1) {
        if (deviceNameFromCmd1 == null) {
            return "--";
        }
        if (StringsKt.isBlank(deviceNameFromCmd1)) {
            deviceNameFromCmd1 = null;
        }
        return deviceNameFromCmd1 == null ? "--" : deviceNameFromCmd1;
    }

    @NotNull
    public final String b() {
        SportCastDeviceInfo info;
        SportCastDeviceCapabilitySnapshot sportCastDeviceCapabilitySnapshotD = l0k.a.a().d();
        return a((sportCastDeviceCapabilitySnapshotD == null || (info = sportCastDeviceCapabilitySnapshotD.getInfo()) == null) ? null : info.getName());
    }
}
