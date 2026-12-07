package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchface.fluid.WfFileTransInfo;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0003¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/dtc;", "", "<init>", "()V", "", "deviceId", "Lcom/oplus/aiunit/vision/dtc$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/dtc$a;", "b", "Lkotlin/Pair;", "f", "(Ljava/lang/String;)Lkotlin/Pair;", IDeviceEvent.FLAG_MAC, "model", "", "c", "(Ljava/lang/String;Ljava/lang/String;)Z", "reason", "", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "e", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class dtc {

    @NotNull
    public static final dtc a = new dtc();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/dtc$a;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/dtc$a$a;", "Lcom/oplus/aiunit/vision/dtc$a$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/dtc$a$a;", "Lcom/oplus/aiunit/vision/dtc$a;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.dtc$a$a, reason: collision with other inner class name */
        public static final class C0518a extends a {

            @NotNull
            public static final C0518a a = new C0518a();

            public C0518a() {
                super(null);
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/dtc$a$b;", "Lcom/oplus/aiunit/vision/dtc$a;", "", IDeviceEvent.FLAG_MAC, "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.dtc$a$b, reason: from toString */
        public static final /* data */ class Supported extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String mac;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Supported(@NotNull String mac, @NotNull String model) {
                super(null);
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(model, "model");
                this.mac = mac;
                this.model = model;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final String getMac() {
                return this.mac;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getModel() {
                return this.model;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Supported)) {
                    return false;
                }
                Supported supported = (Supported) other;
                return Intrinsics.areEqual(this.mac, supported.mac) && Intrinsics.areEqual(this.model, supported.model);
            }

            public int hashCode() {
                return (this.mac.hashCode() * 31) + this.model.hashCode();
            }

            @NotNull
            public String toString() {
                return "Supported(mac=" + this.mac + ", model=" + this.model + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @NotNull
    public final a a(@Nullable String deviceId) {
        Pair<String, String> pairF = f(deviceId);
        if (pairF == null) {
            d(null, "mac or model unresolved");
            return a.C0518a.a;
        }
        String strComponent1 = pairF.component1();
        String strComponent2 = pairF.component2();
        if (c(strComponent1, strComponent2)) {
            return new a.Supported(strComponent1, strComponent2);
        }
        d(strComponent1, "device not support NFC touch");
        return a.C0518a.a;
    }

    @NotNull
    public final a b(@Nullable String deviceId) {
        Pair<String, String> pairF = f(deviceId);
        if (pairF == null) {
            e(null, "mac or model unresolved");
            return a.C0518a.a;
        }
        String strComponent1 = pairF.component1();
        String strComponent2 = pairF.component2();
        if (c(strComponent1, strComponent2)) {
            return new a.Supported(strComponent1, strComponent2);
        }
        e(strComponent1, "device not support NFC touch");
        return a.C0518a.a;
    }

    public final boolean c(String mac, String model) {
        return tkp.b(model).k0(mac);
    }

    public final void d(String mac, String reason) {
        hnp.g("NfcTouchSupportGate", "check blocked: " + reason + ", mac=" + d7b.a(mac));
        g();
    }

    public final void e(String mac, String reason) {
        hnp.g("NfcTouchSupportGate", "send blocked: " + reason + ", mac=" + d7b.a(mac));
    }

    public final Pair<String, String> f(String deviceId) {
        String mac;
        if (deviceId == null || StringsKt.isBlank(deviceId)) {
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            mac = userDeviceInfoH != null ? userDeviceInfoH.getMac() : null;
        } else {
            mac = lo4.managerApi.z(deviceId);
        }
        if (mac == null || StringsKt.isBlank(mac)) {
            return null;
        }
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(mac);
        String model = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getModel() : null;
        if (model == null || StringsKt.isBlank(model)) {
            return null;
        }
        return TuplesKt.to(mac, model);
    }

    public final void g() {
        Context contextA = jf8.a();
        com.heytap.health.watchface.fluid.a aVar = com.heytap.health.watchface.fluid.a.a;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = contextA.getString(com.heytap.health.watch.watchface.R$string.watch_face_nfc_share_connect_watch_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = contextA.getString(com.heytap.health.watch.watchface.R$string.watch_face_nfc_share_connect_watch_content);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        aVar.c(new WfFileTransInfo(string, -1, 0, null, null, string2, string3, "healthap://app/path=100?tab=3", true, true, 24, null));
    }
}
