package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/qi7;", "", "<init>", "()V", "", "deviceId", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/util/Set;", "Lcom/oplus/aiunit/vision/pi7;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pi7;", "otaVersion", "", "sports", "", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;)V", "d", "b", "(Ljava/lang/String;)Ljava/lang/String;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatmaxSportCapabilityStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatmaxSportCapabilityStore.kt\ncom/heytap/sports/recommend/service/FatmaxSportCapabilityStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
/* loaded from: classes7.dex */
public final class qi7 {

    @NotNull
    public static final qi7 a = new qi7();

    @Nullable
    public final Set<Integer> a(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isConnected(deviceId)) {
            return null;
        }
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(deviceId);
        String strD = ri7.d(boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getOtaVersion() : null);
        FatmaxSportCapabilitySnapshot fatmaxSportCapabilitySnapshotC = c(deviceId);
        if (fatmaxSportCapabilitySnapshotC != null) {
            if (!Intrinsics.areEqual(fatmaxSportCapabilitySnapshotC.getQueriedOtaVersion(), strD)) {
                fatmaxSportCapabilitySnapshotC = null;
            }
            if (fatmaxSportCapabilitySnapshotC != null) {
                return fatmaxSportCapabilitySnapshotC.b();
            }
        }
        return null;
    }

    public final String b(String deviceId) {
        String strC = ri7.c(deviceId);
        if (strC.length() <= 0) {
            strC = null;
        }
        if (strC == null) {
            return null;
        }
        return "fatmax_supported_sports_" + strC;
    }

    @Nullable
    public final FatmaxSportCapabilitySnapshot c(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        String strB = b(deviceId);
        if (strB == null) {
            return null;
        }
        String strU = hnh.m("Recommend").u(strB, "");
        Intrinsics.checkNotNull(strU);
        return ri7.a(strU);
    }

    public final void d() {
        euf.a.z("com.heytap.sports.recommend.action.FATMAX_SPORTS_UPDATED");
    }

    public final void e(@NotNull String deviceId, @Nullable String otaVersion, @NotNull Collection<Integer> sports) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sports, "sports");
        String strB = b(deviceId);
        if (strB == null) {
            return;
        }
        hnh.m("Recommend").B(strB, ri7.b(otaVersion, sports));
        d();
    }
}
