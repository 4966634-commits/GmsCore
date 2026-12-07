package com.heytap.health.cervical_vertebra.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.platform.account.webview.constant.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "Ljava/io/Serializable;", "type", "", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, Constants.KEY_WEB_URL, "", "size", "", "<init>", "(IIILjava/lang/String;J)V", "getType", "()I", "getTitle", "setTitle", "(I)V", "getDesc", "setDesc", "getUrl", "()Ljava/lang/String;", "getSize", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class CervicalSpine implements Serializable {
    private int desc;
    private final long size;
    private int title;
    private final int type;

    @Nullable
    private final String url;

    public CervicalSpine(int i, int i2, int i3, @Nullable String str, long j) {
        this.type = i;
        this.title = i2;
        this.desc = i3;
        this.url = str;
        this.size = j;
    }

    public static /* synthetic */ CervicalSpine copy$default(CervicalSpine cervicalSpine, int i, int i2, int i3, String str, long j, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = cervicalSpine.type;
        }
        if ((i4 & 2) != 0) {
            i2 = cervicalSpine.title;
        }
        if ((i4 & 4) != 0) {
            i3 = cervicalSpine.desc;
        }
        if ((i4 & 8) != 0) {
            str = cervicalSpine.url;
        }
        if ((i4 & 16) != 0) {
            j = cervicalSpine.size;
        }
        long j2 = j;
        return cervicalSpine.copy(i, i2, i3, str, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDesc() {
        return this.desc;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component5, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @NotNull
    public final CervicalSpine copy(int type, int title, int desc, @Nullable String url, long size) {
        return new CervicalSpine(type, title, desc, url, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CervicalSpine)) {
            return false;
        }
        CervicalSpine cervicalSpine = (CervicalSpine) other;
        return this.type == cervicalSpine.type && this.title == cervicalSpine.title && this.desc == cervicalSpine.desc && Intrinsics.areEqual(this.url, cervicalSpine.url) && this.size == cervicalSpine.size;
    }

    public final int getDesc() {
        return this.desc;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.title)) * 31) + Integer.hashCode(this.desc)) * 31;
        String str = this.url;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.size);
    }

    public final void setDesc(int i) {
        this.desc = i;
    }

    public final void setTitle(int i) {
        this.title = i;
    }

    @NotNull
    public String toString() {
        return "CervicalSpine(type=" + this.type + ", title=" + this.title + ", desc=" + this.desc + ", url=" + this.url + ", size=" + this.size + ")";
    }

    public /* synthetic */ CervicalSpine(int i, int i2, int i3, String str, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? null : str, j);
    }
}
