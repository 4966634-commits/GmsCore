package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.healthbase.view.HealthProgressBarView;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/oj1;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/oplus/aiunit/vision/oj1$a;", "data", "<init>", "(Lcom/oplus/aiunit/vision/oj1$a;)V", "", "Lcom/oplus/aiunit/vision/b1f;", "progressSegments", "", "color", "", TtmlNode.START, Name.LENGTH, "", "n", "(Ljava/util/List;IFF)V", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "Lcom/oplus/aiunit/vision/oj1$b;", "dataItem", "dotBgRes", TtmlNode.TAG_P, "(Landroid/view/View;Lcom/oplus/aiunit/vision/oj1$b;I)V", "", "values1", "Lcom/heytap/health/healthbase/view/HealthProgressBarView;", "progressBar1", "o", "(Ljava/util/List;Lcom/heytap/health/healthbase/view/HealthProgressBarView;)V", "Lcom/oplus/aiunit/vision/oj1$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBattingDistributionCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BattingDistributionCard.kt\ncom/heytap/sports/stat/badminton/BattingDistributionCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1869#2,2:128\n*S KotlinDebug\n*F\n+ 1 BattingDistributionCard.kt\ncom/heytap/sports/stat/badminton/BattingDistributionCard\n*L\n89#1:128,2\n*E\n"})
/* loaded from: classes7.dex */
public final class oj1 extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Data data;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/oj1$a;", "", "", "swingTimes", "", "Lcom/oplus/aiunit/vision/oj1$b;", "values1", "values2", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "(I)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "c", "f", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.oj1$a, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int swingTimes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public List<DataItem> values1;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public List<DataItem> values2;

        public Data() {
            this(0, null, null, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getSwingTimes() {
            return this.swingTimes;
        }

        @NotNull
        public final List<DataItem> b() {
            return this.values1;
        }

        @NotNull
        public final List<DataItem> c() {
            return this.values2;
        }

        public final void d(int i) {
            this.swingTimes = i;
        }

        public final void e(@NotNull List<DataItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.values1 = list;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return this.swingTimes == data.swingTimes && Intrinsics.areEqual(this.values1, data.values1) && Intrinsics.areEqual(this.values2, data.values2);
        }

        public final void f(@NotNull List<DataItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.values2 = list;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.swingTimes) * 31) + this.values1.hashCode()) * 31) + this.values2.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(swingTimes=" + this.swingTimes + ", values1=" + this.values1 + ", values2=" + this.values2 + ")";
        }

        public Data(int i, @NotNull List<DataItem> values1, @NotNull List<DataItem> values2) {
            Intrinsics.checkNotNullParameter(values1, "values1");
            Intrinsics.checkNotNullParameter(values2, "values2");
            this.swingTimes = i;
            this.values1 = values1;
            this.values2 = values2;
        }

        public /* synthetic */ Data(int i, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? CollectionsKt.listOf((Object[]) new DataItem[]{new DataItem(com.heytap.sports.R$string.sports_badminton_zs, 0, 0.0f, 0, 8, null), new DataItem(com.heytap.sports.R$string.sports_badminton_fs, 0, 0.0f, 0, 8, null)}) : list, (i2 & 4) != 0 ? CollectionsKt.listOf((Object[]) new DataItem[]{new DataItem(com.heytap.sports.R$string.sports_badminton_ssq, 0, 0.0f, 0, 8, null), new DataItem(com.heytap.sports.R$string.sports_badminton_xsq, 0, 0.0f, 0, 8, null), new DataItem(com.heytap.sports.R$string.sports_index_statistics_other, 0, 0.0f, 0, 8, null)}) : list2);
        }
    }

    public oj1(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    private final void n(List<b1f> progressSegments, @ColorInt int color, float start, float length) {
        float f = start + length;
        if (start == f) {
            return;
        }
        progressSegments.add(new b1f(start, f, color, "", ""));
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_badminton_card_batting_distribution;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        View viewA = a(cardView, com.heytap.sports.R$id.layout_percent);
        View viewA2 = a(cardView, com.heytap.sports.R$id.tv_times);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1d%2s", Arrays.copyOf(new Object[]{Integer.valueOf(this.data.getSwingTimes()), context.getString(com.heytap.sports.R$string.sports_swing_num_unit)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) viewA2).setText(str);
        if (this.data.getSwingTimes() == 0) {
            viewA.setVisibility(8);
            return;
        }
        viewA.setVisibility(0);
        View viewA3 = a(cardView, com.heytap.sports.R$id.progress_bar_1);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthProgressBarView");
        HealthProgressBarView healthProgressBarView = (HealthProgressBarView) viewA3;
        View viewA4 = a(cardView, com.heytap.sports.R$id.item_value_1);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.view.View");
        View viewA5 = a(cardView, com.heytap.sports.R$id.item_value_2);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.view.View");
        List<DataItem> listB = this.data.b();
        if (listB.size() == 2) {
            listB.get(0).e(Color.parseColor("#29CD68"));
            listB.get(1).e(Color.parseColor("#86D81E"));
            o(listB, healthProgressBarView);
            p(viewA4, listB.get(0), com.heytap.sports.R$drawable.sport_badminton_bg_dot_fore_hand);
            p(viewA5, listB.get(1), com.heytap.sports.R$drawable.sport_badminton_bg_dot_back_hand);
        }
        View viewA6 = a(cardView, com.heytap.sports.R$id.progress_bar_2);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthProgressBarView");
        HealthProgressBarView healthProgressBarView2 = (HealthProgressBarView) viewA6;
        View viewA7 = a(cardView, com.heytap.sports.R$id.item_value_3);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.view.View");
        View viewA8 = a(cardView, com.heytap.sports.R$id.item_value_4);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.view.View");
        View viewA9 = a(cardView, com.heytap.sports.R$id.item_value_5);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.view.View");
        List<DataItem> listC = this.data.c();
        if (listC.size() == 3) {
            listC.get(0).e(Color.parseColor("#29CD68"));
            listC.get(1).e(Color.parseColor("#86D81E"));
            listC.get(2).e(Color.parseColor("#B0B5BF"));
            o(listC, healthProgressBarView2);
            p(viewA7, listC.get(0), com.heytap.sports.R$drawable.sport_badminton_bg_dot_fore_hand);
            p(viewA8, listC.get(1), com.heytap.sports.R$drawable.sport_badminton_bg_dot_back_hand);
            p(viewA9, listC.get(2), com.heytap.sports.R$drawable.sport_badminton_bg_dot_other);
        }
    }

    public final void o(List<DataItem> values1, HealthProgressBarView progressBar1) {
        ArrayList arrayList = new ArrayList();
        float percent = 0.0f;
        for (DataItem dataItem : values1) {
            float f = 100;
            n(arrayList, dataItem.getColor(), percent, dataItem.getPercent() * f);
            percent += dataItem.getPercent() * f;
        }
        progressBar1.setData(arrayList);
    }

    public final void p(View itemView, DataItem dataItem, @DrawableRes int dotBgRes) {
        View viewA = a(itemView, com.heytap.sports.R$id.tv_title);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        View viewA2 = a(itemView, com.heytap.sports.R$id.tv_times);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        View viewA3 = a(itemView, com.heytap.sports.R$id.tv_percent);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        View viewA4 = a(itemView, com.heytap.sports.R$id.v_dot);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.view.View");
        ((TextView) viewA).setText(dataItem.getValueTitle());
        ((TextView) viewA2).setText(String.valueOf(dataItem.getTimes()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1s", Arrays.copyOf(new Object[]{NumberFormat.getPercentInstance().format(Float.valueOf(dataItem.getPercent()))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) viewA3).setText(str);
        viewA4.setBackgroundResource(dotBgRes);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/oj1$b;", "", "", "valueTitle", "times", "", "percent", "color", "<init>", "(IIFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "c", UserInfo.SEX_FEMALE, "()F", "e", "(I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.oj1$b, reason: from toString */
    public static final /* data */ class DataItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int valueTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int times;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float percent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int color;

        public DataItem(@StringRes int i, int i2, float f, int i3) {
            this.valueTitle = i;
            this.times = i2;
            this.percent = f;
            this.color = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* renamed from: b, reason: from getter */
        public final float getPercent() {
            return this.percent;
        }

        /* renamed from: c, reason: from getter */
        public final int getTimes() {
            return this.times;
        }

        /* renamed from: d, reason: from getter */
        public final int getValueTitle() {
            return this.valueTitle;
        }

        public final void e(int i) {
            this.color = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataItem)) {
                return false;
            }
            DataItem dataItem = (DataItem) other;
            return this.valueTitle == dataItem.valueTitle && this.times == dataItem.times && Float.compare(this.percent, dataItem.percent) == 0 && this.color == dataItem.color;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.valueTitle) * 31) + Integer.hashCode(this.times)) * 31) + Float.hashCode(this.percent)) * 31) + Integer.hashCode(this.color);
        }

        @NotNull
        public String toString() {
            return "DataItem(valueTitle=" + this.valueTitle + ", times=" + this.times + ", percent=" + this.percent + ", color=" + this.color + ")";
        }

        public /* synthetic */ DataItem(int i, int i2, float f, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, f, (i4 & 8) != 0 ? Color.parseColor("#B0B5BF") : i3);
        }
    }
}
