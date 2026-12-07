package com.heytap.health.core.widget.charts.data;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b+\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010)\u001a\u00020\u0003H\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003Jo\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001a\"\u0004\b\u001d\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u00068"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "", "type", "", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Pair;", "ifShow", "", "isSelect", "isPeak", "x1", "", "y1", "x2", "y2", "<init>", "(Ljava/lang/String;Lkotlin/Pair;ZZZFFFF)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getMsg", "()Lkotlin/Pair;", "setMsg", "(Lkotlin/Pair;)V", "getIfShow", "()Z", "setIfShow", "(Z)V", "setSelect", "setPeak", "getX1", "()F", "setX1", "(F)V", "getY1", "setY1", "getX2", "setX2", "getY2", "setY2", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class RecordMsgData {
    private boolean ifShow;
    private boolean isPeak;
    private boolean isSelect;

    @NotNull
    private Pair<String, String> msg;

    @NotNull
    private String type;
    private float x1;
    private float x2;
    private float y1;
    private float y2;

    public RecordMsgData(@NotNull String type, @NotNull Pair<String, String> msg, boolean z, boolean z2, boolean z3, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.type = type;
        this.msg = msg;
        this.ifShow = z;
        this.isSelect = z2;
        this.isPeak = z3;
        this.x1 = f;
        this.y1 = f2;
        this.x2 = f3;
        this.y2 = f4;
    }

    public static /* synthetic */ RecordMsgData copy$default(RecordMsgData recordMsgData, String str, Pair pair, boolean z, boolean z2, boolean z3, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recordMsgData.type;
        }
        if ((i & 2) != 0) {
            pair = recordMsgData.msg;
        }
        if ((i & 4) != 0) {
            z = recordMsgData.ifShow;
        }
        if ((i & 8) != 0) {
            z2 = recordMsgData.isSelect;
        }
        if ((i & 16) != 0) {
            z3 = recordMsgData.isPeak;
        }
        if ((i & 32) != 0) {
            f = recordMsgData.x1;
        }
        if ((i & 64) != 0) {
            f2 = recordMsgData.y1;
        }
        if ((i & 128) != 0) {
            f3 = recordMsgData.x2;
        }
        if ((i & 256) != 0) {
            f4 = recordMsgData.y2;
        }
        float f5 = f3;
        float f6 = f4;
        float f7 = f;
        float f8 = f2;
        boolean z4 = z3;
        boolean z5 = z;
        return recordMsgData.copy(str, pair, z5, z2, z4, f7, f8, f5, f6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Pair<String, String> component2() {
        return this.msg;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIfShow() {
        return this.ifShow;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsPeak() {
        return this.isPeak;
    }

    /* renamed from: component6, reason: from getter */
    public final float getX1() {
        return this.x1;
    }

    /* renamed from: component7, reason: from getter */
    public final float getY1() {
        return this.y1;
    }

    /* renamed from: component8, reason: from getter */
    public final float getX2() {
        return this.x2;
    }

    /* renamed from: component9, reason: from getter */
    public final float getY2() {
        return this.y2;
    }

    @NotNull
    public final RecordMsgData copy(@NotNull String type, @NotNull Pair<String, String> msg, boolean ifShow, boolean isSelect, boolean isPeak, float x1, float y1, float x2, float y2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new RecordMsgData(type, msg, ifShow, isSelect, isPeak, x1, y1, x2, y2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordMsgData)) {
            return false;
        }
        RecordMsgData recordMsgData = (RecordMsgData) other;
        return Intrinsics.areEqual(this.type, recordMsgData.type) && Intrinsics.areEqual(this.msg, recordMsgData.msg) && this.ifShow == recordMsgData.ifShow && this.isSelect == recordMsgData.isSelect && this.isPeak == recordMsgData.isPeak && Float.compare(this.x1, recordMsgData.x1) == 0 && Float.compare(this.y1, recordMsgData.y1) == 0 && Float.compare(this.x2, recordMsgData.x2) == 0 && Float.compare(this.y2, recordMsgData.y2) == 0;
    }

    public final boolean getIfShow() {
        return this.ifShow;
    }

    @NotNull
    public final Pair<String, String> getMsg() {
        return this.msg;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final float getX1() {
        return this.x1;
    }

    public final float getX2() {
        return this.x2;
    }

    public final float getY1() {
        return this.y1;
    }

    public final float getY2() {
        return this.y2;
    }

    public int hashCode() {
        return (((((((((((((((this.type.hashCode() * 31) + this.msg.hashCode()) * 31) + Boolean.hashCode(this.ifShow)) * 31) + Boolean.hashCode(this.isSelect)) * 31) + Boolean.hashCode(this.isPeak)) * 31) + Float.hashCode(this.x1)) * 31) + Float.hashCode(this.y1)) * 31) + Float.hashCode(this.x2)) * 31) + Float.hashCode(this.y2);
    }

    public final boolean isPeak() {
        return this.isPeak;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setIfShow(boolean z) {
        this.ifShow = z;
    }

    public final void setMsg(@NotNull Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.msg = pair;
    }

    public final void setPeak(boolean z) {
        this.isPeak = z;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setX1(float f) {
        this.x1 = f;
    }

    public final void setX2(float f) {
        this.x2 = f;
    }

    public final void setY1(float f) {
        this.y1 = f;
    }

    public final void setY2(float f) {
        this.y2 = f;
    }

    @NotNull
    public String toString() {
        return "RecordMsgData(type='" + this.type + "', ifShow=" + this.ifShow + ", isSelect=" + this.isSelect + ", msg=" + this.msg + ")";
    }

    public /* synthetic */ RecordMsgData(String str, Pair pair, boolean z, boolean z2, boolean z3, float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, pair, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? 0.0f : f, (i & 64) != 0 ? 0.0f : f2, (i & 128) != 0 ? 0.0f : f3, (i & 256) != 0 ? 0.0f : f4);
    }
}
