package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001dB¹\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013JÈ\u0001\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00062\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00062\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010&R4\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010#\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010&R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R4\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R4\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010(\u001a\u0004\b9\u0010*\"\u0004\b:\u0010,R.\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\bA\u0010\u0017\"\u0004\bB\u0010!R4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\bC\u0010*\"\u0004\bD\u0010,¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/eqk;", "", "", "shareName", "", "icon", "Lkotlin/Function2;", "Landroid/content/Context;", DBHealthReviewPlan.TITLE, "quantity", "", "isBest", "value", DBHealthIndicatorDetail.UNIT, "Lkotlin/Function1;", "subSeparator", "subValue", "subUnit", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "g", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/oplus/aiunit/vision/eqk;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "k", "setShareName", "(Ljava/lang/String;)V", "b", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setIcon", "(I)V", "c", "Lkotlin/jvm/functions/Function2;", "o", "()Lkotlin/jvm/functions/Function2;", "setTitle", "(Lkotlin/jvm/functions/Function2;)V", "d", "j", "setQuantity", "e", "Z", "r", "()Z", "setBest", "(Z)V", "f", "q", "setValue", TtmlNode.TAG_P, "setUnit", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/jvm/functions/Function1;", CmcdData.STREAM_TYPE_LIVE, "()Lkotlin/jvm/functions/Function1;", "setSubSeparator", "(Lkotlin/jvm/functions/Function1;)V", "n", "setSubValue", CmcdData.OBJECT_TYPE_MANIFEST, "setSubUnit", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.eqk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportSummaryBean {
    public static final int l = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String shareName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public Function2<? super Context, ? super Integer, String> title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int quantity;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isBest;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public Function2<? super Context, ? super Integer, String> value;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public Function2<? super Context, ? super Integer, String> unit;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public Function1<? super Context, String> subSeparator;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public String subValue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public Function2<? super Context, ? super Integer, String> subUnit;

    public SportSummaryBean(@NotNull String shareName, int i, @NotNull Function2<? super Context, ? super Integer, String> title, int i2, boolean z, @NotNull Function2<? super Context, ? super Integer, String> value, @NotNull Function2<? super Context, ? super Integer, String> unit, @NotNull Function1<? super Context, String> subSeparator, @NotNull String subValue, @NotNull Function2<? super Context, ? super Integer, String> subUnit) {
        Intrinsics.checkNotNullParameter(shareName, "shareName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(subSeparator, "subSeparator");
        Intrinsics.checkNotNullParameter(subValue, "subValue");
        Intrinsics.checkNotNullParameter(subUnit, "subUnit");
        this.shareName = shareName;
        this.icon = i;
        this.title = title;
        this.quantity = i2;
        this.isBest = z;
        this.value = value;
        this.unit = unit;
        this.subSeparator = subSeparator;
        this.subValue = subValue;
        this.subUnit = subUnit;
    }

    public static final String d(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return "";
    }

    public static final String e(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "/";
    }

    public static final String f(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return "";
    }

    public static /* synthetic */ SportSummaryBean h(SportSummaryBean sportSummaryBean, String str, int i, Function2 function2, int i2, boolean z, Function2 function22, Function2 function23, Function1 function1, String str2, Function2 function24, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sportSummaryBean.shareName;
        }
        if ((i3 & 2) != 0) {
            i = sportSummaryBean.icon;
        }
        if ((i3 & 4) != 0) {
            function2 = sportSummaryBean.title;
        }
        if ((i3 & 8) != 0) {
            i2 = sportSummaryBean.quantity;
        }
        if ((i3 & 16) != 0) {
            z = sportSummaryBean.isBest;
        }
        if ((i3 & 32) != 0) {
            function22 = sportSummaryBean.value;
        }
        if ((i3 & 64) != 0) {
            function23 = sportSummaryBean.unit;
        }
        if ((i3 & 128) != 0) {
            function1 = sportSummaryBean.subSeparator;
        }
        if ((i3 & 256) != 0) {
            str2 = sportSummaryBean.subValue;
        }
        if ((i3 & 512) != 0) {
            function24 = sportSummaryBean.subUnit;
        }
        String str3 = str2;
        Function2 function25 = function24;
        Function2 function26 = function23;
        Function1 function12 = function1;
        boolean z2 = z;
        Function2 function27 = function22;
        return sportSummaryBean.g(str, i, function2, i2, z2, function27, function26, function12, str3, function25);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportSummaryBean)) {
            return false;
        }
        SportSummaryBean sportSummaryBean = (SportSummaryBean) other;
        return Intrinsics.areEqual(this.shareName, sportSummaryBean.shareName) && this.icon == sportSummaryBean.icon && Intrinsics.areEqual(this.title, sportSummaryBean.title) && this.quantity == sportSummaryBean.quantity && this.isBest == sportSummaryBean.isBest && Intrinsics.areEqual(this.value, sportSummaryBean.value) && Intrinsics.areEqual(this.unit, sportSummaryBean.unit) && Intrinsics.areEqual(this.subSeparator, sportSummaryBean.subSeparator) && Intrinsics.areEqual(this.subValue, sportSummaryBean.subValue) && Intrinsics.areEqual(this.subUnit, sportSummaryBean.subUnit);
    }

    @NotNull
    public final SportSummaryBean g(@NotNull String shareName, int icon, @NotNull Function2<? super Context, ? super Integer, String> title, int quantity, boolean isBest, @NotNull Function2<? super Context, ? super Integer, String> value, @NotNull Function2<? super Context, ? super Integer, String> unit, @NotNull Function1<? super Context, String> subSeparator, @NotNull String subValue, @NotNull Function2<? super Context, ? super Integer, String> subUnit) {
        Intrinsics.checkNotNullParameter(shareName, "shareName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(subSeparator, "subSeparator");
        Intrinsics.checkNotNullParameter(subValue, "subValue");
        Intrinsics.checkNotNullParameter(subUnit, "subUnit");
        return new SportSummaryBean(shareName, icon, title, quantity, isBest, value, unit, subSeparator, subValue, subUnit);
    }

    public int hashCode() {
        return (((((((((((((((((this.shareName.hashCode() * 31) + Integer.hashCode(this.icon)) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Boolean.hashCode(this.isBest)) * 31) + this.value.hashCode()) * 31) + this.unit.hashCode()) * 31) + this.subSeparator.hashCode()) * 31) + this.subValue.hashCode()) * 31) + this.subUnit.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* renamed from: j, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getShareName() {
        return this.shareName;
    }

    @NotNull
    public final Function1<Context, String> l() {
        return this.subSeparator;
    }

    @NotNull
    public final Function2<Context, Integer, String> m() {
        return this.subUnit;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getSubValue() {
        return this.subValue;
    }

    @NotNull
    public final Function2<Context, Integer, String> o() {
        return this.title;
    }

    @NotNull
    public final Function2<Context, Integer, String> p() {
        return this.unit;
    }

    @NotNull
    public final Function2<Context, Integer, String> q() {
        return this.value;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsBest() {
        return this.isBest;
    }

    @NotNull
    public String toString() {
        return "SportSummaryBean(shareName=" + this.shareName + ", icon=" + this.icon + ", title=" + this.title + ", quantity=" + this.quantity + ", isBest=" + this.isBest + ", value=" + this.value + ", unit=" + this.unit + ", subSeparator=" + this.subSeparator + ", subValue=" + this.subValue + ", subUnit=" + this.subUnit + ")";
    }

    public /* synthetic */ SportSummaryBean(String str, int i, Function2 function2, int i2, boolean z, Function2 function22, Function2 function23, Function1 function1, String str2, Function2 function24, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, i, function2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, function22, (i3 & 64) != 0 ? new Function2() { // from class: com.oplus.aiunit.vision.bqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportSummaryBean.d((Context) obj, ((Integer) obj2).intValue());
            }
        } : function23, (i3 & 128) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.cqk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportSummaryBean.e((Context) obj);
            }
        } : function1, (i3 & 256) != 0 ? "" : str2, (i3 & 512) != 0 ? new Function2() { // from class: com.oplus.aiunit.vision.dqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportSummaryBean.f((Context) obj, ((Integer) obj2).intValue());
            }
        } : function24);
    }
}
