package com.heytap.health.wrist_temperature.ui;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$string;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.op9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureScopeFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "minT", "", "maxT", "startTime", "", "endTime", "<init>", "(FFJJ)V", "getMinT", "()F", "setMinT", "(F)V", "getMaxT", "setMaxT", "getStartTime", "()J", "setStartTime", "(J)V", "getEndTime", "setEndTime", "initView", "", "panelView", "Landroid/view/View;", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureScopeFrag extends COUIPanelFragment {
    private long endTime;
    private float maxT;
    private float minT;
    private long startTime;

    public WristTemperatureScopeFrag(float f, float f2, long j, long j2) {
        this.minT = f;
        this.maxT = f2;
        this.startTime = j;
        this.endTime = j2;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final float getMaxT() {
        return this.maxT;
    }

    public final float getMinT() {
        return this.minT;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    @SuppressLint({"StringFormatInvalid", "StringFormatMatches"})
    public void initView(@Nullable View panelView) {
        String str;
        super.initView(panelView);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.health_wrist_temperature_scope_dialog, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.health_wrist_t_data_tv);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.health_wrist_t_data_time);
        iwp.Companion companion = iwp.INSTANCE;
        String strF = companion.f(this.maxT, getContext());
        String strF2 = companion.f(this.minT, getContext());
        if (a1o.a.b()) {
            str = getString(R$string.health_wrist_temperature_format_data, strF2, strF) + getString(R$string.health_wrist_temperature_unit_f);
        } else {
            str = getString(R$string.health_wrist_temperature_format_data, strF2, strF) + getString(R$string.health_wrist_temperature_unit);
        }
        textView.setText(str);
        String strD = op9.d(this.startTime, "HH:mm");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        String strD2 = op9.d(this.endTime, "HH:mm");
        Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        textView2.setText(getString(R$string.health_wrist_temperature_format_date, strD, strD2));
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setMaxT(float f) {
        this.maxT = f;
    }

    public final void setMinT(float f) {
        this.minT = f;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }
}
