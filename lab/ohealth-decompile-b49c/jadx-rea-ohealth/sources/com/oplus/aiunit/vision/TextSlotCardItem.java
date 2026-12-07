package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJP\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/t7n;", "", "", "slotId", DBHealthReviewPlan.TITLE, "text", "", "isSelected", "isFirst", "", "linkedImageBgColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;)Lcom/oplus/aiunit/vision/t7n;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "f", "c", "e", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.t7n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextSlotCardItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isSelected;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isFirst;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer linkedImageBgColor;

    public TextSlotCardItem(@NotNull String slotId, @NotNull String title, @Nullable String str, boolean z, boolean z2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.slotId = slotId;
        this.title = title;
        this.text = str;
        this.isSelected = z;
        this.isFirst = z2;
        this.linkedImageBgColor = num;
    }

    public static /* synthetic */ TextSlotCardItem b(TextSlotCardItem textSlotCardItem, String str, String str2, String str3, boolean z, boolean z2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textSlotCardItem.slotId;
        }
        if ((i & 2) != 0) {
            str2 = textSlotCardItem.title;
        }
        if ((i & 4) != 0) {
            str3 = textSlotCardItem.text;
        }
        if ((i & 8) != 0) {
            z = textSlotCardItem.isSelected;
        }
        if ((i & 16) != 0) {
            z2 = textSlotCardItem.isFirst;
        }
        if ((i & 32) != 0) {
            num = textSlotCardItem.linkedImageBgColor;
        }
        boolean z3 = z2;
        Integer num2 = num;
        return textSlotCardItem.a(str, str2, str3, z, z3, num2);
    }

    @NotNull
    public final TextSlotCardItem a(@NotNull String slotId, @NotNull String title, @Nullable String text, boolean isSelected, boolean isFirst, @Nullable Integer linkedImageBgColor) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new TextSlotCardItem(slotId, title, text, isSelected, isFirst, linkedImageBgColor);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getLinkedImageBgColor() {
        return this.linkedImageBgColor;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSlotCardItem)) {
            return false;
        }
        TextSlotCardItem textSlotCardItem = (TextSlotCardItem) other;
        return Intrinsics.areEqual(this.slotId, textSlotCardItem.slotId) && Intrinsics.areEqual(this.title, textSlotCardItem.title) && Intrinsics.areEqual(this.text, textSlotCardItem.text) && this.isSelected == textSlotCardItem.isSelected && this.isFirst == textSlotCardItem.isFirst && Intrinsics.areEqual(this.linkedImageBgColor, textSlotCardItem.linkedImageBgColor);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsFirst() {
        return this.isFirst;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public int hashCode() {
        int iHashCode = ((this.slotId.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isFirst)) * 31;
        Integer num = this.linkedImageBgColor;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextSlotCardItem(slotId=" + this.slotId + ", title=" + this.title + ", text=" + this.text + ", isSelected=" + this.isSelected + ", isFirst=" + this.isFirst + ", linkedImageBgColor=" + this.linkedImageBgColor + ")";
    }
}
