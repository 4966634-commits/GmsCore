package com.heytap.health.dataShare.healthconnect;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.dataShare.healthconnect.HealthConnectDataManager;
import com.heytap.health.dataShare.healthconnect.data.HCDailyActivityStore;
import com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore;
import com.heytap.health.dataShare.healthconnect.data.HCHeightDataStore;
import com.heytap.health.dataShare.healthconnect.data.HCHrvDataStore;
import com.heytap.health.dataShare.healthconnect.data.HCRespiratoryRateStore;
import com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore;
import com.heytap.health.dataShare.healthconnect.data.HCSpo2DataStore;
import com.heytap.health.dataShare.healthconnect.data.HCWeightDataStore;
import com.heytap.health.dataShare.healthconnect.data.HCWorkoutStore;
import com.heytap.health.dataShare.healthconnect.data.IHCDataStore;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\bJ\"\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/HCDataStoreFactory;", "", "<init>", "()V", "TAG", "", "map", "", "Lcom/heytap/health/dataShare/healthconnect/HealthConnectDataManager$TransportDataType;", "Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "getDataStore", "key", "getOrDefault", "mClass", "Ljava/lang/Class;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HCDataStoreFactory {

    @NotNull
    private static final String TAG = "HC_HCDataStoreFactory";

    @NotNull
    public static final HCDataStoreFactory INSTANCE = new HCDataStoreFactory();

    @NotNull
    private static final Map<HealthConnectDataManager.TransportDataType, IHCDataStore> map = new ConcurrentHashMap();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HealthConnectDataManager.TransportDataType.values().length];
            try {
                iArr[HealthConnectDataManager.TransportDataType.DAILY_ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.HEART_RATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.SLEEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.OXYGEN_SATURATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.HEIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.WEIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.HRV.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.RESPIRATORY_RATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[HealthConnectDataManager.TransportDataType.WORKOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private HCDataStoreFactory() {
    }

    private final IHCDataStore getOrDefault(HealthConnectDataManager.TransportDataType key, Class<? extends IHCDataStore> mClass) {
        try {
            Map<HealthConnectDataManager.TransportDataType, IHCDataStore> map2 = map;
            if (map2.get(key) == null) {
                map2.put(key, mClass.getDeclaredConstructor(null).newInstance(null));
            }
            return map2.get(key);
        } catch (Exception e) {
            f2b.g(TAG, e.getMessage());
            return null;
        }
    }

    @Nullable
    public final IHCDataStore getDataStore(@Nullable HealthConnectDataManager.TransportDataType key) {
        switch (key == null ? -1 : WhenMappings.$EnumSwitchMapping$0[key.ordinal()]) {
            case 1:
                return getOrDefault(key, HCDailyActivityStore.class);
            case 2:
                return getOrDefault(key, HCHeartRateStore.class);
            case 3:
                return getOrDefault(key, HCSleepDataStore.class);
            case 4:
                return getOrDefault(key, HCSpo2DataStore.class);
            case 5:
                return getOrDefault(key, HCHeightDataStore.class);
            case 6:
                return getOrDefault(key, HCWeightDataStore.class);
            case 7:
                return getOrDefault(key, HCHrvDataStore.class);
            case 8:
                return getOrDefault(key, HCRespiratoryRateStore.class);
            case 9:
                return getOrDefault(key, HCWorkoutStore.class);
            default:
                f2b.o(TAG, "do not support such data type by now!");
                return null;
        }
    }
}
