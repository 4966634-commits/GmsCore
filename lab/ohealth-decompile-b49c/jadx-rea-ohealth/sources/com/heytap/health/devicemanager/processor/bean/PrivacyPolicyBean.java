package com.heytap.health.devicemanager.processor.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/PrivacyPolicyBean;", "", "clickTime", "", "version", "", DBTableConstants.DBWeightBodyFatTable.SN, "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getClickTime", "()J", "getVersion", "()Ljava/lang/String;", "getSn", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PrivacyPolicyBean {
    private final long clickTime;

    @NotNull
    private final String sn;

    @NotNull
    private final String version;

    public PrivacyPolicyBean(long j, @NotNull String version, @NotNull String sn) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sn, "sn");
        this.clickTime = j;
        this.version = version;
        this.sn = sn;
    }

    public static /* synthetic */ PrivacyPolicyBean copy$default(PrivacyPolicyBean privacyPolicyBean, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = privacyPolicyBean.clickTime;
        }
        if ((i & 2) != 0) {
            str = privacyPolicyBean.version;
        }
        if ((i & 4) != 0) {
            str2 = privacyPolicyBean.sn;
        }
        return privacyPolicyBean.copy(j, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getClickTime() {
        return this.clickTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSn() {
        return this.sn;
    }

    @NotNull
    public final PrivacyPolicyBean copy(long clickTime, @NotNull String version, @NotNull String sn) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sn, "sn");
        return new PrivacyPolicyBean(clickTime, version, sn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyPolicyBean)) {
            return false;
        }
        PrivacyPolicyBean privacyPolicyBean = (PrivacyPolicyBean) other;
        return this.clickTime == privacyPolicyBean.clickTime && Intrinsics.areEqual(this.version, privacyPolicyBean.version) && Intrinsics.areEqual(this.sn, privacyPolicyBean.sn);
    }

    public final long getClickTime() {
        return this.clickTime;
    }

    @NotNull
    public final String getSn() {
        return this.sn;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((Long.hashCode(this.clickTime) * 31) + this.version.hashCode()) * 31) + this.sn.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrivacyPolicyBean(clickTime=" + this.clickTime + ", version=" + this.version + ", sn=" + this.sn + ")";
    }
}
