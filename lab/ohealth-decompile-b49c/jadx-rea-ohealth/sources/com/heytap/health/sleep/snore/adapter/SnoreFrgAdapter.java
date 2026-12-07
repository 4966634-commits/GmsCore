package com.heytap.health.sleep.snore.adapter;

import android.annotation.SuppressLint;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.internal.view.SupportMenu;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.core.widget.charts.BloodSnoreLineChart;
import com.heytap.health.core.widget.charts.SnoreDbLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.snore.adapter.SnoreFrgAdapter;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ir0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.uw9;
import com.oplus.aiunit.vision.ykj;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public class SnoreFrgAdapter extends BaseRecyclerAdapter<ykj> {
    public final String l;
    public final uw9 m;

    public SnoreFrgAdapter(List<ykj> list, @NonNull uw9 uw9Var) {
        super(list, R$layout.health_sleep_snore_frg_item);
        this.l = "SnoreFrgAdapter";
        this.m = uw9Var;
    }

    public static /* synthetic */ String A(int i, double d) {
        return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d)) + "%";
    }

    public static /* synthetic */ void B(BloodSnoreLineChart bloodSnoreLineChart, float f) {
        if (bloodSnoreLineChart.getData() != 0) {
            bloodSnoreLineChart.setYAxisLabel(f);
        }
        bloodSnoreLineChart.notifyDataSetChanged();
        bloodSnoreLineChart.invalidate();
    }

    public static /* synthetic */ boolean z(View view, MotionEvent motionEvent) {
        return true;
    }

    public int G(float f) {
        if (f > 10.0f) {
            return (((int) (f / 10.0f)) + 1) * 10;
        }
        return 10;
    }

    public int H(float f) {
        if (f < 10.0f) {
            return 0;
        }
        return ((int) (f / 10.0f)) * 10;
    }

    public final void I(final BloodSnoreLineChart bloodSnoreLineChart, List<TimeStampedData> list) {
        bloodSnoreLineChart.setBorderCompatibility(false);
        bloodSnoreLineChart.setCircleRadius(bloodSnoreLineChart.getLineWidth());
        bloodSnoreLineChart.setXCutInterval(120.0f);
        bloodSnoreLineChart.setForceGranularity(true);
        bloodSnoreLineChart.setTouchEnabled(false);
        bloodSnoreLineChart.setAvoidLastClipping();
        bloodSnoreLineChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f), UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f)}, 0.0f));
        bloodSnoreLineChart.customOffsetsEnabled(true, true, true, true);
        bloodSnoreLineChart.setOffsets(0.0f, 6.0f, 35.0f, 6.0f);
        bloodSnoreLineChart.setCustomYMin(true);
        bloodSnoreLineChart.setHighlightPerTapEnabled(true);
        bloodSnoreLineChart.setXAxisTimeUnit(TimeUnit.SECOND);
        bloodSnoreLineChart.setLineColor(SupportMenu.CATEGORY_MASK);
        bloodSnoreLineChart.setShowYAxisStartLine(true, false);
        bloodSnoreLineChart.setOnLowestVisibleIndexChangeListener(new OnLowestVisibleIndexChangeListener() { // from class: com.oplus.aiunit.vision.fmj
            @Override // com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener
            public final void onLowestVisibleChange(float f) {
                SnoreFrgAdapter.B(bloodSnoreLineChart, f);
            }
        });
        bloodSnoreLineChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        bloodSnoreLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gmj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SnoreFrgAdapter.A(i, d);
            }
        });
        bloodSnoreLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hmj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return DateFormat.format("HH:mm", new Date((long) ((d - r0.getXMinuteOffset()) * bloodSnoreLineChart.getXAxisTimeUnit().getUnit()))).toString();
            }
        });
        bloodSnoreLineChart.setTimeXAxisMinimum(bloodSnoreLineChart.getXAxisTimeUnit().timeStampToUnitDouble(list.get(0).getTimestamp()));
        bloodSnoreLineChart.setTimeXAxisMaximum(bloodSnoreLineChart.getXAxisTimeUnit().timeStampToUnitDouble(list.get(list.size() - 1).getTimestamp()));
        bloodSnoreLineChart.setData(list);
    }

    public final void J(final SnoreDbLineChart snoreDbLineChart, List<TimeStampedData> list, float f, float f2) {
        float fG = G(f);
        f2b.c("SnoreFrgAdapter", "maxSnoreDB: " + f + "/minSnoreDB:" + f2 + "/maxDB:" + fG + "/minDB:" + H(f2));
        snoreDbLineChart.setXAxisTimeUnit(TimeUnit.MSEL);
        snoreDbLineChart.setSelected(false);
        snoreDbLineChart.setTouchEnabled(false);
        snoreDbLineChart.setXCutInterval(120.0f);
        snoreDbLineChart.getXAxis().setYOffset(0.0f);
        snoreDbLineChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(snoreDbLineChart.getContext(), 3.33f), UIUtil.dip(snoreDbLineChart.getContext(), 3.33f)}, 0.0f));
        snoreDbLineChart.customOffsetsEnabled(true, true, true, false);
        snoreDbLineChart.setOffsets(0.0f, 6.0f, 35.0f, 0.0f);
        snoreDbLineChart.setHighlightPerTapEnabled(true);
        snoreDbLineChart.setShowYAxisStartLine(true);
        snoreDbLineChart.setYAxisMinimum(0.0f);
        snoreDbLineChart.setYAxisMaximum(fG);
        snoreDbLineChart.getAxisRight().setLabelCount(3, true);
        snoreDbLineChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        snoreDbLineChart.setCandleWidth(4.0f);
        snoreDbLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.imj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d));
            }
        });
        snoreDbLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.jmj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return DateFormat.format("mm:ss", new Date((long) ((d - r0.getXMinuteOffset()) * snoreDbLineChart.getXAxisTimeUnit().getUnit()))).toString();
            }
        });
        snoreDbLineChart.setTimeXAxisMinimum(snoreDbLineChart.getXAxisTimeUnit().timeStampToUnitDouble(list.get(0).getTimestamp()));
        snoreDbLineChart.setTimeXAxisMaximum(snoreDbLineChart.getXAxisTimeUnit().timeStampToUnitDouble(list.get(list.size() - 1).getTimestamp()));
        snoreDbLineChart.setData(list, null, null, new ArrayList());
    }

    public final /* synthetic */ void K(ir0 ir0Var, int i, View view) {
        if (this.m != null) {
            if (ir0Var.n()) {
                this.m.a(ir0Var);
            } else {
                this.m.c(i, ir0Var);
            }
        }
    }

    public final /* synthetic */ void L(ykj ykjVar, View view) {
        uw9 uw9Var = this.m;
        if (uw9Var != null) {
            uw9Var.b(ykjVar.a());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull BaseViewHolder baseViewHolder, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(baseViewHolder, i, list);
            return;
        }
        ykj ykjVar = (ykj) this.i.get(i);
        SeekBar seekBar = (SeekBar) baseViewHolder.getView(R$id.health_snore_part_audio_progress_sb);
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            if ("progress".equals(String.valueOf(it.next()))) {
                seekBar.setProgress(ykjVar.a().k());
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    @SuppressLint({"ClickableViewAccessibility"})
    public void t(BaseViewHolder baseViewHolder, final int i) {
        final ykj ykjVar = (ykj) this.i.get(i);
        List<TimeStampedData> listN = ykjVar.n();
        List<TimeStampedData> listK = ykjVar.k();
        BloodSnoreLineChart bloodSnoreLineChart = (BloodSnoreLineChart) baseViewHolder.getView(R$id.blood_ox_line_chart);
        SnoreDbLineChart snoreDbLineChart = (SnoreDbLineChart) baseViewHolder.getView(R$id.snore_db_line_chart);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_start_time);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_end_time);
        if (ykjVar.j() == 3) {
            baseViewHolder.G(R$id.health_snore_part_name_tv, String.format(jf8.a().getString(R$string.health_sleep_snore_part_mode_1), (i + 1) + ""));
        } else {
            baseViewHolder.G(R$id.health_snore_part_name_tv, String.format(jf8.a().getString(R$string.health_sleep_snore_part_mode_2), (i + 1) + ""));
        }
        if (bwa.a(listN)) {
            baseViewHolder.getView(R$id.health_snore_part_odi_value_tv).setVisibility(8);
            baseViewHolder.getView(R$id.health_snore_part_odi_value_unit_tv).setVisibility(8);
            baseViewHolder.getView(R$id.spo2_tv).setVisibility(8);
            bloodSnoreLineChart.setVisibility(8);
        } else {
            int i2 = R$id.health_snore_part_odi_value_tv;
            baseViewHolder.G(i2, ykjVar.b() + "%");
            baseViewHolder.getView(i2).setVisibility(0);
            baseViewHolder.getView(R$id.health_snore_part_odi_value_unit_tv).setVisibility(0);
            baseViewHolder.getView(R$id.spo2_tv).setVisibility(0);
            bloodSnoreLineChart.setVisibility(0);
            I(bloodSnoreLineChart, listN);
            textView.setText(op9.d(listN.get(0).getTimestamp(), "HH:mm:ss"));
            textView2.setText(op9.d(listN.get(listN.size() - 1).getTimestamp(), "HH:mm:ss"));
        }
        if (bwa.a(listK)) {
            baseViewHolder.getView(R$id.health_snore_part_db_value_tv).setVisibility(8);
            baseViewHolder.getView(R$id.health_snore_part_db_value_unit_tv).setVisibility(8);
            baseViewHolder.getView(R$id.snore).setVisibility(8);
            snoreDbLineChart.setVisibility(8);
        } else {
            int i3 = R$id.health_snore_part_db_value_tv;
            baseViewHolder.G(i3, String.valueOf(ykjVar.h()));
            baseViewHolder.getView(i3).setVisibility(0);
            baseViewHolder.getView(R$id.health_snore_part_db_value_unit_tv).setVisibility(0);
            baseViewHolder.getView(R$id.snore).setVisibility(0);
            snoreDbLineChart.setVisibility(0);
            J(snoreDbLineChart, listK, ykjVar.h(), ykjVar.i());
            textView.setText(op9.d(listK.get(0).getTimestamp(), "HH:mm:ss"));
            textView2.setText(op9.d(listK.get(listK.size() - 1).getTimestamp(), "HH:mm:ss"));
        }
        if (bwa.a(listN) && bwa.a(listK)) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView2.setVisibility(0);
        }
        final ir0 ir0VarA = ykjVar.a();
        ((ConstraintLayout) baseViewHolder.getView(R$id.health_snore_part_audio_player_cl)).setVisibility(8);
        if (ir0VarA != null) {
            ((TextView) baseViewHolder.getView(R$id.health_snore_part_audio_duration_tv)).setText(op9.d(ir0VarA.e() * 1000, "mm:ss"));
            baseViewHolder.G(R$id.health_snore_part_audio_start_tv, "0:00");
            baseViewHolder.G(R$id.health_snore_part_audio_end_tv, op9.d(ir0VarA.e() * 1000, "mm:ss"));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.health_snore_part_audio_play_cb);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cmj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.K(ir0VarA, i, view);
                }
            });
            if (ir0VarA.n()) {
                imageView.setImageResource(R$drawable.health_sleep_snore_audio_pause);
            } else {
                imageView.setImageResource(R$drawable.health_sleep_snore_audio_play);
            }
            SeekBar seekBar = (SeekBar) baseViewHolder.getView(R$id.health_snore_part_audio_progress_sb);
            seekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.dmj
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SnoreFrgAdapter.z(view, motionEvent);
                }
            });
            seekBar.setMax(100);
            seekBar.setProgress(ir0VarA.k());
            ((ImageView) baseViewHolder.getView(R$id.health_snore_part_audio_delete_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.emj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.L(ykjVar, view);
                }
            });
        }
    }
}
