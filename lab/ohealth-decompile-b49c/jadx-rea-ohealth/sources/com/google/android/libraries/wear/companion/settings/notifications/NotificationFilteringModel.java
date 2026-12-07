package com.google.android.libraries.wear.companion.settings.notifications;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0002\u001d\u001eJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u0004H&J\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0004H&R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8&X§\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "", "muteAppNotifications", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", zzfjs.zzaA, "Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "unmuteAppNotifications", "setNotificationMuteStates", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "states", "", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationMuteState;", "muted", "getNotificationMuteStates", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "filter", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel$Filter;", "isWorkProfileInstalled", "appMuteStates", "Lcom/google/android/libraries/wear/companion/settings/notifications/AppMuteStates;", "getAppMuteStates$annotations", "()V", "getAppMuteStates", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "mutingMode", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel$MutingMode;", "getMutingMode", "Filter", "MutingMode", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationFilteringModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel$Filter;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "RECENTLY_NOTIFIED", "FREQUENTLY_NOTIFIED", "RECENTLY_INSTALLED", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Filter {
        public static final Filter ALL;
        public static final Filter FREQUENTLY_NOTIFIED;
        public static final Filter RECENTLY_INSTALLED;
        public static final Filter RECENTLY_NOTIFIED;
        private static final /* synthetic */ Filter[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Filter filter = new Filter("ALL", 0);
            ALL = filter;
            Filter filter2 = new Filter("RECENTLY_NOTIFIED", 1);
            RECENTLY_NOTIFIED = filter2;
            Filter filter3 = new Filter("FREQUENTLY_NOTIFIED", 2);
            FREQUENTLY_NOTIFIED = filter3;
            Filter filter4 = new Filter("RECENTLY_INSTALLED", 3);
            RECENTLY_INSTALLED = filter4;
            Filter[] filterArr = {filter, filter2, filter3, filter4};
            zza = filterArr;
            zzb = EnumEntriesKt.enumEntries(filterArr);
        }

        private Filter(String str, int i) {
        }

        public static EnumEntries<Filter> getEntries() {
            return zzb;
        }

        public static Filter valueOf(String str) {
            return (Filter) Enum.valueOf(Filter.class, str);
        }

        public static Filter[] values() {
            return (Filter[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel$MutingMode;", "", "<init>", "(Ljava/lang/String;I)V", "LOCAL", "CROSS_DEVICE", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class MutingMode {
        public static final MutingMode CROSS_DEVICE;
        public static final MutingMode LOCAL;
        private static final /* synthetic */ MutingMode[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            MutingMode mutingMode = new MutingMode("LOCAL", 0);
            LOCAL = mutingMode;
            MutingMode mutingMode2 = new MutingMode("CROSS_DEVICE", 1);
            CROSS_DEVICE = mutingMode2;
            MutingMode[] mutingModeArr = {mutingMode, mutingMode2};
            zza = mutingModeArr;
            zzb = EnumEntriesKt.enumEntries(mutingModeArr);
        }

        private MutingMode(String str, int i) {
        }

        public static EnumEntries<MutingMode> getEntries() {
            return zzb;
        }

        public static MutingMode valueOf(String str) {
            return (MutingMode) Enum.valueOf(MutingMode.class, str);
        }

        public static MutingMode[] values() {
            return (MutingMode[]) zza.clone();
        }
    }

    @Deprecated(message = "Use getNotificationsMuteStates instead.")
    static /* synthetic */ void getAppMuteStates$annotations() {
    }

    ValueStream<AppMuteStates> getAppMuteStates();

    ValueStream<MutingMode> getMutingMode();

    ValueStream<List<NotificationMuteState>> getNotificationMuteStates(Filter filter);

    boolean isWorkProfileInstalled();

    @Deprecated(message = "Use setNotificationsMuteStates instead")
    SingleValueStream<Boolean> muteAppNotifications(App app);

    SingleValueStream<SuccessOrFailure> setNotificationMuteStates(Iterable<? extends NotificationMuteState> states, boolean muted);

    @Deprecated(message = "Use setNotificationsMuteStates instead")
    SingleValueStream<Boolean> unmuteAppNotifications(App app);
}
