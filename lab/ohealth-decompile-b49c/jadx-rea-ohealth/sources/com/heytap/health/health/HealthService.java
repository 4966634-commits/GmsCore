package com.heytap.health.health;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.core.widget.charts.EcgLineChart;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public interface HealthService extends IProvider {
    ArrayList<Entry> A1(ECGRecord eCGRecord);

    void C0(Context context, long j);

    LiveData<String> R1(@NonNull FragmentActivity fragmentActivity, long j);

    void Y1(EcgLineChart ecgLineChart, int i);
}
