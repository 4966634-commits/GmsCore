package com.heytap.health.band.widget.dialog;

import android.content.res.Resources;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.band.R$array;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.settings.alarmclock.clockdetail.StringFormatSelectPicker;

/* loaded from: classes8.dex */
public class ShockDialog extends BaseDialog {
    public StringFormatSelectPicker i;

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public int a() {
        return R$layout.band_dialog_clock_shock;
    }

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public void b() throws Resources.NotFoundException {
        StringFormatSelectPicker stringFormatSelectPicker = (StringFormatSelectPicker) findViewById(R$id.picker_time);
        this.i = stringFormatSelectPicker;
        stringFormatSelectPicker.initBasicDataInfo(getContext().getResources().getIntArray(R$array.band_clock_minute_pick), TimeModel.ZERO_LEADING_NUMBER_FORMAT);
    }
}
