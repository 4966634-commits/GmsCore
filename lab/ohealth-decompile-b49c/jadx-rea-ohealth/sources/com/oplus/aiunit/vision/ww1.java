package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR/\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ww1;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "b", "(Ljava/lang/String;)V", "c", "", "Lkotlin/Pair;", "", "Ljava/util/Map;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/Map;", "connectedDevices", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ww1 {

    @NotNull
    public static final ww1 a = new ww1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Pair<Long, Long>> connectedDevices = new LinkedHashMap();

    @NotNull
    public final Map<String, Pair<Long, Long>> a() {
        return connectedDevices;
    }

    public final synchronized void b(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        connectedDevices.put(mac, TuplesKt.to(Long.valueOf(System.currentTimeMillis()), 0L));
    }

    public final synchronized void c(@NotNull String mac) {
        try {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Map<String, Pair<Long, Long>> map = connectedDevices;
            Pair<Long, Long> pair = map.get(mac);
            map.put(mac, TuplesKt.to(Long.valueOf(pair != null ? pair.getFirst().longValue() : 0L), Long.valueOf(System.currentTimeMillis())));
        } catch (Throwable th) {
            throw th;
        }
    }
}
