package com.google.android.libraries.wear.companion.battery;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u0000 \u00132\u00020\u0001:\u0002\u0012\u0013J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\fH'J\b\u0010\u0011\u001a\u00020\fH'R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/battery/BatteryModel;", "", "batteryStatisticsColdStream", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/battery/BatteryStatistics;", "getBatteryStatisticsColdStream", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "batteryStatistics", "getBatteryStatistics$annotations", "()V", "getBatteryStatistics", "refreshBatteryData", "", "setUpdateIntervalInMillis", "updateIntervalInMillis", "", "startBatteryStatisticsUpdates", "stopBatteryStatisticsUpdates", "Factory", "Companion", "java.com.google.android.libraries.wear.companion.battery_battery"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BatteryModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/battery/BatteryModel$Companion;", "", "<init>", "()V", "BATTERY_REFRESH_DEFAULT_INTERVAL_MILLIS", "", "getBATTERY_REFRESH_DEFAULT_INTERVAL_MILLIS", "()J", "BATTERY_REFRESH_LOWER_LIMIT_MILLIS", "getBATTERY_REFRESH_LOWER_LIMIT_MILLIS", "java.com.google.android.libraries.wear.companion.battery_battery"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion zza = new Companion();
        private static final long zzb;
        private static final long zzc;

        static {
            TimeUnit timeUnit = TimeUnit.MINUTES;
            zzb = timeUnit.toMillis(1L);
            zzc = timeUnit.toMillis(1L);
        }

        private Companion() {
        }

        public final long zza() {
            return zzb;
        }

        public final long zzb() {
            return zzc;
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This API will be removed in a future version of the SDK because using this stream requires developers to manage [startBatteryStatisticsUpdates] and [stopBatteryStatisticsUpdates], which is unnecessarily difficult and error-prone. It is recommended to migrate to using [batteryStatisticsColdStream] instead.", replaceWith = @ReplaceWith(expression = "batteryStatisticsColdStream", imports = {}))
    static /* synthetic */ void getBatteryStatistics$annotations() {
    }

    ValueStream<BatteryStatistics> getBatteryStatistics();

    ValueStream<BatteryStatistics> getBatteryStatisticsColdStream();

    void refreshBatteryData();

    void setUpdateIntervalInMillis(long updateIntervalInMillis);

    @Deprecated(level = DeprecationLevel.WARNING, message = "observe batteryStatisticsColdStream directly and call StreamDisposable#dispose to stop", replaceWith = @ReplaceWith(expression = "batteryStatisticsColdStream", imports = {}))
    void startBatteryStatisticsUpdates();

    @Deprecated(level = DeprecationLevel.WARNING, message = "observe batteryStatisticsColdStream directly and call StreamDisposable#dispose to stop", replaceWith = @ReplaceWith(expression = "batteryStatisticsColdStream", imports = {}))
    void startBatteryStatisticsUpdates(long updateIntervalInMillis);

    @Deprecated(level = DeprecationLevel.WARNING, message = "observe batteryStatisticsColdStream directly and call StreamDisposable#dispose to stop", replaceWith = @ReplaceWith(expression = "batteryStatisticsColdStream", imports = {}))
    void stopBatteryStatisticsUpdates();
}
