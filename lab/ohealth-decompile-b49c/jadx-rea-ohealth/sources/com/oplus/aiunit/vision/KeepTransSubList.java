package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u0012\u0010\r\"\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/lka;", "", "", "description", DBHealthReviewPlan.TITLE, "", DBDataCollection.COUNT, TypedValues.AttributesType.S_TARGET, "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDescription", "setDescription", "(Ljava/lang/String;)V", "b", "getTitle", "setTitle", "c", "I", "getCount", "setCount", "(I)V", "d", "setTarget", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lka, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class KeepTransSubList {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("description")
    @Nullable
    private String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName(DBHealthReviewPlan.TITLE)
    @Nullable
    private String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName(DBDataCollection.COUNT)
    private int count;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName(TypedValues.AttributesType.S_TARGET)
    private int target;

    public KeepTransSubList() {
        this(null, null, 0, 0, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getTarget() {
        return this.target;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeepTransSubList)) {
            return false;
        }
        KeepTransSubList keepTransSubList = (KeepTransSubList) other;
        return Intrinsics.areEqual(this.description, keepTransSubList.description) && Intrinsics.areEqual(this.title, keepTransSubList.title) && this.count == keepTransSubList.count && this.target == keepTransSubList.target;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.target);
    }

    @NotNull
    public String toString() {
        return "KeepTransSubList(description=" + this.description + ", title=" + this.title + ", count=" + this.count + ", target=" + this.target + ")";
    }

    public KeepTransSubList(@Nullable String str, @Nullable String str2, int i, int i2) {
        this.description = str;
        this.title = str2;
        this.count = i;
        this.target = i2;
    }

    public /* synthetic */ KeepTransSubList(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
