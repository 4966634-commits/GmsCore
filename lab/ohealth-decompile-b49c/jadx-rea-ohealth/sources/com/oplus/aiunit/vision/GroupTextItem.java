package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u0016¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/bk8;", "", "", "widgetAtt", "fontIndex0", "fontIndex1", "fontIndex", "digitEn", "fontDigit", "reserved0", "reserved1", "<init>", "(IIIIIIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getWidgetAtt", "b", "getFontIndex0", "c", "getFontIndex1", "d", "getFontIndex", "e", "getDigitEn", "f", "getFontDigit", "g", "getReserved0", CmcdData.STREAMING_FORMAT_HLS, "getReserved1", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bk8, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class GroupTextItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int widgetAtt;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int fontIndex0;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int fontIndex1;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int fontIndex;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int digitEn;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int fontDigit;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int reserved0;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int reserved1;

    public GroupTextItem() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
    }

    public final void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.h(this.widgetAtt);
        writer.h(this.fontIndex0);
        writer.h(this.fontIndex1);
        writer.h(this.fontIndex);
        writer.c(this.digitEn);
        writer.c(this.fontDigit);
        writer.c(this.reserved0);
        writer.c(this.reserved1);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupTextItem)) {
            return false;
        }
        GroupTextItem groupTextItem = (GroupTextItem) other;
        return this.widgetAtt == groupTextItem.widgetAtt && this.fontIndex0 == groupTextItem.fontIndex0 && this.fontIndex1 == groupTextItem.fontIndex1 && this.fontIndex == groupTextItem.fontIndex && this.digitEn == groupTextItem.digitEn && this.fontDigit == groupTextItem.fontDigit && this.reserved0 == groupTextItem.reserved0 && this.reserved1 == groupTextItem.reserved1;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.widgetAtt) * 31) + Integer.hashCode(this.fontIndex0)) * 31) + Integer.hashCode(this.fontIndex1)) * 31) + Integer.hashCode(this.fontIndex)) * 31) + Integer.hashCode(this.digitEn)) * 31) + Integer.hashCode(this.fontDigit)) * 31) + Integer.hashCode(this.reserved0)) * 31) + Integer.hashCode(this.reserved1);
    }

    @NotNull
    public String toString() {
        return "GroupTextItem(widgetAtt=" + this.widgetAtt + ", fontIndex0=" + this.fontIndex0 + ", fontIndex1=" + this.fontIndex1 + ", fontIndex=" + this.fontIndex + ", digitEn=" + this.digitEn + ", fontDigit=" + this.fontDigit + ", reserved0=" + this.reserved0 + ", reserved1=" + this.reserved1 + ")";
    }

    public GroupTextItem(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.widgetAtt = i;
        this.fontIndex0 = i2;
        this.fontIndex1 = i3;
        this.fontIndex = i4;
        this.digitEn = i5;
        this.fontDigit = i6;
        this.reserved0 = i7;
        this.reserved1 = i8;
    }

    public /* synthetic */ GroupTextItem(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 65535 : i, (i9 & 2) != 0 ? 65535 : i2, (i9 & 4) != 0 ? 65535 : i3, (i9 & 8) != 0 ? 65535 : i4, (i9 & 16) != 0 ? 0 : i5, (i9 & 32) != 0 ? 255 : i6, (i9 & 64) != 0 ? 0 : i7, (i9 & 128) != 0 ? 0 : i8);
    }
}
