package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.SnoreRoundChart;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.snore.SnoreHistoryActivity;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0018\u00109\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00101R\u0018\u0010:\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00101R\u0018\u0010<\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010@R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010LR\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010Q¨\u0006S"}, d2 = {"Lcom/oplus/aiunit/vision/idj;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", "w", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/zqj;", "snoreWeekBean", "averageLevel", "", "borderStartTime", "borderEndTime", "curDayStartTime", "curDayEndTime", "", "canJump", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/zqj;IJJJJZ)V", Name.LENGTH, "u", "(I)I", "firstRandomIndex", "v", "(II)I", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "q", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rlSnoreRisk", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "tvSnoreValue", "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", "snoreRoundChart", "t", "tvSnoreRiskDesc1", "tvSnoreRiskDesc2", "tvSnoreRiskDesc3", "Landroid/view/View;", "ivArrow", "", "", "x", "[Ljava/lang/String;", "snoreLevelNormalStrArray", "y", "snoreLevelLowStrArray", "z", "snoreLevelMediumStrArray", "snoreLevelHighStrArray", "B", "Lcom/oplus/aiunit/vision/zqj;", "C", "I", "D", "J", ExifInterface.LONGITUDE_EAST, UserInfo.SEX_FEMALE, "G", "H", "Z", "isSupportSnore", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepSnoreRiskCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepSnoreRiskCard.kt\ncom/heytap/health/sleep/week/card/SleepSnoreRiskCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,284:1\n256#2,2:285\n256#2,2:287\n*S KotlinDebug\n*F\n+ 1 SleepSnoreRiskCard.kt\ncom/heytap/health/sleep/week/card/SleepSnoreRiskCard\n*L\n173#1:285,2\n176#1:287,2\n*E\n"})
/* loaded from: classes11.dex */
public final class idj extends ss8 {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelHighStrArray;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public zqj snoreWeekBean;

    /* renamed from: C, reason: from kotlin metadata */
    public int averageLevel;

    /* renamed from: D, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: E, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: F, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: G, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean canJump;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isSupportSnore;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rlSnoreRisk;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreValue;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public SnoreRoundChart snoreRoundChart;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc1;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc2;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc3;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public View ivArrow;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelNormalStrArray;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelLowStrArray;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelMediumStrArray;

    public idj(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    public static final void B(idj idjVar, long j, long j2, long j3, long j4, View view) {
        SnoreHistoryActivity.INSTANCE.c(idjVar.n(), j, j2, j3, j4, 1);
    }

    private final void w() {
        final SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
        if (snoreRoundChart != null) {
            TimeUnit timeUnit = TimeUnit.DAY;
            snoreRoundChart.setXAxisTimeUnit(timeUnit);
            snoreRoundChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gdj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return idj.x(snoreRoundChart, i, d);
                }
            });
            snoreRoundChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hdj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return idj.y(snoreRoundChart, i, d);
                }
            });
            snoreRoundChart.setMarker(null);
            snoreRoundChart.setXAxisTimeUnit(timeUnit);
            snoreRoundChart.setXAxisLabelCount(7);
            snoreRoundChart.getXAxis().setGranularity(1.0f);
            snoreRoundChart.getXAxis().setGranularityEnabled(true);
            snoreRoundChart.setForceGranularity(true);
            snoreRoundChart.setShowYAxisStartLine(false);
            snoreRoundChart.getAxisRight().setYOffset(20.0f);
            snoreRoundChart.setVisibleXOffset(1.0f);
            snoreRoundChart.setOnTouchListener((ChartTouchListener) null);
            snoreRoundChart.setUseDefaultLabelPosition(true);
            snoreRoundChart.customOffsetsEnabled(true, false, true, false);
            snoreRoundChart.setOffsets(16.0f, 0.0f, 50.0f, 0.0f);
        }
    }

    public static final String x(SnoreRoundChart snoreRoundChart, int i, double d) {
        long unit = (long) (d * snoreRoundChart.getXAxisTimeUnit().getUnit());
        if (i == 0) {
            return op9.d(unit, "MMMd").toString();
        }
        String string = op9.b(unit, System.currentTimeMillis()) ? snoreRoundChart.getContext().getString(com.heytap.health.base.R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String y(SnoreRoundChart snoreRoundChart, int i, double d) {
        return i != 1 ? i != 2 ? i != 3 ? snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_normal) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_hight) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_medium) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_low);
    }

    public static final void z(Context context, idj idjVar, View view) {
        SnoreHistoryActivity.INSTANCE.c(context, idjVar.borderStartTime, idjVar.borderEndTime, idjVar.curDayStartTime, idjVar.curDayEndTime, 1);
    }

    @SuppressLint({"SetTextI18n"})
    public final void A(@NotNull zqj snoreWeekBean, int averageLevel, final long borderStartTime, final long borderEndTime, final long curDayStartTime, final long curDayEndTime, boolean canJump) {
        Intrinsics.checkNotNullParameter(snoreWeekBean, "snoreWeekBean");
        this.snoreWeekBean = snoreWeekBean;
        this.averageLevel = averageLevel;
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        this.curDayStartTime = curDayStartTime;
        this.curDayEndTime = curDayEndTime;
        this.canJump = canJump;
        if (this.rlSnoreRisk == null) {
            return;
        }
        l(!snoreWeekBean.getIsEmpty() || this.isSupportSnore);
        if (canJump) {
            ConstraintLayout constraintLayout = this.rlSnoreRisk;
            if (constraintLayout != null) {
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fdj
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        idj.B(this.i, borderStartTime, borderEndTime, curDayStartTime, curDayEndTime, view);
                    }
                });
            }
            View view = this.ivArrow;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            ConstraintLayout constraintLayout2 = this.rlSnoreRisk;
            if (constraintLayout2 != null) {
                constraintLayout2.setOnClickListener(null);
            }
            View view2 = this.ivArrow;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        List<SnoreLevelData> listA = snoreWeekBean.a();
        if (snoreWeekBean.getIsEmpty()) {
            TextView textView = this.tvSnoreValue;
            if (textView != null) {
                textView.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_no_assessment));
            }
            TextView textView2 = this.tvSnoreRiskDesc1;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.tvSnoreRiskDesc2;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.tvSnoreRiskDesc3;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
            if (snoreRoundChart != null) {
                snoreRoundChart.setVisibility(8);
                return;
            }
            return;
        }
        SnoreRoundChart snoreRoundChart2 = this.snoreRoundChart;
        if (snoreRoundChart2 != null) {
            snoreRoundChart2.setVisibility(0);
            snoreRoundChart2.setXAxisMinimum(snoreRoundChart2.getXAxisTimeUnit().timeStampToUnitDouble(listA.get(0).getTimestamp()));
            snoreRoundChart2.setXAxisMaximum(snoreRoundChart2.getXAxisTimeUnit().timeStampToUnitDouble(listA.get(listA.size() - 1).getTimestamp()));
            snoreRoundChart2.setCircleRadius(13.0f);
            snoreRoundChart2.setVisibleXRange(6.0f, 6.0f);
            snoreRoundChart2.setGridLinePos(new float[]{UIUtil.dip(snoreRoundChart2.getContext(), 16.0f), oth.e(snoreRoundChart2.getContext()) - UIUtil.dip(snoreRoundChart2.getContext(), 82.0f)});
            BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
            snoreRoundChart2.setGridLineEndPos(linePosition, 16.0f);
            snoreRoundChart2.setGridLineStartPos(linePosition, 16.0f);
            snoreRoundChart2.setSnoreData(listA);
        }
        if (averageLevel == 0) {
            TextView textView5 = this.tvSnoreValue;
            if (textView5 != null) {
                textView5.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_normal));
            }
            TextView textView6 = this.tvSnoreRiskDesc1;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            TextView textView7 = this.tvSnoreRiskDesc2;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.tvSnoreRiskDesc3;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            TextView textView9 = this.tvSnoreRiskDesc1;
            if (textView9 != null) {
                String[] strArr = this.snoreLevelNormalStrArray;
                textView9.setText(strArr != null ? strArr[u(strArr.length)] : null);
                return;
            }
            return;
        }
        if (averageLevel == 1) {
            TextView textView10 = this.tvSnoreValue;
            if (textView10 != null) {
                textView10.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_low_isk));
            }
            TextView textView11 = this.tvSnoreRiskDesc1;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            TextView textView12 = this.tvSnoreRiskDesc2;
            if (textView12 != null) {
                textView12.setVisibility(0);
            }
            TextView textView13 = this.tvSnoreRiskDesc3;
            if (textView13 != null) {
                textView13.setVisibility(0);
            }
            TextView textView14 = this.tvSnoreRiskDesc1;
            if (textView14 != null) {
                textView14.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_low_title));
            }
            String[] strArr2 = this.snoreLevelLowStrArray;
            if (strArr2 != null) {
                int iU = u(strArr2.length);
                int iV = v(strArr2.length, iU);
                TextView textView15 = this.tvSnoreRiskDesc2;
                if (textView15 != null) {
                    textView15.setText("·" + strArr2[iU]);
                }
                TextView textView16 = this.tvSnoreRiskDesc3;
                if (textView16 != null) {
                    textView16.setText("·" + strArr2[iV]);
                    return;
                }
                return;
            }
            return;
        }
        if (averageLevel == 2) {
            TextView textView17 = this.tvSnoreValue;
            if (textView17 != null) {
                textView17.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_medium_misk));
            }
            TextView textView18 = this.tvSnoreRiskDesc1;
            if (textView18 != null) {
                textView18.setVisibility(0);
            }
            TextView textView19 = this.tvSnoreRiskDesc2;
            if (textView19 != null) {
                textView19.setVisibility(0);
            }
            TextView textView20 = this.tvSnoreRiskDesc3;
            if (textView20 != null) {
                textView20.setVisibility(0);
            }
            TextView textView21 = this.tvSnoreRiskDesc1;
            if (textView21 != null) {
                textView21.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_medium_title));
            }
            String[] strArr3 = this.snoreLevelMediumStrArray;
            if (strArr3 != null) {
                int iU2 = u(strArr3.length);
                int iV2 = v(strArr3.length, iU2);
                TextView textView22 = this.tvSnoreRiskDesc2;
                if (textView22 != null) {
                    textView22.setText("·" + strArr3[iU2]);
                }
                TextView textView23 = this.tvSnoreRiskDesc3;
                if (textView23 != null) {
                    textView23.setText("·" + strArr3[iV2]);
                    return;
                }
                return;
            }
            return;
        }
        if (averageLevel != 3) {
            TextView textView24 = this.tvSnoreValue;
            if (textView24 != null) {
                textView24.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_no_assessment));
            }
            TextView textView25 = this.tvSnoreRiskDesc1;
            if (textView25 != null) {
                textView25.setVisibility(8);
            }
            TextView textView26 = this.tvSnoreRiskDesc2;
            if (textView26 != null) {
                textView26.setVisibility(8);
            }
            TextView textView27 = this.tvSnoreRiskDesc3;
            if (textView27 != null) {
                textView27.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView28 = this.tvSnoreValue;
        if (textView28 != null) {
            textView28.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_high_misk));
        }
        TextView textView29 = this.tvSnoreRiskDesc1;
        if (textView29 != null) {
            textView29.setVisibility(0);
        }
        TextView textView30 = this.tvSnoreRiskDesc2;
        if (textView30 != null) {
            textView30.setVisibility(0);
        }
        TextView textView31 = this.tvSnoreRiskDesc3;
        if (textView31 != null) {
            textView31.setVisibility(0);
        }
        TextView textView32 = this.tvSnoreRiskDesc1;
        if (textView32 != null) {
            textView32.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_high_title));
        }
        String[] strArr4 = this.snoreLevelHighStrArray;
        if (strArr4 != null) {
            int iU3 = u(strArr4.length);
            int iV3 = v(strArr4.length, iU3);
            TextView textView33 = this.tvSnoreRiskDesc2;
            if (textView33 != null) {
                textView33.setText("·" + strArr4[iU3]);
            }
            TextView textView34 = this.tvSnoreRiskDesc3;
            if (textView34 != null) {
                textView34.setText("·" + strArr4[iV3]);
            }
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.sleep.R$layout.health_sleep_history_view_snore_risk_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull final Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, com.heytap.health.sleep.R$id.rl_snore_risk);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rlSnoreRisk = (ConstraintLayout) viewA;
        View viewA2 = a(cardView, com.heytap.health.sleep.R$id.tv_snore_value);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreValue = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.sleep.R$id.snore_round_chart);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.SnoreRoundChart");
        this.snoreRoundChart = (SnoreRoundChart) viewA3;
        View viewA4 = a(cardView, com.heytap.health.sleep.R$id.tv_snore_risk_desc1);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreRiskDesc1 = (TextView) viewA4;
        View viewA5 = a(cardView, com.heytap.health.sleep.R$id.tv_snore_risk_desc2);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreRiskDesc2 = (TextView) viewA5;
        View viewA6 = a(cardView, com.heytap.health.sleep.R$id.tv_snore_risk_desc3);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreRiskDesc3 = (TextView) viewA6;
        View viewA7 = a(cardView, com.heytap.health.sleep.R$id.iv_go);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.view.View");
        this.ivArrow = viewA7;
        this.snoreLevelNormalStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_normal_desc);
        this.snoreLevelLowStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_low_desc);
        this.snoreLevelMediumStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_medium_desc);
        this.snoreLevelHighStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_high_desc);
        w();
        ConstraintLayout constraintLayout = this.rlSnoreRisk;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.edj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    idj.z(context, this, view);
                }
            });
        }
        this.isSupportSnore = new p76().o(DevicesAbilityEnum.SNORE);
        zqj zqjVar = this.snoreWeekBean;
        if (zqjVar != null) {
            A(zqjVar, this.averageLevel, this.borderStartTime, this.borderEndTime, this.curDayStartTime, this.curDayEndTime, this.canJump);
        }
    }

    public final int u(int length) {
        return (int) (Math.random() * length);
    }

    public final int v(int length, int firstRandomIndex) {
        int iRandom = (int) (Math.random() * length);
        return iRandom == firstRandomIndex ? v(length, firstRandomIndex) : iRandom;
    }
}
