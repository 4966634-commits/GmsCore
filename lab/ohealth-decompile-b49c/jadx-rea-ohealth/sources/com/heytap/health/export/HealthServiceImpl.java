package com.heytap.health.export;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.core.widget.charts.EcgLineChart;
import com.heytap.health.export.HealthServiceImpl;
import com.heytap.health.health.HealthService;
import com.heytap.health.healthecg.util.ECGDataHelper;
import com.heytap.health.heartrate.ui.HeartRateHistoryActivity;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.gr9;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;

@Route(path = "/health/HealthService")
/* loaded from: classes10.dex */
public class HealthServiceImpl implements HealthService {
    public gr9 i;

    public static /* synthetic */ void R(EcgLineChart ecgLineChart, NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            ecgLineChart.setXAxisMinimum(1.0f);
            ecgLineChart.setXAxisMaximum(3.5f);
        } else {
            ecgLineChart.setXAxisMinimum(1.0f);
            ecgLineChart.setXAxisMaximum(6.0f);
        }
    }

    @Override // com.heytap.health.health.HealthService
    public ArrayList<Entry> A1(ECGRecord eCGRecord) {
        return ECGDataHelper.a(eCGRecord);
    }

    @Override // com.heytap.health.health.HealthService
    public void C0(Context context, long j) {
        HeartRateHistoryActivity.Ca(context, j);
    }

    @Override // com.heytap.health.health.HealthService
    public LiveData<String> R1(@NonNull FragmentActivity fragmentActivity, long j) {
        return new OLiveData();
    }

    @Override // com.heytap.health.health.HealthService
    public void Y1(final EcgLineChart ecgLineChart, int i) {
        ecgLineChart.IsNeedOffsets(false);
        ecgLineChart.getXAxis().setDrawLabels(false);
        a.m(ecgLineChart.getContext()).p().observe((AppCompatActivity) ecgLineChart.getContext(), new Observer() { // from class: com.oplus.aiunit.vision.tz8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthServiceImpl.R(ecgLineChart, (NearUIConfig.Status) obj);
            }
        });
        ecgLineChart.setYAxisMinimum(-0.5f);
        ecgLineChart.setYAxisMaximum(0.5f);
        ecgLineChart.setDragEnabled(false);
        if (ml0.o(ecgLineChart.getContext())) {
            ecgLineChart.setGridLineColor(ecgLineChart.getContext().getColor(R$color.lib_core_charts_ecg_grid_line_night));
            Context context = ecgLineChart.getContext();
            int i2 = R$color.lib_core_charts_ecg_axis_middle_line_night;
            ecgLineChart.setAxisLineColor(context.getColor(i2));
            ecgLineChart.setMiddleLineColor(ecgLineChart.getContext().getColor(i2));
            ecgLineChart.getXAxis().setTextColor(ecgLineChart.getContext().getColor(R$color.lib_core_charts_ecg_axis_text_night));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = (gr9) k3h.b(gr9.class);
    }
}
