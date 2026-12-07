package com.heytap.health.sleep.day.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;", "o", "()Lcom/heytap/health/base/livedata/OLiveData;", "j", "Lcom/heytap/health/base/livedata/OLiveData;", "mObservableStyle", "SleepCardStyle", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepCardStyleViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<SleepCardStyle> mObservableStyle = new OLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;", "", "<init>", "(Ljava/lang/String;I)V", "SLEEP_ANALYSIS", "SLEEP_COACH", "NONE", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SleepCardStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SleepCardStyle[] $VALUES;
        public static final SleepCardStyle SLEEP_ANALYSIS = new SleepCardStyle("SLEEP_ANALYSIS", 0);
        public static final SleepCardStyle SLEEP_COACH = new SleepCardStyle("SLEEP_COACH", 1);
        public static final SleepCardStyle NONE = new SleepCardStyle("NONE", 2);

        private static final /* synthetic */ SleepCardStyle[] $values() {
            return new SleepCardStyle[]{SLEEP_ANALYSIS, SLEEP_COACH, NONE};
        }

        static {
            SleepCardStyle[] sleepCardStyleArr$values = $values();
            $VALUES = sleepCardStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sleepCardStyleArr$values);
        }

        private SleepCardStyle(String str, int i) {
        }

        @NotNull
        public static EnumEntries<SleepCardStyle> getEntries() {
            return $ENTRIES;
        }

        public static SleepCardStyle valueOf(String str) {
            return (SleepCardStyle) Enum.valueOf(SleepCardStyle.class, str);
        }

        public static SleepCardStyle[] values() {
            return (SleepCardStyle[]) $VALUES.clone();
        }
    }

    @NotNull
    public final OLiveData<SleepCardStyle> o() {
        return this.mObservableStyle;
    }
}
