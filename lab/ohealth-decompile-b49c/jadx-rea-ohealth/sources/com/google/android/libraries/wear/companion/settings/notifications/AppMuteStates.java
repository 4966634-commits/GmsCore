package com.google.android.libraries.wear.companion.settings.notifications;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JI\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/AppMuteStates;", "", "allAppMuteStates", "", "Lcom/google/android/libraries/wear/companion/settings/notifications/AppMuteState;", "recentlyNotifiedAppMuteStates", "frequentlyNotifiedAppMuteStates", "recentlyInstalledAppMuteStates", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAllAppMuteStates", "()Ljava/util/List;", "getRecentlyNotifiedAppMuteStates", "getFrequentlyNotifiedAppMuteStates", "getRecentlyInstalledAppMuteStates", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AppMuteStates {

    /* renamed from: zza, reason: from toString */
    private final List allAppMuteStates;

    /* renamed from: zzb, reason: from toString */
    private final List recentlyNotifiedAppMuteStates;

    /* renamed from: zzc, reason: from toString */
    private final List frequentlyNotifiedAppMuteStates;

    /* renamed from: zzd, reason: from toString */
    private final List recentlyInstalledAppMuteStates;

    public AppMuteStates(List<AppMuteState> allAppMuteStates, List<AppMuteState> recentlyNotifiedAppMuteStates, List<AppMuteState> frequentlyNotifiedAppMuteStates, List<AppMuteState> recentlyInstalledAppMuteStates) {
        Intrinsics.checkNotNullParameter(allAppMuteStates, "allAppMuteStates");
        Intrinsics.checkNotNullParameter(recentlyNotifiedAppMuteStates, "recentlyNotifiedAppMuteStates");
        Intrinsics.checkNotNullParameter(frequentlyNotifiedAppMuteStates, "frequentlyNotifiedAppMuteStates");
        Intrinsics.checkNotNullParameter(recentlyInstalledAppMuteStates, "recentlyInstalledAppMuteStates");
        this.allAppMuteStates = allAppMuteStates;
        this.recentlyNotifiedAppMuteStates = recentlyNotifiedAppMuteStates;
        this.frequentlyNotifiedAppMuteStates = frequentlyNotifiedAppMuteStates;
        this.recentlyInstalledAppMuteStates = recentlyInstalledAppMuteStates;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppMuteStates copy$default(AppMuteStates appMuteStates, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = appMuteStates.allAppMuteStates;
        }
        if ((i & 2) != 0) {
            list2 = appMuteStates.recentlyNotifiedAppMuteStates;
        }
        if ((i & 4) != 0) {
            list3 = appMuteStates.frequentlyNotifiedAppMuteStates;
        }
        if ((i & 8) != 0) {
            list4 = appMuteStates.recentlyInstalledAppMuteStates;
        }
        return appMuteStates.copy(list, list2, list3, list4);
    }

    public final List<AppMuteState> component1() {
        return this.allAppMuteStates;
    }

    public final List<AppMuteState> component2() {
        return this.recentlyNotifiedAppMuteStates;
    }

    public final List<AppMuteState> component3() {
        return this.frequentlyNotifiedAppMuteStates;
    }

    public final List<AppMuteState> component4() {
        return this.recentlyInstalledAppMuteStates;
    }

    public final AppMuteStates copy(List<AppMuteState> allAppMuteStates, List<AppMuteState> recentlyNotifiedAppMuteStates, List<AppMuteState> frequentlyNotifiedAppMuteStates, List<AppMuteState> recentlyInstalledAppMuteStates) {
        Intrinsics.checkNotNullParameter(allAppMuteStates, "allAppMuteStates");
        Intrinsics.checkNotNullParameter(recentlyNotifiedAppMuteStates, "recentlyNotifiedAppMuteStates");
        Intrinsics.checkNotNullParameter(frequentlyNotifiedAppMuteStates, "frequentlyNotifiedAppMuteStates");
        Intrinsics.checkNotNullParameter(recentlyInstalledAppMuteStates, "recentlyInstalledAppMuteStates");
        return new AppMuteStates(allAppMuteStates, recentlyNotifiedAppMuteStates, frequentlyNotifiedAppMuteStates, recentlyInstalledAppMuteStates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppMuteStates)) {
            return false;
        }
        AppMuteStates appMuteStates = (AppMuteStates) other;
        return Intrinsics.areEqual(this.allAppMuteStates, appMuteStates.allAppMuteStates) && Intrinsics.areEqual(this.recentlyNotifiedAppMuteStates, appMuteStates.recentlyNotifiedAppMuteStates) && Intrinsics.areEqual(this.frequentlyNotifiedAppMuteStates, appMuteStates.frequentlyNotifiedAppMuteStates) && Intrinsics.areEqual(this.recentlyInstalledAppMuteStates, appMuteStates.recentlyInstalledAppMuteStates);
    }

    public final List<AppMuteState> getAllAppMuteStates() {
        return this.allAppMuteStates;
    }

    public final List<AppMuteState> getFrequentlyNotifiedAppMuteStates() {
        return this.frequentlyNotifiedAppMuteStates;
    }

    public final List<AppMuteState> getRecentlyInstalledAppMuteStates() {
        return this.recentlyInstalledAppMuteStates;
    }

    public final List<AppMuteState> getRecentlyNotifiedAppMuteStates() {
        return this.recentlyNotifiedAppMuteStates;
    }

    public int hashCode() {
        return (((((this.allAppMuteStates.hashCode() * 31) + this.recentlyNotifiedAppMuteStates.hashCode()) * 31) + this.frequentlyNotifiedAppMuteStates.hashCode()) * 31) + this.recentlyInstalledAppMuteStates.hashCode();
    }

    public String toString() {
        List list = this.allAppMuteStates;
        int length = String.valueOf(list).length();
        List list2 = this.recentlyNotifiedAppMuteStates;
        int length2 = String.valueOf(list2).length();
        List list3 = this.frequentlyNotifiedAppMuteStates;
        int length3 = String.valueOf(list3).length();
        List list4 = this.recentlyInstalledAppMuteStates;
        StringBuilder sb = new StringBuilder(length + 63 + length2 + 34 + length3 + 33 + String.valueOf(list4).length() + 1);
        sb.append("AppMuteStates(allAppMuteStates=");
        sb.append(list);
        sb.append(", recentlyNotifiedAppMuteStates=");
        sb.append(list2);
        sb.append(", frequentlyNotifiedAppMuteStates=");
        sb.append(list3);
        sb.append(", recentlyInstalledAppMuteStates=");
        sb.append(list4);
        sb.append(")");
        return sb.toString();
    }
}
