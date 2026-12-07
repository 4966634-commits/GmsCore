package com.heytap.health.dataShare.strava;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.dataShare.strava.StravaDataManager;
import com.heytap.health.dataShare.strava.data.IStravaStore;
import com.heytap.health.dataShare.strava.data.STWorkoutStore;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\bJ\"\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/dataShare/strava/StravaDataStoreFactory;", "", "<init>", "()V", "TAG", "", "map", "", "Lcom/heytap/health/dataShare/strava/StravaDataManager$TransportDataType;", "Lcom/heytap/health/dataShare/strava/data/IStravaStore;", "getDataStore", "key", "getOrDefault", "mClass", "Ljava/lang/Class;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StravaDataStoreFactory {

    @NotNull
    private static final String TAG = "ST_StravaDataStoreFactory";

    @NotNull
    public static final StravaDataStoreFactory INSTANCE = new StravaDataStoreFactory();

    @NotNull
    private static final Map<StravaDataManager.TransportDataType, IStravaStore> map = new ConcurrentHashMap();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StravaDataManager.TransportDataType.values().length];
            try {
                iArr[StravaDataManager.TransportDataType.WORKOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private StravaDataStoreFactory() {
    }

    private final IStravaStore getOrDefault(StravaDataManager.TransportDataType key, Class<? extends IStravaStore> mClass) {
        try {
            Map<StravaDataManager.TransportDataType, IStravaStore> map2 = map;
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
    public final IStravaStore getDataStore(@Nullable StravaDataManager.TransportDataType key) {
        if ((key == null ? -1 : WhenMappings.$EnumSwitchMapping$0[key.ordinal()]) == 1) {
            return getOrDefault(key, STWorkoutStore.class);
        }
        f2b.o(TAG, "do not support such data type by now!");
        return null;
    }
}
