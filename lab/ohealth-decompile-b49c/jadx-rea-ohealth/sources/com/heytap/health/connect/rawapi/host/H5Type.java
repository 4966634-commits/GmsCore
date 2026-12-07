package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import com.heytap.health.oaf.OafHost;
import com.oplus.wearable.linkservice.WearableApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H5Type;", "Lcom/heytap/health/connect/rawapi/host/H4File;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class H5Type extends H4File {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5Type(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
    }
}
