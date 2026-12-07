package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/yzj;", "", "<init>", "()V", "", "rawAppVersion", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$AppCapability;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$AppCapability;", "", "bytes", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DeviceCapability;", "b", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DeviceCapability;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class yzj {

    @NotNull
    public static final yzj a = new yzj();

    @NotNull
    public final ScreenMirrorSportProto.AppCapability a(@NotNull String rawAppVersion) {
        Intrinsics.checkNotNullParameter(rawAppVersion, "rawAppVersion");
        ScreenMirrorSportProto.AppCapability appCapabilityBuild = ScreenMirrorSportProto.AppCapability.newBuilder().setAppOsType(1).setAppVersion(StringsKt.substringBefore$default(rawAppVersion, '_', (String) null, 2, (Object) null)).addAppCapabilities(ScreenMirrorSportProto.Capability.FEATURE_SPORTS_CAST_V1).build();
        Intrinsics.checkNotNullExpressionValue(appCapabilityBuild, "build(...)");
        return appCapabilityBuild;
    }

    @NotNull
    public final ScreenMirrorSportProto.DeviceCapability b(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.DeviceCapability from = ScreenMirrorSportProto.DeviceCapability.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }
}
