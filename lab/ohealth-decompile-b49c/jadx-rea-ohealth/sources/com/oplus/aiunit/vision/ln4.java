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
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\nH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010%J'\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010(\u001a\u00020'\"\u00020\u0007H&¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020/H&¢\u0006\u0004\b2\u00101J!\u00103\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020/H&¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u00107\u001a\u00020\nH&¢\u0006\u0004\b8\u0010\rJ\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u000209H&¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u000209H&¢\u0006\u0004\b<\u0010;J\u001f\u0010?\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H&¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bA\u0010\u0006J\u0019\u0010B\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bB\u0010\u0006J\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020CH&¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\nH&¢\u0006\u0004\bG\u0010\rJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bH\u00106J\u0019\u0010I\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bI\u0010J¨\u0006KÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ln4;", "", "", IDeviceEvent.FLAG_MAC, "", "requestDeviceBattery", "(Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)I", "", "oobeFinish", "setOobeStatue", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/o26;", "listener", "n", "(Lcom/oplus/aiunit/vision/o26;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/g22;", "d", "(Lcom/oplus/aiunit/vision/g22;)V", "r", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "t", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "refreshCloud", "q", "(Z)V", "Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "getVirtualAccountData", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "Landroid/os/IBinder;", zzfjs.zzad, "model", "addPairMonitor", "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;)V", "removePairMonitor", "", "appIds", "Lcom/oplus/aiunit/vision/nq5;", "findDeviceAppStatusByMacAndAppIds", "(Ljava/lang/String;[I)Lcom/oplus/aiunit/vision/nq5;", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "findDeviceAppListByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "Lcom/oplus/aiunit/vision/mq5;", "k", "(Lcom/oplus/aiunit/vision/mq5;)V", "b", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/mq5;)V", "f", "(Ljava/lang/String;)Z", XmlReader.VALUE_ENABLE, "j", "Lcom/oplus/aiunit/vision/i8e;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/i8e;)V", CmcdData.STREAMING_FORMAT_HLS, "reason", "currMac", "o", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_SS, "", TtmlNode.TAG_P, "()Ljava/util/Set;", "result", "e", "g", "getDeviceBindPhoneMac", "(Ljava/lang/String;)Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface ln4 {
    int a(@Nullable String mac);

    void addPairMonitor(@NotNull IBinder token, @NotNull String mac, @NotNull String model);

    void b(@NotNull mq5 listener);

    void c(@Nullable String mac, @NotNull mq5 listener);

    void d(@NotNull g22 listener);

    void e(@NotNull String mac, boolean result);

    boolean f(@Nullable String mac);

    @Deprecated(message = "由于结果无法判断不支持/未获取,需要业务侧调用前判断,并且目前对该api暂无述求,考虑移除")
    @Nullable
    AppListBean findDeviceAppListByMac(@Nullable String mac);

    @Nullable
    nq5 findDeviceAppStatusByMacAndAppIds(@Nullable String mac, @NotNull int... appIds);

    boolean g(@NotNull String mac);

    @NotNull
    String getDeviceBindPhoneMac(@Nullable String mac);

    @Nullable
    VirtualAccountData getVirtualAccountData(@Nullable String mac);

    void h(@NotNull i8e listener);

    void i(@Nullable String mac);

    void j(@Nullable String mac, boolean enable);

    void k(@NotNull mq5 listener);

    void l(@NotNull i8e listener);

    void m(@NotNull o26 listener);

    void n(@NotNull o26 listener);

    void o(@NotNull String reason, @NotNull String currMac);

    @NotNull
    Set<String> p();

    void q(boolean refreshCloud);

    void r(@NotNull g22 listener);

    void removePairMonitor(@NotNull IBinder token, @NotNull String mac, @NotNull String model);

    void requestDeviceBattery(@Nullable String mac);

    void s(@Nullable String mac);

    void setOobeStatue(@Nullable String mac, boolean oobeFinish);

    void t(@NotNull UserDeviceInfo deviceInfo);
}
