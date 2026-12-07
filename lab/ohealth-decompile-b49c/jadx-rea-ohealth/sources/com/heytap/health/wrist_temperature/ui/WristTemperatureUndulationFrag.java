package com.heytap.health.wrist_temperature.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.wrist_temperature.R$layout;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureUndulationFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "initView", "", "panelView", "Landroid/view/View;", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureUndulationFrag extends COUIPanelFragment {
    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.health_wrist_temperature_botton_dialog, (ViewGroup) null, false);
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
    }
}
