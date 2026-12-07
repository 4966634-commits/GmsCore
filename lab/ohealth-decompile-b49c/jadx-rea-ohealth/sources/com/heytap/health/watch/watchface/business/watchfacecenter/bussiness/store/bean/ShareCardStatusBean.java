package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/ShareCardStatusBean;", "", "<init>", "()V", "visible", "", "getVisible", "()Z", "setVisible", "(Z)V", "previewUrl", "", "reviewingCount", "", "getReviewingCount", "()I", "setReviewingCount", "(I)V", "reviewCompletedCount", "getReviewCompletedCount", "setReviewCompletedCount", "reviewingDplink", "getReviewingDplink", "()Ljava/lang/String;", "setReviewingDplink", "(Ljava/lang/String;)V", "shareCodeListDplink", "getShareCodeListDplink", "setShareCodeListDplink", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareCardStatusBean {
    public static final int $stable = 8;
    private int reviewCompletedCount;
    private int reviewingCount;
    private boolean visible;

    @JvmField
    @Nullable
    public String previewUrl = "";

    @Nullable
    private String reviewingDplink = "";

    @Nullable
    private String shareCodeListDplink = "";

    public final int getReviewCompletedCount() {
        return this.reviewCompletedCount;
    }

    public final int getReviewingCount() {
        return this.reviewingCount;
    }

    @Nullable
    public final String getReviewingDplink() {
        return this.reviewingDplink;
    }

    @Nullable
    public final String getShareCodeListDplink() {
        return this.shareCodeListDplink;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setReviewCompletedCount(int i) {
        this.reviewCompletedCount = i;
    }

    public final void setReviewingCount(int i) {
        this.reviewingCount = i;
    }

    public final void setReviewingDplink(@Nullable String str) {
        this.reviewingDplink = str;
    }

    public final void setShareCodeListDplink(@Nullable String str) {
        this.shareCodeListDplink = str;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }
}
