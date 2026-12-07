package com.heytap.health.band.widget.dialog;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.band.R$array;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.settings.alarmclock.clockdetail.StringFormatSelectPicker;
import com.heytap.health.ui.widget.listselector.BaseListSelector;

/* loaded from: classes8.dex */
public class TimeDialog extends BaseDialog implements View.OnClickListener {
    public StringFormatSelectPicker i;
    public StringFormatSelectPicker j;
    public TextView k;
    public TextView l;
    public int m;
    public int n;
    public TextView o;

    public class a implements BaseListSelector.j {
        public a() {
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) {
            if (TimeDialog.this.m != i2) {
                TimeDialog.this.l.setEnabled(true);
            } else {
                TimeDialog.this.l.setEnabled(false);
            }
        }
    }

    public class b implements BaseListSelector.j {
        public b() {
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) {
            if (TimeDialog.this.n != i2) {
                TimeDialog.this.l.setEnabled(true);
            } else {
                TimeDialog.this.l.setEnabled(false);
            }
        }
    }

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public int a() {
        return R$layout.band_dialog_time_select;
    }

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public void b() throws Resources.NotFoundException {
        this.o = (TextView) findViewById(R$id.tv_title);
        StringFormatSelectPicker stringFormatSelectPicker = (StringFormatSelectPicker) findViewById(R$id.picker_hour);
        this.i = stringFormatSelectPicker;
        stringFormatSelectPicker.initBasicDataInfo(getContext().getResources().getIntArray(R$array.band_clock_hour_pick), TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        StringFormatSelectPicker stringFormatSelectPicker2 = (StringFormatSelectPicker) findViewById(R$id.picker_minute);
        this.j = stringFormatSelectPicker2;
        stringFormatSelectPicker2.initBasicDataInfo(getContext().getResources().getIntArray(R$array.band_clock_minute_pick), TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        this.k = (TextView) findViewById(R$id.tv_cancel);
        TextView textView = (TextView) findViewById(R$id.tv_save);
        this.l = textView;
        textView.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.i.setOnValueChangedListener(new a());
        this.j.setOnValueChangedListener(new b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_save) {
            dismiss();
        } else if (id == R$id.tv_cancel) {
            dismiss();
        }
    }
}
