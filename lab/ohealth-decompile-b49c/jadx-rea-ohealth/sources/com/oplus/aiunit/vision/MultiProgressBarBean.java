package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b \u0010#R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b$\u0010(¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/vkc;", "", "", "progress", "", DBDataCollection.COUNT, "", "valueList", "", "showLabel", "Landroidx/compose/ui/graphics/Color;", "colorList", "weightList", "Lkotlin/Function1;", "", "labelFormatter", "<init>", "(FILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "e", "()F", "b", "I", "getCount", "c", "Ljava/util/List;", "g", "()Ljava/util/List;", "d", "f", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vkc, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class MultiProgressBarBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float progress;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int count;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> valueList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Boolean> showLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Color> colorList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<Float> weightList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Integer, String> labelFormatter;

    /* JADX WARN: Multi-variable type inference failed */
    public MultiProgressBarBean(float f, int i, @NotNull List<Integer> valueList, @NotNull List<Boolean> showLabel, @NotNull List<Color> colorList, @Nullable List<Float> list, @NotNull Function1<? super Integer, String> labelFormatter) {
        Intrinsics.checkNotNullParameter(valueList, "valueList");
        Intrinsics.checkNotNullParameter(showLabel, "showLabel");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        Intrinsics.checkNotNullParameter(labelFormatter, "labelFormatter");
        this.progress = f;
        this.count = i;
        this.valueList = valueList;
        this.showLabel = showLabel;
        this.colorList = colorList;
        this.weightList = list;
        this.labelFormatter = labelFormatter;
    }

    public static final String b(int i) {
        return String.valueOf(i);
    }

    @NotNull
    public final List<Color> c() {
        return this.colorList;
    }

    @NotNull
    public final Function1<Integer, String> d() {
        return this.labelFormatter;
    }

    /* renamed from: e, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiProgressBarBean)) {
            return false;
        }
        MultiProgressBarBean multiProgressBarBean = (MultiProgressBarBean) other;
        return Float.compare(this.progress, multiProgressBarBean.progress) == 0 && this.count == multiProgressBarBean.count && Intrinsics.areEqual(this.valueList, multiProgressBarBean.valueList) && Intrinsics.areEqual(this.showLabel, multiProgressBarBean.showLabel) && Intrinsics.areEqual(this.colorList, multiProgressBarBean.colorList) && Intrinsics.areEqual(this.weightList, multiProgressBarBean.weightList) && Intrinsics.areEqual(this.labelFormatter, multiProgressBarBean.labelFormatter);
    }

    @NotNull
    public final List<Boolean> f() {
        return this.showLabel;
    }

    @NotNull
    public final List<Integer> g() {
        return this.valueList;
    }

    @Nullable
    public final List<Float> h() {
        return this.weightList;
    }

    public int hashCode() {
        int iHashCode = ((((((((Float.hashCode(this.progress) * 31) + Integer.hashCode(this.count)) * 31) + this.valueList.hashCode()) * 31) + this.showLabel.hashCode()) * 31) + this.colorList.hashCode()) * 31;
        List<Float> list = this.weightList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.labelFormatter.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiProgressBarBean(progress=" + this.progress + ", count=" + this.count + ", valueList=" + this.valueList + ", showLabel=" + this.showLabel + ", colorList=" + this.colorList + ", weightList=" + this.weightList + ", labelFormatter=" + this.labelFormatter + ")";
    }

    public /* synthetic */ MultiProgressBarBean(float f, int i, List list, List list2, List list3, List list4, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, i, list, list2, list3, list4, (i2 & 64) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.tkc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MultiProgressBarBean.b(((Integer) obj).intValue());
            }
        } : function1);
    }
}
