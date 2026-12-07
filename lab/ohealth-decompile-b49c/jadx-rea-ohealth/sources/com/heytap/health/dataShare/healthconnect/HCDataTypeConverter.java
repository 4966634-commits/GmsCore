package com.heytap.health.dataShare.healthconnect;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.health.dataShare.healthconnect.HealthConnectDataManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/HCDataTypeConverter;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HCDataTypeConverter {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<Integer, HealthConnectDataManager.TransportDataType> map;

    @NotNull
    private static final Map<HealthConnectDataManager.TransportDataType, Integer> tableMap;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0007H\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/HCDataTypeConverter$Companion;", "", "<init>", "()V", "map", "", "", "Lcom/heytap/health/dataShare/healthconnect/HealthConnectDataManager$TransportDataType;", "tableMap", "getOrDefault", "key", "getTableOrDefault", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final HealthConnectDataManager.TransportDataType getOrDefault(int key) {
            if (HCDataTypeConverter.map.containsKey(Integer.valueOf(key))) {
                return (HealthConnectDataManager.TransportDataType) HCDataTypeConverter.map.get(Integer.valueOf(key));
            }
            return null;
        }

        @JvmStatic
        public final int getTableOrDefault(@NotNull HealthConnectDataManager.TransportDataType key) {
            Integer num;
            Intrinsics.checkNotNullParameter(key, "key");
            if (!HCDataTypeConverter.tableMap.containsKey(key) || (num = (Integer) HCDataTypeConverter.tableMap.get(key)) == null) {
                return -1;
            }
            return num.intValue();
        }

        private Companion() {
        }
    }

    static {
        HealthConnectDataManager.TransportDataType transportDataType = HealthConnectDataManager.TransportDataType.DAILY_ACTIVITY;
        Pair pair = TuplesKt.to(1001, transportDataType);
        HealthConnectDataManager.TransportDataType transportDataType2 = HealthConnectDataManager.TransportDataType.HEART_RATE;
        Pair pair2 = TuplesKt.to(1008, transportDataType2);
        HealthConnectDataManager.TransportDataType transportDataType3 = HealthConnectDataManager.TransportDataType.SLEEP;
        Pair pair3 = TuplesKt.to(1052, transportDataType3);
        HealthConnectDataManager.TransportDataType transportDataType4 = HealthConnectDataManager.TransportDataType.OXYGEN_SATURATION;
        Pair pair4 = TuplesKt.to(1014, transportDataType4);
        HealthConnectDataManager.TransportDataType transportDataType5 = HealthConnectDataManager.TransportDataType.HEIGHT;
        Pair pair5 = TuplesKt.to(1040, transportDataType5);
        HealthConnectDataManager.TransportDataType transportDataType6 = HealthConnectDataManager.TransportDataType.WEIGHT;
        Pair pair6 = TuplesKt.to(1021, transportDataType6);
        Integer numValueOf = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED);
        HealthConnectDataManager.TransportDataType transportDataType7 = HealthConnectDataManager.TransportDataType.HRV;
        Pair pair7 = TuplesKt.to(numValueOf, transportDataType7);
        HealthConnectDataManager.TransportDataType transportDataType8 = HealthConnectDataManager.TransportDataType.RESPIRATORY_RATE;
        Pair pair8 = TuplesKt.to(1048, transportDataType8);
        HealthConnectDataManager.TransportDataType transportDataType9 = HealthConnectDataManager.TransportDataType.WORKOUT;
        map = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(1004, transportDataType9));
        tableMap = MapsKt.mapOf(TuplesKt.to(transportDataType, 1001), TuplesKt.to(transportDataType2, 1008), TuplesKt.to(transportDataType3, 1052), TuplesKt.to(transportDataType4, 1014), TuplesKt.to(transportDataType5, 1040), TuplesKt.to(transportDataType6, 1021), TuplesKt.to(transportDataType7, numValueOf), TuplesKt.to(transportDataType8, 1048), TuplesKt.to(transportDataType9, 1004));
    }

    @JvmStatic
    @Nullable
    public static final HealthConnectDataManager.TransportDataType getOrDefault(int i) {
        return INSTANCE.getOrDefault(i);
    }

    @JvmStatic
    public static final int getTableOrDefault(@NotNull HealthConnectDataManager.TransportDataType transportDataType) {
        return INSTANCE.getTableOrDefault(transportDataType);
    }
}
