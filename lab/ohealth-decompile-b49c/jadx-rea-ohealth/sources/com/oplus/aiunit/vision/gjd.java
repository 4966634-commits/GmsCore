package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.ability.OobeAbility;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/gjd;", "", "<init>", "()V", "", "model", "Lcom/heytap/health/watchpair/ability/OobeAbility$b;", "c", "(Ljava/lang/String;)Lcom/heytap/health/watchpair/ability/OobeAbility$b;", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/watchpair/ability/OobeAbility$a;", "b", "(Ljava/lang/String;)Lcom/heytap/health/watchpair/ability/OobeAbility$a;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/heytap/health/watchpair/ability/OobeAbility$a;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class gjd {

    @NotNull
    public static final gjd a = new gjd();

    @JvmStatic
    @NotNull
    public static final OobeAbility.a a(@Nullable UserDeviceInfo deviceInfo) {
        return new ejd(deviceInfo);
    }

    @JvmStatic
    @NotNull
    public static final OobeAbility.a b(@Nullable String mac) {
        return new ejd(w56.b(mac));
    }

    @JvmStatic
    @NotNull
    public static final OobeAbility.b c(@Nullable String model) {
        return new fjd(model);
    }
}
