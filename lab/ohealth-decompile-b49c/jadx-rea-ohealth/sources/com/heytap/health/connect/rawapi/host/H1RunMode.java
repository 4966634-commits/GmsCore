package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHRunModeListener;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.k13;
import com.oplus.wearable.linkservice.WearableApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H1RunMode;", "Lcom/heytap/health/connect/rawapi/host/H0Heytap;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "addHRunModeListener", "", "listener", "Lcom/heytap/health/connect/rawapi/IHRunModeListener;", "removeHRunModeListener", "getRunMode", "", IDeviceEvent.FLAG_MAC, "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class H1RunMode extends H0Heytap {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1RunMode(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void addHRunModeListener(@NotNull IHRunModeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.d(listener);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public int getRunMode(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return getMOaf().k.getRunMode(mac);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void removeHRunModeListener(@NotNull IHRunModeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.g(listener);
    }
}
