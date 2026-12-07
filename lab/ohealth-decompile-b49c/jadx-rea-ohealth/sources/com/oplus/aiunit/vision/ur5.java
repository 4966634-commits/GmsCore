package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.es5;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\bJ\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/ur5;", "", "<init>", "()V", "", "model", "Lcom/oplus/aiunit/vision/kk3;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/kk3;", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/jk3;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/jk3;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfo", "b", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/oplus/aiunit/vision/jk3;", "btName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, ServiceNodeBundleKeys.DEVICE_NAME, "c", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceCommonTool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceCommonTool.kt\ncom/heytap/health/devicemanager/deviceability/DeviceCommonTool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
/* loaded from: classes10.dex */
public final class ur5 {

    @NotNull
    public static final ur5 a = new ur5();

    @JvmStatic
    @NotNull
    public static final kk3 a(@Nullable String btName) {
        String strF;
        String str = "";
        if (btName != null) {
            Iterator<es5.DeviceParams> it = es5.INSTANCE.o().iterator();
            while (true) {
                if (!it.hasNext()) {
                    strF = "";
                    break;
                }
                es5.DeviceParams next = it.next();
                if (next.a(btName)) {
                    strF = next.getModel();
                    break;
                }
            }
            if (strF != null) {
                str = strF;
            }
        }
        return new kk3(new DeviceModel(str));
    }

    @JvmStatic
    @NotNull
    public static final jk3 b(@Nullable UserDeviceInfo userDeviceInfo) {
        return new jk3(new uv5(userDeviceInfo));
    }

    @JvmStatic
    @NotNull
    public static final kk3 c(@Nullable String deviceName) {
        String strF;
        String str = "";
        if (deviceName != null) {
            Iterator<es5.DeviceParams> it = es5.INSTANCE.o().iterator();
            while (true) {
                if (!it.hasNext()) {
                    strF = "";
                    break;
                }
                es5.DeviceParams next = it.next();
                if (StringsKt.contains$default((CharSequence) deviceName, (CharSequence) next.getBtNamePrefix(), false, 2, (Object) null)) {
                    strF = next.getModel();
                    break;
                }
            }
            if (strF != null) {
                str = strF;
            }
        }
        return new kk3(new DeviceModel(str));
    }

    @JvmStatic
    @NotNull
    public static final jk3 d(@Nullable String mac) {
        return new jk3(new uv5(w56.b(mac)));
    }

    @JvmStatic
    @NotNull
    public static final kk3 e(@Nullable String model) {
        return new kk3(new DeviceModel(model));
    }
}
