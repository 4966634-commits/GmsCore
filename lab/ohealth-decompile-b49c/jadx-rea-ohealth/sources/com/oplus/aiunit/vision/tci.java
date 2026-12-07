package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/tci;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "b", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Ljava/lang/Integer;", "c", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareDeviceInfoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareDeviceInfoMapper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareDeviceInfoMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
/* loaded from: classes2.dex */
public final class tci {

    @NotNull
    public static final tci a = new tci();

    @Nullable
    public final String a(@Nullable Proto.DeviceInfo deviceInfo) {
        String deviceMac;
        String string;
        if (deviceInfo == null || (deviceMac = deviceInfo.getDeviceMac()) == null || (string = StringsKt.trim((CharSequence) deviceMac).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    @Nullable
    public final Integer b(@Nullable Proto.DeviceInfo deviceInfo) {
        String deviceCategory;
        String string;
        if (deviceInfo == null || (deviceCategory = deviceInfo.getDeviceCategory()) == null || (string = StringsKt.trim((CharSequence) deviceCategory).toString()) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(string);
    }

    @Nullable
    public final Integer c(@Nullable Proto.DeviceInfo deviceInfo) {
        String firmwareVersion;
        String string = (deviceInfo == null || (firmwareVersion = deviceInfo.getFirmwareVersion()) == null) ? null : StringsKt.trim((CharSequence) firmwareVersion).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        return Integer.valueOf(ut7.c(string));
    }
}
