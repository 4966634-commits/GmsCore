package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.checkbox.COUICheckBox;

/* loaded from: classes9.dex */
public class x53 extends BaseAdapter {
    public Context i;
    public CharSequence[] j;
    public CharSequence[] k;
    public int[] l;
    public Drawable[] m;
    public int n;
    public boolean o;
    public boolean[] p;
    public boolean[] q;
    public int r;
    public boolean s;
    public boolean t;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View viewFindViewById = view.findViewById(com.support.dialog.R$id.checkbox);
            if (!(viewFindViewById instanceof COUICheckBox)) {
                if (viewFindViewById instanceof CheckBox) {
                    ((CheckBox) viewFindViewById).setChecked(!r5.isChecked());
                    x53.f(x53.this);
                    return;
                }
                return;
            }
            COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById;
            if (cOUICheckBox.getState() == 2) {
                cOUICheckBox.setState(0);
                x53.this.p[this.i] = false;
            } else if (x53.this.r <= 0 || x53.this.r > x53.this.h()) {
                cOUICheckBox.setState(2);
                x53.this.p[this.i] = true;
            } else {
                x53.e(x53.this);
            }
            x53.f(x53.this);
        }
    }

    public interface c {
    }

    public interface d {
    }

    public static class e {
        public ImageView a;
        public LinearLayout b;
        public TextView c;
        public TextView d;
        public COUICheckBox e;
        public FrameLayout f;
        public RadioButton g;
        public ImageView h;
    }

    public x53(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean z) {
        this(context, i, charSequenceArr, charSequenceArr2, zArr, null, z);
    }

    public static /* synthetic */ c e(x53 x53Var) {
        x53Var.getClass();
        return null;
    }

    public static /* synthetic */ d f(x53 x53Var) {
        x53Var.getClass();
        return null;
    }

    public boolean[] g() {
        return this.p;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CharSequence[] charSequenceArr = this.j;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        e eVar;
        if (view == null) {
            eVar = new e();
            viewInflate = LayoutInflater.from(this.i).inflate(this.n, viewGroup, false);
            eVar.a = (ImageView) viewInflate.findViewById(com.support.dialog.R$id.alertdialog_choice_icon);
            eVar.b = (LinearLayout) viewInflate.findViewById(com.support.dialog.R$id.text_layout);
            eVar.d = (TextView) viewInflate.findViewById(R.id.text1);
            eVar.c = (TextView) viewInflate.findViewById(com.support.dialog.R$id.summary_text2);
            eVar.h = (ImageView) viewInflate.findViewById(com.support.dialog.R$id.item_divider);
            if (this.o) {
                eVar.e = (COUICheckBox) viewInflate.findViewById(com.support.dialog.R$id.checkbox);
            } else {
                eVar.f = (FrameLayout) viewInflate.findViewById(com.support.dialog.R$id.radio_layout);
                eVar.g = (RadioButton) viewInflate.findViewById(com.support.dialog.R$id.radio_button);
            }
            viewInflate.setTag(eVar);
        } else {
            viewInflate = view;
            eVar = (e) view.getTag();
        }
        boolean z = this.q[i];
        eVar.d.setEnabled(!z);
        eVar.c.setEnabled(!z);
        if (this.o) {
            eVar.e.setEnabled(!z);
        } else {
            eVar.g.setEnabled(!z);
        }
        if (z) {
            viewInflate.setOnTouchListener(new a());
        } else {
            viewInflate.setOnTouchListener(null);
        }
        if (this.o) {
            eVar.e.setState(this.p[i] ? 2 : 0);
            viewInflate.setOnClickListener(new b(i));
        } else {
            eVar.g.setChecked(this.p[i]);
        }
        CharSequence item = getItem(i);
        CharSequence charSequenceJ = j(i);
        eVar.d.setText(item);
        if (TextUtils.isEmpty(charSequenceJ)) {
            eVar.c.setVisibility(8);
        } else {
            eVar.c.setVisibility(0);
            eVar.c.setText(charSequenceJ);
        }
        if (eVar.h != null) {
            if (getCount() == 1 || i == getCount() - 1) {
                eVar.h.setVisibility(8);
            } else {
                eVar.h.setVisibility(0);
            }
        }
        int[] iArr = this.l;
        if (iArr != null && i < iArr.length) {
            Drawable drawable = AppCompatResources.getDrawable(this.i, iArr[i]);
            if (drawable == null) {
                eVar.a.setVisibility(8);
                return viewInflate;
            }
            eVar.a.setVisibility(0);
            eVar.a.setImageDrawable(drawable);
            return viewInflate;
        }
        Drawable[] drawableArr = this.m;
        if (drawableArr == null || i >= drawableArr.length) {
            eVar.a.setVisibility(8);
            return viewInflate;
        }
        Drawable drawable2 = drawableArr[i];
        if (drawable2 == null) {
            eVar.a.setVisibility(8);
            return viewInflate;
        }
        eVar.a.setVisibility(0);
        eVar.a.setImageDrawable(drawable2);
        return viewInflate;
    }

    public final int h() {
        int i = 0;
        for (boolean z : this.p) {
            if (z) {
                i++;
            }
        }
        return i;
    }

    @Override // android.widget.Adapter
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public CharSequence getItem(int i) {
        CharSequence[] charSequenceArr = this.j;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public CharSequence j(int i) {
        CharSequence[] charSequenceArr = this.k;
        if (charSequenceArr != null && i < charSequenceArr.length) {
            return charSequenceArr[i];
        }
        return null;
    }

    public final void k(boolean[] zArr) {
        for (int i = 0; i < zArr.length; i++) {
            boolean[] zArr2 = this.p;
            if (i >= zArr2.length) {
                return;
            }
            zArr2[i] = zArr[i];
        }
    }

    public final void l(boolean[] zArr) {
        for (int i = 0; i < zArr.length; i++) {
            boolean[] zArr2 = this.q;
            if (i >= zArr2.length) {
                return;
            }
            zArr2[i] = zArr[i];
        }
    }

    public void m(int[] iArr) {
        this.l = iArr;
    }

    public void n(boolean z) {
        this.t = z;
    }

    public void o(boolean z) {
        this.s = z;
    }

    public x53(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean[] zArr2, boolean z) {
        this(context, i, charSequenceArr, charSequenceArr2, zArr, zArr2, z, 0);
    }

    public x53(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean[] zArr2, boolean z, int i2) {
        this.s = false;
        this.t = false;
        this.i = context;
        this.n = i;
        this.j = charSequenceArr;
        this.k = charSequenceArr2;
        this.o = z;
        this.p = new boolean[charSequenceArr.length];
        if (zArr != null) {
            k(zArr);
        }
        this.q = new boolean[this.j.length];
        if (zArr2 != null) {
            l(zArr2);
        }
        this.r = i2;
    }

    public x53(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2) {
        this(context, i, charSequenceArr, charSequenceArr2, null, false);
    }
}
