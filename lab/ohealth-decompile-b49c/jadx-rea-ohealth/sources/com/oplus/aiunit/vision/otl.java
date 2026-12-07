package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes9.dex */
public class otl extends BaseAdapter {
    public static final int o = com.support.dialog.R$layout.coui_alert_dialog_summary_item;
    public boolean i;
    public boolean j;
    public Context k;
    public CharSequence[] l;
    public CharSequence[] m;
    public int[] n;

    public class b {
        public TextView a;
        public TextView b;
        public ImageView c;
        public LinearLayout d;

        public b() {
        }
    }

    public otl(Context context, boolean z, boolean z2, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, int[] iArr) {
        this.i = z;
        this.j = z2;
        this.k = context;
        this.l = charSequenceArr;
        this.m = charSequenceArr2;
        this.n = iArr;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CharSequence getItem(int i) {
        CharSequence[] charSequenceArr = this.l;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public CharSequence c(int i) {
        CharSequence[] charSequenceArr = this.m;
        if (charSequenceArr != null && i < charSequenceArr.length) {
            return charSequenceArr[i];
        }
        return null;
    }

    public final void d(int i, View view) throws Resources.NotFoundException {
        int dimensionPixelSize = this.k.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        int dimensionPixelSize2 = this.k.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new);
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (i == getCount() - 1 && this.j) {
            view.setPadding(paddingLeft, dimensionPixelSize2, paddingRight, dimensionPixelSize + dimensionPixelSize2);
        } else if (i == 0 && this.i) {
            view.setPadding(paddingLeft, dimensionPixelSize + dimensionPixelSize2, paddingRight, dimensionPixelSize2);
        } else {
            view.setPadding(paddingLeft, dimensionPixelSize2, paddingRight, dimensionPixelSize2);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CharSequence[] charSequenceArr = this.l;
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
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.k).inflate(o, viewGroup, false);
            bVar = new b();
            bVar.a = (TextView) view.findViewById(R.id.text1);
            bVar.b = (TextView) view.findViewById(com.support.dialog.R$id.summary_text2);
            bVar.c = (ImageView) view.findViewById(com.support.dialog.R$id.item_divider);
            bVar.d = (LinearLayout) view.findViewById(com.support.dialog.R$id.main_layout);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        CharSequence item = getItem(i);
        CharSequence charSequenceC = c(i);
        bVar.a.setText(item);
        if (TextUtils.isEmpty(charSequenceC)) {
            bVar.b.setVisibility(8);
        } else {
            bVar.b.setVisibility(0);
            bVar.b.setText(charSequenceC);
        }
        d(i, bVar.d);
        int[] iArr = this.n;
        if (iArr != null && i >= 0 && i < iArr.length) {
            bVar.a.setTextColor(iArr[i]);
        }
        if (bVar.c != null) {
            if (getCount() <= 1 || i == getCount() - 1) {
                bVar.c.setVisibility(8);
            } else {
                bVar.c.setVisibility(0);
            }
        }
        view.requestLayout();
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
