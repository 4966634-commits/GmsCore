package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes9.dex */
public class nd2 extends BaseAdapter {
    public Context j;
    public CharSequence[] k;
    public int[] l;
    public final int i = com.support.dialog.R$layout.coui_list_dialog_item;
    public boolean m = false;
    public boolean n = false;

    public class a {
        public TextView a;
        public ImageView b;
        public LinearLayout c;

        public a() {
        }
    }

    public nd2(Context context, CharSequence[] charSequenceArr, int[] iArr) {
        this.j = context;
        this.k = charSequenceArr;
        this.l = iArr;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CharSequence getItem(int i) {
        CharSequence[] charSequenceArr = this.k;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public final View c(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(this.j).inflate(this.i, viewGroup, false);
            aVar = new a();
            aVar.a = (TextView) view.findViewById(R.id.text1);
            aVar.b = (ImageView) view.findViewById(com.support.dialog.R$id.item_divider);
            aVar.c = (LinearLayout) view.findViewById(com.support.dialog.R$id.main_layout);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.a.setText(getItem(i));
        int[] iArr = this.l;
        if (iArr != null) {
            int i2 = iArr[i];
            if (i2 > 0) {
                aVar.a.setTextAppearance(this.j, i2);
            } else {
                aVar.a.setTextAppearance(this.j, com.support.dialog.R$style.DefaultDialogItemTextStyle);
            }
        }
        if (aVar.b != null) {
            if (getCount() > 1 && i != getCount() - 1) {
                aVar.b.setVisibility(0);
                return view;
            }
            aVar.b.setVisibility(8);
        }
        return view;
    }

    public final void d(int i, View view) throws Resources.NotFoundException {
        int dimensionPixelSize = this.j.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        Resources resources = this.j.getResources();
        int i2 = com.support.dialog.R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i2);
        int dimensionPixelSize3 = this.j.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.alert_dialog_list_item_padding_left);
        int dimensionPixelSize4 = this.j.getResources().getDimensionPixelSize(i2);
        int dimensionPixelSize5 = this.j.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.alert_dialog_list_item_padding_right);
        this.j.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.alert_dialog_list_item_min_height);
        if (i == getCount() - 1 && this.n) {
            view.setPadding(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize5, dimensionPixelSize4 + dimensionPixelSize);
        } else if (i == 0 && this.m) {
            view.setPadding(dimensionPixelSize3, dimensionPixelSize2 + dimensionPixelSize, dimensionPixelSize5, dimensionPixelSize4);
        } else {
            view.setPadding(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize5, dimensionPixelSize4);
        }
    }

    public void e(boolean z) {
        this.n = z;
    }

    public void f(boolean z) {
        this.m = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CharSequence[] charSequenceArr = this.k;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewC = c(i, view, viewGroup);
        d(i, viewC.findViewById(com.support.dialog.R$id.main_layout));
        return viewC;
    }
}
