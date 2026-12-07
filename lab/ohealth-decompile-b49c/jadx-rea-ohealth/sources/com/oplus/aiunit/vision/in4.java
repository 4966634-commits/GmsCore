package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.CDM1DeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.tq5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00112\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010\u001eJ\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010!J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\"H\u0016¢\u0006\u0004\b'\u0010$J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020+2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b0\u0010\u001aJ\u000f\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u00105R\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/in4;", "Lcom/oplus/aiunit/vision/jn4;", "<init>", "()V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "getBoundDeviceInfos", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "getBoundDeviceInfoByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfos", "reason", "", "updateDeviceInfos", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/pp0;", "g", "()Lcom/oplus/aiunit/vision/pp0;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "", "v", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "deleteDeviceByMac", "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/tx5;", "listener", "e", "(Lcom/oplus/aiunit/vision/tx5;)V", "Lcom/oplus/aiunit/vision/vr5;", "q", "(Lcom/oplus/aiunit/vision/vr5;)V", "Lcom/oplus/aiunit/vision/vq5;", "o", "(Lcom/oplus/aiunit/vision/vq5;)V", "t", "B", "n", "Lcom/oplus/aiunit/vision/my5;", "j", "(Lcom/oplus/aiunit/vision/my5;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/tq5$c;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/tq5$c;", "u", "isSupportDynamicRegisterAgent", "()Z", "deviceId", "z", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/z82;", "K", "()Lcom/oplus/aiunit/vision/z82;", "manager", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class in4 implements jn4 {
    public static final Unit G(final in4 in4Var, final String str, final Function1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.hn4
            @Override // java.lang.Runnable
            public final void run() {
                in4.H(it, in4Var, str);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void H(Function1 function1, in4 in4Var, String str) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(in4Var.K().h0(str))));
    }

    public static final Unit I(final in4 in4Var, final Function1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.gn4
            @Override // java.lang.Runnable
            public final void run() {
                in4.J(it, in4Var);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void J(Function1 function1, in4 in4Var) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(in4Var.K().j0())));
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void B(@NotNull vr5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().E0(listener);
    }

    @NotNull
    public final z82 K() {
        return iz5.a.a();
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public tq5.c c(@Nullable String mac) {
        return K().l0(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean deleteDeviceByMac(@Nullable String mac) {
        return K().f0(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void e(@NotNull tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().X(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public pp0<List<UserDeviceInfo>> g() {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.fn4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return in4.I(this.i, (Function1) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jn4
    @Nullable
    public UserDeviceInfo getBoundDeviceInfoByMac(@Nullable String mac) {
        return K().h0(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public List<UserDeviceInfo> getBoundDeviceInfos() {
        return K().j0();
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean isSupportDynamicRegisterAgent() {
        return K().o0();
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void j(@NotNull my5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().a0(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public pp0<UserDeviceInfo> l(@Nullable final String mac) {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.en4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return in4.G(this.i, mac, (Function1) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public tq5.c m() {
        return K().l0(K().j1(tq5.a.c));
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void n(@NotNull vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().D0(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void o(@NotNull vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().P(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void q(@NotNull vr5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CDM1DeviceManager.T(K(), listener, false, 2, null);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void t(@NotNull tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        K().F0(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean u(@Nullable String mac) {
        return K().d0(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean updateDeviceInfos(@NotNull List<? extends UserDeviceInfo> deviceInfos, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return K().J0(deviceInfos, reason);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void v(@NotNull UserDeviceInfo deviceInfos, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        K().H0(deviceInfos, reason);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @Nullable
    public String z(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return K().n0(deviceId);
    }
}
