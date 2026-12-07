package com.heytap.health.dataShare;

import com.heytap.health.dataShare.GoogleFitAuthHandler;
import com.heytap.health.dataShare.concretedatastore.CaloriesDataStore;
import com.heytap.health.dataShare.concretedatastore.HeartRateStore;
import com.heytap.health.dataShare.concretedatastore.SleepDataStore;
import com.heytap.health.dataShare.concretedatastore.StepDataStore;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class DataStoreFactory {
    private static final String TAG = "DataStoreFactory";
    private static Map<GoogleFitAuthHandler.TransportDataType, DataStore> map = new ConcurrentHashMap();

    /* renamed from: com.heytap.health.dataShare.DataStoreFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType;

        static {
            int[] iArr = new int[GoogleFitAuthHandler.TransportDataType.values().length];
            $SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType = iArr;
            try {
                iArr[GoogleFitAuthHandler.TransportDataType.STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType[GoogleFitAuthHandler.TransportDataType.CALORIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType[GoogleFitAuthHandler.TransportDataType.HEART_RATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType[GoogleFitAuthHandler.TransportDataType.SLEEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static DataStore getDataStore(GoogleFitAuthHandler.TransportDataType transportDataType) {
        int i = AnonymousClass1.$SwitchMap$com$heytap$health$dataShare$GoogleFitAuthHandler$TransportDataType[transportDataType.ordinal()];
        if (i == 1) {
            return getOrDefault(transportDataType, StepDataStore.class);
        }
        if (i == 2) {
            return getOrDefault(transportDataType, CaloriesDataStore.class);
        }
        if (i == 3) {
            return getOrDefault(transportDataType, HeartRateStore.class);
        }
        if (i == 4) {
            return getOrDefault(transportDataType, SleepDataStore.class);
        }
        throw new IllegalArgumentException("do not support such data type by now!");
    }

    private static DataStore getOrDefault(GoogleFitAuthHandler.TransportDataType transportDataType, Class<? extends DataStore> cls) {
        try {
            if (map.get(transportDataType) == null) {
                map.put(transportDataType, cls.newInstance());
            }
            return map.get(transportDataType);
        } catch (Exception e) {
            f2b.g(TAG, e.getMessage());
            return null;
        }
    }
}
