package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/qmm;", "Lcom/oplus/aiunit/vision/t4p;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "pkgName", "version", "", "t0", "(Ljava/lang/String;Ljava/lang/String;)Z", "p0", "()Ljava/lang/String;", "q0", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class qmm extends t4p {
    public static final int y = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmm(@NotNull Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
    }

    @Override // com.oplus.aiunit.vision.t4p
    @NotNull
    public String p0() {
        return "a2bba1a3480548f023cf806dfd39c49b";
    }

    @Override // com.oplus.aiunit.vision.t4p
    @NotNull
    public String q0() {
        return "864e6e29fd5c138c095f58fec9c43879";
    }

    @Override // com.oplus.aiunit.vision.t4p
    public boolean t0(@NotNull String pkgName, @Nullable String version) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return StringsKt.startsWith$default(pkgName, "com.oplus.wearos.watchface.preset", false, 2, (Object) null);
    }
}
