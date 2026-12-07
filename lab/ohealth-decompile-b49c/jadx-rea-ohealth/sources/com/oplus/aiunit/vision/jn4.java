package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.tq5;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001eH&¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\"H&¢\u0006\u0004\b%\u0010$J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020)2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H&¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b.\u0010\u0018J\u000f\u0010/\u001a\u00020\u0011H&¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u00101\u001a\u00020\u0006H&¢\u0006\u0004\b2\u00103¨\u00064À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jn4;", "", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "getBoundDeviceInfos", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "getBoundDeviceInfoByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/pp0;", "g", "()Lcom/oplus/aiunit/vision/pp0;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "deviceInfos", "reason", "", "updateDeviceInfos", "(Ljava/util/List;Ljava/lang/String;)Z", "", "v", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "deleteDeviceByMac", "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/tx5;", "listener", "e", "(Lcom/oplus/aiunit/vision/tx5;)V", "t", "Lcom/oplus/aiunit/vision/vr5;", "q", "(Lcom/oplus/aiunit/vision/vr5;)V", "B", "Lcom/oplus/aiunit/vision/vq5;", "o", "(Lcom/oplus/aiunit/vision/vq5;)V", "n", "Lcom/oplus/aiunit/vision/my5;", "j", "(Lcom/oplus/aiunit/vision/my5;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/tq5$c;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/tq5$c;", "u", "isSupportDynamicRegisterAgent", "()Z", "deviceId", "z", "(Ljava/lang/String;)Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface jn4 {
    void B(@NotNull vr5 listener);

    @NotNull
    tq5.c c(@Nullable String mac);

    boolean deleteDeviceByMac(@Nullable String mac);

    void e(@NotNull tx5 listener);

    @NotNull
    pp0<List<UserDeviceInfo>> g();

    @Nullable
    UserDeviceInfo getBoundDeviceInfoByMac(@Nullable String mac);

    @NotNull
    List<UserDeviceInfo> getBoundDeviceInfos();

    boolean isSupportDynamicRegisterAgent();

    void j(@NotNull my5 listener);

    @NotNull
    pp0<UserDeviceInfo> l(@Nullable String mac);

    @NotNull
    tq5.c m();

    void n(@NotNull vq5 listener);

    void o(@NotNull vq5 listener);

    void q(@NotNull vr5 listener);

    void t(@NotNull tx5 listener);

    boolean u(@Nullable String mac);

    boolean updateDeviceInfos(@NotNull List<? extends UserDeviceInfo> deviceInfos, @NotNull String reason);

    void v(@NotNull UserDeviceInfo deviceInfos, @NotNull String reason);

    @Nullable
    String z(@NotNull String deviceId);
}
