package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.daily.R$array;
import com.heytap.health.daily.viewmodel.ConsumptionGoalViewModel;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;

/* loaded from: classes10.dex */
public class n04 {
    public COUIBottomSheetDialog a;
    public Context b;
    public BaseSelectPicker c;
    public int d = 300;
    public ConsumptionGoalViewModel e;

    public n04(Context context, ViewGroup viewGroup) {
        this.b = context;
        f(viewGroup);
        e();
    }

    public final void d() {
        this.e.r();
    }

    public final void e() {
        ConsumptionGoalViewModel consumptionGoalViewModel = (ConsumptionGoalViewModel) ViewModelProviders.of((FragmentActivity) this.b).get(ConsumptionGoalViewModel.class);
        this.e = consumptionGoalViewModel;
        consumptionGoalViewModel.r().observe((LifecycleOwner) this.b, new Observer() { // from class: com.oplus.aiunit.vision.k04
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.g((Integer) obj);
            }
        });
    }

    public final void f(ViewGroup viewGroup) {
        BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this.b, com.support.panel.R$style.DefaultBottomSheetDialog);
        this.a = baseNearBottomSheetDialog;
        baseNearBottomSheetDialog.setTitle(this.b.getString(com.heytap.health.daily.R$string.health_daily_consumption_goal));
        this.a.setCancelable(true);
        this.a.getBehavior().setDraggable(false);
        this.a.setCanceledOnTouchOutside(true);
        this.a.setBottomButtonBar(false, this.b.getString(com.heytap.health.health_base.R$string.health_base_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l04
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.h(view);
            }
        }, null, null, this.b.getString(com.heytap.health.daily.R$string.health_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m04
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.i(view);
            }
        });
        View viewInflate = LayoutInflater.from(this.b).inflate(com.heytap.health.daily.R$layout.health_daily_layout_consumption_goal, viewGroup, false);
        String quantityString = fwk.K() ? this.b.getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_kilojoule, 100) : this.b.getString(com.heytap.health.daily.R$string.health_daily_calorie_2);
        this.a.setContentView(viewInflate);
        this.c = (BaseSelectPicker) viewInflate.findViewById(com.heytap.health.daily.R$id.view_consumption_goal);
        this.c.initBasicDataInfo(this.b.getResources().getIntArray(R$array.health_daily_calorie_goal_for_selector), quantityString, fwk.K());
    }

    public final /* synthetic */ void g(Integer num) {
        f2b.o("ConsumptionGoalSettingDialogGenerator", "query consumption goal return, value : " + num);
        int iIntValue = num.intValue();
        this.d = iIntValue;
        this.c.setSelectedData(iIntValue);
        this.c.invalidate();
    }

    public final /* synthetic */ void h(View view) {
        this.a.dismiss();
    }

    public final /* synthetic */ void i(View view) {
        this.a.dismiss();
        if (!wrc.e()) {
            iin.e(this.b.getString(com.heytap.health.base.R$string.lib_base_share_network_not_connected));
            return;
        }
        String strValueOf = String.valueOf(this.c.getSelectedData());
        f2b.o("ConsumptionGoalSettingDialogGenerator", "set consumption goal , user selected value is : " + strValueOf);
        this.e.s(Integer.parseInt(strValueOf) * 1000);
    }

    public void j() {
        this.a.show();
        d();
    }
}
