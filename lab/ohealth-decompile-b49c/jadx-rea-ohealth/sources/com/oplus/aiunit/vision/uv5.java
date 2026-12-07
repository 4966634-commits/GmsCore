package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.VirtualAccountData;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.tq5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\tJ\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\tJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\tR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0006R\u001d\u0010)\u001a\u0004\u0018\u00010$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/uv5;", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "Lcom/oplus/aiunit/vision/m6a;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "", "Z8", "()Z", "a9", "b9", "c9", "d9", "h9", "m9", "k9", "j9", "e9", "i9", "", "version", "f9", "(I)Z", "a0", "g9", "Lcom/oplus/aiunit/vision/tq5$c;", "X8", "()Lcom/oplus/aiunit/vision/tq5$c;", "n9", "o9", "I", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "W8", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "setDeviceInfo", "", "J", "Lkotlin/Lazy;", "Y8", "()Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "K", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfo.kt\ncom/heytap/health/devicemanager/deviceability/DeviceInfo\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n38#2,5:142\n38#2,2:147\n41#2,2:150\n38#2,5:152\n38#2,5:157\n38#2,5:162\n38#2,5:167\n38#2,5:172\n38#2,5:177\n38#2,5:182\n38#2,5:187\n38#2,5:192\n38#2,5:197\n38#2,5:202\n38#2,5:207\n38#2,5:212\n38#2,5:217\n38#2,5:222\n1#3:149\n*S KotlinDebug\n*F\n+ 1 DeviceInfo.kt\ncom/heytap/health/devicemanager/deviceability/DeviceInfo\n*L\n35#1:142,5\n39#1:147,2\n39#1:150,2\n43#1:152,5\n47#1:157,5\n51#1:162,5\n55#1:167,5\n59#1:172,5\n63#1:177,5\n67#1:182,5\n71#1:187,5\n80#1:192,5\n88#1:197,5\n92#1:202,5\n106#1:207,5\n114#1:212,5\n124#1:217,5\n132#1:222,5\n*E\n"})
/* loaded from: classes10.dex */
public class uv5 extends DeviceModel implements m6a {

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public UserDeviceInfo deviceInfo;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Lazy mac;

    public uv5(@Nullable UserDeviceInfo userDeviceInfo) {
        super(userDeviceInfo != null ? userDeviceInfo.getModel() : null);
        this.deviceInfo = userDeviceInfo;
        this.mac = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rv5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return uv5.l9(this.i);
            }
        });
    }

    public static final String l9(uv5 uv5Var) {
        UserDeviceInfo userDeviceInfo = uv5Var.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.getMac();
        }
        return null;
    }

    @Nullable
    /* renamed from: W8, reason: from getter */
    public final UserDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @NotNull
    public final tq5.c X8() {
        return lo4.managerApi.c(Y8());
    }

    @Nullable
    public final String Y8() {
        return (String) this.mac.getValue();
    }

    public boolean Z8() {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.isConnect();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.m6a
    public boolean a0() {
        return Intrinsics.areEqual(X8(), tq5.c.b.d);
    }

    public boolean a9() {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.isConnectBLE();
        }
        return false;
    }

    public boolean b9() {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.isConnectBT();
        }
        return false;
    }

    public boolean c9() {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.isConnectByOppo();
        }
        return false;
    }

    public boolean d9() {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return userDeviceInfo.isConnectedByWearos();
        }
        return false;
    }

    public boolean e9() {
        String virtualSsoid;
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        String str = "";
        if (userDeviceInfo != null) {
            VirtualAccountData virtualAccountData = userDeviceInfo.getVirtualAccountData();
            if (virtualAccountData == null || (virtualSsoid = virtualAccountData.getVirtualSsoid()) == null) {
                gp4.b("InfoAbility", "isFamilyDevice virtualAccountData is null");
            } else {
                str = virtualSsoid;
            }
        } else {
            gp4.b("InfoAbility", "isFamilyDevice deviceInfo is null");
        }
        return str.length() > 0;
    }

    public boolean f9(int version) {
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        if (userDeviceInfo != null) {
            return u3p.c(userDeviceInfo.getFirmwareVersion(), version);
        }
        return false;
    }

    public boolean g9() {
        return Intrinsics.areEqual(X8(), tq5.c.C0566c.d);
    }

    public boolean h9() {
        UserDeviceInfo userDeviceInfo;
        return R7() && (userDeviceInfo = this.deviceInfo) != null && userDeviceInfo.getSubDeviceType() == 1;
    }

    public boolean i9() {
        if (!T7()) {
            return false;
        }
        UserDeviceInfo userDeviceInfo = this.deviceInfo;
        return w56.d(userDeviceInfo != null ? userDeviceInfo.getDeviceOsVersion() : null);
    }

    public boolean j9() {
        return P7() && b9();
    }

    public boolean k9() {
        return P7() && a9();
    }

    public boolean m9() {
        if (h9() || U7() || X7() || getWatch4()) {
            return true;
        }
        if (P7() && C8(es5.BaseDevice.b.C0528d.c)) {
            return true;
        }
        return N7() && C8(es5.BaseDevice.a.b.c);
    }

    public boolean n9() {
        return D8(es5.BaseDevice.a.b.c);
    }

    public final boolean o9() {
        return false;
    }
}
