package com.oplus.aiunit.vision;

import android.os.IBinder;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.VirtualAccountData;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010*\u001a\u00020)\"\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u000201H\u0016¢\u0006\u0004\b4\u00103J!\u00105\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u000201H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010\u000fJ\u0017\u0010<\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010=J\u001f\u0010A\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bC\u0010\bJ\u0019\u0010D\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010\bJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00040EH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\fH\u0016¢\u0006\u0004\bI\u0010\u000fJ\u0017\u0010J\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u00108J\u0019\u0010K\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bK\u0010LR\u0011\u0010P\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/oplus/aiunit/vision/mn4;", "Lcom/oplus/aiunit/vision/ln4;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "requestDeviceBattery", "(Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)I", "", "oobeFinish", "setOobeStatue", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/o26;", "listener", "n", "(Lcom/oplus/aiunit/vision/o26;)V", CmcdData.OBJECT_TYPE_MANIFEST, "refreshCloud", "q", "(Z)V", "Landroid/os/IBinder;", zzfjs.zzad, "model", "addPairMonitor", "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;)V", "removePairMonitor", "Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "getVirtualAccountData", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "Lcom/oplus/aiunit/vision/g22;", "d", "(Lcom/oplus/aiunit/vision/g22;)V", "r", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "t", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "", "appIds", "Lcom/oplus/aiunit/vision/nq5;", "findDeviceAppStatusByMacAndAppIds", "(Ljava/lang/String;[I)Lcom/oplus/aiunit/vision/nq5;", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "findDeviceAppListByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "Lcom/oplus/aiunit/vision/mq5;", "k", "(Lcom/oplus/aiunit/vision/mq5;)V", "b", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/mq5;)V", "f", "(Ljava/lang/String;)Z", XmlReader.VALUE_ENABLE, "j", "Lcom/oplus/aiunit/vision/i8e;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/i8e;)V", CmcdData.STREAMING_FORMAT_HLS, "reason", "currMac", "o", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_SS, "", TtmlNode.TAG_P, "()Ljava/util/Set;", "result", "e", "g", "getDeviceBindPhoneMac", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/z82;", "u", "()Lcom/oplus/aiunit/vision/z82;", "manager", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mn4 implements ln4 {
    @Override // com.oplus.aiunit.vision.ln4
    public int a(@Nullable String mac) {
        return u().r2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void addPairMonitor(@NotNull IBinder token, @NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        u().h2(token, mac, model);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void b(@NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().R2(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void c(@Nullable String mac, @NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().g2(mac, listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void d(@NotNull g22 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().x3(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void e(@NotNull String mac, boolean result) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        u().Z2(mac, result);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public boolean f(@Nullable String mac) {
        return u().K3(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    @Nullable
    public AppListBean findDeviceAppListByMac(@Nullable String mac) {
        return u().n2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    @Nullable
    public nq5 findDeviceAppStatusByMacAndAppIds(@Nullable String mac, @NotNull int... appIds) {
        Intrinsics.checkNotNullParameter(appIds, "appIds");
        return u().p2(mac, Arrays.copyOf(appIds, appIds.length));
    }

    @Override // com.oplus.aiunit.vision.ln4
    public boolean g(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return u().u2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    @NotNull
    public String getDeviceBindPhoneMac(@Nullable String mac) {
        return u().s2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    @Nullable
    public VirtualAccountData getVirtualAccountData(@Nullable String mac) {
        return u().C2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void h(@NotNull i8e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().e4(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void i(@Nullable String mac) {
        u().g4(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void j(@Nullable String mac, boolean enable) {
        u().h4(mac, enable);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void k(@NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().f2(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void l(@NotNull i8e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().z3(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void m(@NotNull o26 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().V2(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void n(@NotNull o26 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().j2(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void o(@NotNull String reason, @NotNull String currMac) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(currMac, "currMac");
        u().Q3(reason, currMac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    @NotNull
    public Set<String> p() {
        return u().H3();
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void q(boolean refreshCloud) {
        u().L2(refreshCloud);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void r(@NotNull g22 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u().Y3(listener);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void removePairMonitor(@NotNull IBinder token, @NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        u().T2(token, mac, model);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void requestDeviceBattery(@Nullable String mac) {
        u().X2(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void s(@Nullable String mac) {
        u().a4(mac);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void setOobeStatue(@Nullable String mac, boolean oobeFinish) {
        u().a3(mac, oobeFinish);
    }

    @Override // com.oplus.aiunit.vision.ln4
    public void t(@NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u().c4(deviceInfo);
    }

    @NotNull
    public final z82 u() {
        return iz5.a.a();
    }
}
