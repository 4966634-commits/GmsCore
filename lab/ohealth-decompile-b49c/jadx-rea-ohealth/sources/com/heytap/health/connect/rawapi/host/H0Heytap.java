package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.oaf.OafHost;
import com.oplus.wearable.linkservice.WearableApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H0Heytap;", "Lcom/heytap/health/connect/rawapi/IHeytap$Stub;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "getMContext", "()Landroid/content/Context;", "getMPkgName", "()Ljava/lang/String;", "getMOlink", "()Lcom/oplus/wearable/linkservice/WearableApiManager;", "getMOaf", "()Lcom/heytap/health/oaf/OafHost;", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class H0Heytap extends IHeytap.Stub {

    @NotNull
    private final Context mContext;

    @NotNull
    private final OafHost mOaf;

    @NotNull
    private final WearableApiManager mOlink;

    @NotNull
    private final String mPkgName;

    public H0Heytap(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
        this.mContext = mContext;
        this.mPkgName = mPkgName;
        this.mOlink = mOlink;
        this.mOaf = mOaf;
    }

    @NotNull
    public final Context getMContext() {
        return this.mContext;
    }

    @NotNull
    public final OafHost getMOaf() {
        return this.mOaf;
    }

    @NotNull
    public final WearableApiManager getMOlink() {
        return this.mOlink;
    }

    @NotNull
    public final String getMPkgName() {
        return this.mPkgName;
    }
}
