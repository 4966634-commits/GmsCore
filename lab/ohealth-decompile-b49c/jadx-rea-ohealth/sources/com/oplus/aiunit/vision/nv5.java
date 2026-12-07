package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/nv5;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class nv5 {

    @NotNull
    public static final nv5 a = new nv5();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proto.ScreenType.values().length];
            try {
                iArr[Proto.ScreenType.SCREEN_TYPE_OVAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proto.ScreenType.SCREEN_TYPE_SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final DeviceFrameType a(@Nullable Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return DeviceFrameType.GENERIC;
        }
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        int i = screenType == null ? -1 : a.$EnumSwitchMapping$0[screenType.ordinal()];
        return i != 1 ? i != 2 ? DeviceFrameType.GENERIC : DeviceFrameType.SQUARE : DeviceFrameType.ROUND;
    }
}
