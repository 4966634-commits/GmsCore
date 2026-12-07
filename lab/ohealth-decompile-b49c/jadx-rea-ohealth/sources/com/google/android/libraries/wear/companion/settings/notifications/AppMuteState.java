package com.google.android.libraries.wear.companion.settings.notifications;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/AppMuteState;", "", zzfjs.zzaA, "Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "isMuted", "", "<init>", "(Lcom/google/android/libraries/wear/companion/settings/notifications/App;Z)V", "getApp", "()Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "()Z", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AppMuteState {

    /* renamed from: zza, reason: from toString */
    private final App app;

    /* renamed from: zzb, reason: from toString */
    private final boolean isMuted;

    public AppMuteState(App app, boolean z) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
        this.isMuted = z;
    }

    public static /* synthetic */ AppMuteState copy$default(AppMuteState appMuteState, App app, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            app = appMuteState.app;
        }
        if ((i & 2) != 0) {
            z = appMuteState.isMuted;
        }
        return appMuteState.copy(app, z);
    }

    /* renamed from: component1, reason: from getter */
    public final App getApp() {
        return this.app;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsMuted() {
        return this.isMuted;
    }

    public final AppMuteState copy(App app, boolean isMuted) {
        Intrinsics.checkNotNullParameter(app, "app");
        return new AppMuteState(app, isMuted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppMuteState)) {
            return false;
        }
        AppMuteState appMuteState = (AppMuteState) other;
        return Intrinsics.areEqual(this.app, appMuteState.app) && this.isMuted == appMuteState.isMuted;
    }

    public final App getApp() {
        return this.app;
    }

    public int hashCode() {
        return (this.app.hashCode() * 31) + Boolean.hashCode(this.isMuted);
    }

    public final boolean isMuted() {
        return this.isMuted;
    }

    public String toString() {
        App app = this.app;
        int length = String.valueOf(app).length();
        boolean z = this.isMuted;
        StringBuilder sb = new StringBuilder(length + 27 + String.valueOf(z).length() + 1);
        sb.append("AppMuteState(app=");
        sb.append(app);
        sb.append(", isMuted=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
