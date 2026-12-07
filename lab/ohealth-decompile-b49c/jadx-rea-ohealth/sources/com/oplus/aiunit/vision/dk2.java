package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.Group;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.healthbase.view.HealthProgressBarView;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0001\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010'R\u0018\u0010-\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0018\u0010/\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u00101\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010'R\u0018\u00103\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010'R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/dk2;", "Lcom/oplus/aiunit/vision/ss8;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "statData", "r", "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)V", "", "goodPercent", "lightPercent", "heavyPercent", CmcdData.STREAMING_FORMAT_SS, "(FFF)V", "", "Lcom/oplus/aiunit/vision/b1f;", "progressSegments", "colorRes", TtmlNode.START, Name.LENGTH, "q", "(Ljava/util/List;IFF)V", TtmlNode.TAG_P, "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "csData", "Lcom/heytap/health/healthbase/view/HealthProgressBarView;", "Lcom/heytap/health/healthbase/view/HealthProgressBarView;", "progressBar", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvGood", "tvLight", "t", "tvSevere", "u", "tvGoodTime", "v", "tvLightTime", "w", "tvSevereTime", "x", "tvNoData", "Landroidx/constraintlayout/widget/Group;", "y", "Landroidx/constraintlayout/widget/Group;", "groupContent", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class dk2 extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public CSStatData csData;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public HealthProgressBarView progressBar;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvGood;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvLight;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvSevere;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvGoodTime;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvLightTime;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvSevereTime;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoData;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Group groupContent;

    public dk2() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.csData = new CSStatData(x45.b(localDateNow), 0L, 0, 0L, 0L, 0, 0, 0, 254, null);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_weight_bearing_ratio_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.progressBar = (HealthProgressBarView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.progress_bar);
        this.tvGood = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_good_value);
        this.tvLight = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_light_value);
        this.tvSevere = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_severe_value);
        this.tvGoodTime = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_good_time);
        this.tvLightTime = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_light_time);
        this.tvSevereTime = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_severe_time);
        this.tvNoData = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_no_date);
        this.groupContent = (Group) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.group_content);
    }

    public final void q(List<b1f> progressSegments, @ColorRes int colorRes, float start, float length) {
        float f = start + length;
        if (start == f) {
            return;
        }
        progressSegments.add(new b1f(start, f, xt7.b(colorRes), "", ""));
    }

    public final void r(@NotNull CSStatData statData) {
        Intrinsics.checkNotNullParameter(statData, "statData");
        this.csData = statData;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(statData.getGoodSeconds() + this.csData.getMildSeconds() + this.csData.getHeavySeconds(), 1);
        float f = 100;
        float goodSeconds = (this.csData.getGoodSeconds() / fCoerceAtLeast) * f;
        float mildSeconds = (this.csData.getMildSeconds() / fCoerceAtLeast) * f;
        float heavySeconds = (this.csData.getHeavySeconds() / fCoerceAtLeast) * f;
        TextView textView = this.tvGood;
        if (textView != null) {
            textView.setText(ej2.h().format(Float.valueOf(goodSeconds)) + "%");
        }
        TextView textView2 = this.tvLight;
        if (textView2 != null) {
            textView2.setText(ej2.h().format(Float.valueOf(mildSeconds)) + "%");
        }
        TextView textView3 = this.tvSevere;
        if (textView3 != null) {
            textView3.setText(ej2.h().format(Float.valueOf(heavySeconds)) + "%");
        }
        TextView textView4 = this.tvGoodTime;
        if (textView4 != null) {
            textView4.setText(ej2.e(this.csData.getGoodSeconds()));
        }
        TextView textView5 = this.tvLightTime;
        if (textView5 != null) {
            textView5.setText(ej2.e(this.csData.getMildSeconds()));
        }
        TextView textView6 = this.tvSevereTime;
        if (textView6 != null) {
            textView6.setText(ej2.e(this.csData.getHeavySeconds()));
        }
        s(goodSeconds, mildSeconds, heavySeconds);
    }

    public final void s(float goodPercent, float lightPercent, float heavyPercent) {
        ArrayList arrayList = new ArrayList();
        q(arrayList, com.heytap.health.cervical_vertebra.R$color.health_cs_weight_good, 0.0f, goodPercent);
        q(arrayList, com.heytap.health.cervical_vertebra.R$color.health_cs_weight_light, goodPercent, lightPercent);
        q(arrayList, com.heytap.health.cervical_vertebra.R$color.health_cs_weight_severe, goodPercent + lightPercent, heavyPercent);
        HealthProgressBarView healthProgressBarView = this.progressBar;
        if (healthProgressBarView != null) {
            healthProgressBarView.setData(arrayList);
        }
        if (goodPercent == 0.0f && lightPercent == 0.0f && heavyPercent == 0.0f) {
            Group group = this.groupContent;
            if (group != null) {
                group.setVisibility(8);
            }
            TextView textView = this.tvNoData;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        Group group2 = this.groupContent;
        if (group2 != null) {
            group2.setVisibility(0);
        }
        TextView textView2 = this.tvNoData;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }
}
