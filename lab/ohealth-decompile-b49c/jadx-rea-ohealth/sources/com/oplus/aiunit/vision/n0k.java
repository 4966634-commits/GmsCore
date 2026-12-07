package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.hxk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010(R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00040*j\b\u0012\u0004\u0012\u00020\u0004`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010.¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/n0k;", "", "<init>", "()V", "", "transportId", "nodeId", "", "b", "(Ljava/lang/String;Ljava/lang/String;)J", "exchangeGeneration", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;JLjava/lang/String;)V", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DeviceCapability;", "response", "", "c", "(Ljava/lang/String;JLcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DeviceCapability;)Z", "g", "(Ljava/lang/String;J)V", "e", "(Ljava/lang/String;)V", "f", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Z", "expectedDeviceId", "Lcom/oplus/aiunit/vision/hxk$a;", "activeTarget", "j", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/hxk$a;)Z", "Lcom/oplus/aiunit/vision/m0k;", "d", "()Lcom/oplus/aiunit/vision/m0k;", "k", "()Z", "J", "generation", "Ljava/lang/String;", "currentTransportId", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "currentNodeIds", "Lcom/oplus/aiunit/vision/m0k;", "snapshot", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastCapabilitySynchronizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastCapabilitySynchronizer.kt\ncom/heytap/sports/cast/watch/protocol/SportCastDeviceCapabilityState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,300:1\n295#2,2:301\n*S KotlinDebug\n*F\n+ 1 SportCastCapabilitySynchronizer.kt\ncom/heytap/sports/cast/watch/protocol/SportCastDeviceCapabilityState\n*L\n81#1:301,2\n*E\n"})
/* loaded from: classes7.dex */
public final class n0k {

    /* renamed from: a, reason: from kotlin metadata */
    public long generation;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String currentTransportId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<String> currentNodeIds = new LinkedHashSet<>();

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public SportCastDeviceCapabilitySnapshot snapshot;

    public final synchronized void a(@NotNull String transportId, long exchangeGeneration, @NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(transportId, "transportId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        if (Intrinsics.areEqual(this.currentTransportId, transportId) && this.generation == exchangeGeneration) {
            this.currentNodeIds.add(nodeId);
        }
    }

    public final synchronized long b(@NotNull String transportId, @NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(transportId, "transportId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.generation++;
        this.currentTransportId = transportId;
        this.currentNodeIds.clear();
        this.currentNodeIds.add(transportId);
        this.currentNodeIds.add(nodeId);
        this.snapshot = null;
        return this.generation;
    }

    public final synchronized boolean c(@NotNull String transportId, long exchangeGeneration, @NotNull ScreenMirrorSportProto.DeviceCapability response) {
        Object next;
        try {
            Intrinsics.checkNotNullParameter(transportId, "transportId");
            Intrinsics.checkNotNullParameter(response, "response");
            if (Intrinsics.areEqual(this.currentTransportId, transportId) && this.generation == exchangeGeneration) {
                ScreenMirrorSportProto.DeviceInfo info = response.getInfo();
                Iterator<T> it = this.currentNodeIds.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!Intrinsics.areEqual((String) next, transportId)) {
                        break;
                    }
                }
                String str = (String) next;
                if (str == null) {
                    str = transportId;
                }
                String deviceName = info.getDeviceName();
                Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                String deviceModel = info.getDeviceModel();
                Intrinsics.checkNotNullExpressionValue(deviceModel, "getDeviceModel(...)");
                String deviceSku = info.getDeviceSku();
                Intrinsics.checkNotNullExpressionValue(deviceSku, "getDeviceSku(...)");
                String softwearVersion = info.getSoftwearVersion();
                Intrinsics.checkNotNullExpressionValue(softwearVersion, "getSoftwearVersion(...)");
                SportCastDeviceInfo sportCastDeviceInfo = new SportCastDeviceInfo(deviceName, deviceModel, deviceSku, softwearVersion);
                List<Integer> deviceCapabilitiesValueList = response.getDeviceCapabilitiesValueList();
                Intrinsics.checkNotNullExpressionValue(deviceCapabilitiesValueList, "getDeviceCapabilitiesValueList(...)");
                this.snapshot = new SportCastDeviceCapabilitySnapshot(transportId, str, sportCastDeviceInfo, CollectionsKt.toSet(deviceCapabilitiesValueList));
                return true;
            }
            return false;
        } finally {
        }
    }

    @Nullable
    public final synchronized SportCastDeviceCapabilitySnapshot d() {
        return this.snapshot;
    }

    public final synchronized void e(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        if (this.currentNodeIds.contains(nodeId)) {
            f();
        }
    }

    public final synchronized void f() {
        this.generation++;
        this.currentTransportId = null;
        this.currentNodeIds.clear();
        this.snapshot = null;
    }

    public final synchronized void g(@NotNull String transportId, long exchangeGeneration) {
        Intrinsics.checkNotNullParameter(transportId, "transportId");
        if (Intrinsics.areEqual(this.currentTransportId, transportId) && this.generation == exchangeGeneration) {
            this.snapshot = null;
        }
    }

    public final synchronized boolean h(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return this.currentNodeIds.contains(nodeId);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean i(@NotNull String transportId, @NotNull String nodeId) {
        boolean z;
        Intrinsics.checkNotNullParameter(transportId, "transportId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        if (this.snapshot == null || !Intrinsics.areEqual(this.currentTransportId, transportId)) {
            z = false;
        } else {
            if (!this.currentNodeIds.contains(transportId)) {
                if (this.currentNodeIds.contains(nodeId)) {
                }
            }
            z = true;
        }
        return z;
    }

    public final synchronized boolean j(@Nullable String expectedDeviceId, @Nullable hxk.ActiveNodeTarget activeTarget) {
        if (expectedDeviceId != null) {
            if (expectedDeviceId.length() != 0 && activeTarget != null) {
                if (!Intrinsics.areEqual(expectedDeviceId, activeTarget.getTransportId()) && !Intrinsics.areEqual(expectedDeviceId, activeTarget.getNodeId())) {
                    return false;
                }
                if (Intrinsics.areEqual(this.currentTransportId, activeTarget.getTransportId()) && (this.currentNodeIds.contains(activeTarget.getNodeId()) || this.currentNodeIds.contains(activeTarget.getTransportId()))) {
                    SportCastDeviceCapabilitySnapshot sportCastDeviceCapabilitySnapshot = this.snapshot;
                    if (sportCastDeviceCapabilitySnapshot == null) {
                        return false;
                    }
                    return sportCastDeviceCapabilitySnapshot.a().contains(1);
                }
                return false;
            }
        }
        return false;
    }

    public final synchronized boolean k() {
        boolean z;
        Set<Integer> setA;
        SportCastDeviceCapabilitySnapshot sportCastDeviceCapabilitySnapshot = this.snapshot;
        z = false;
        if (sportCastDeviceCapabilitySnapshot != null && (setA = sportCastDeviceCapabilitySnapshot.a()) != null) {
            if (setA.contains(Integer.valueOf(ScreenMirrorSportProto.Capability.FEATURE_SPORTS_CAST_V1.getNumber()))) {
                z = true;
            }
        }
        return z;
    }
}
