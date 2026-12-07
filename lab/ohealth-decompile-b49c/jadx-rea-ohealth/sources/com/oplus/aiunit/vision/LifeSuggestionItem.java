package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0011\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/lta;", "", "", "iconResId", "", DBHealthReviewPlan.TITLE, DBDataCollection.CONTENT, "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "c", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lta, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class LifeSuggestionItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconResId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String content;

    public LifeSuggestionItem(int i, @NotNull String title, @NotNull String content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.iconResId = i;
        this.title = title;
        this.content = content;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconResId() {
        return this.iconResId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LifeSuggestionItem)) {
            return false;
        }
        LifeSuggestionItem lifeSuggestionItem = (LifeSuggestionItem) other;
        return this.iconResId == lifeSuggestionItem.iconResId && Intrinsics.areEqual(this.title, lifeSuggestionItem.title) && Intrinsics.areEqual(this.content, lifeSuggestionItem.content);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.iconResId) * 31) + this.title.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "LifeSuggestionItem(iconResId=" + this.iconResId + ", title=" + this.title + ", content=" + this.content + ")";
    }
}
