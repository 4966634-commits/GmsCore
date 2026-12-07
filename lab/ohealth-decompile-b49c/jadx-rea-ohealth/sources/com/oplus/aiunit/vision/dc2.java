package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.ViewGroupUtils;

/* loaded from: classes9.dex */
public class dc2 implements id2 {
    public lx9 a;
    public Context b;
    public int[] c;
    public TextView d;
    public ScrollView e;
    public ImageView f;
    public int g;
    public CharSequence h;

    @StringRes
    public int i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dc2.this.a.a();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ ViewGroup i;
        public final /* synthetic */ int j;

        public b(ViewGroup viewGroup, int i) {
            this.i = viewGroup;
            this.j = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            ViewGroupUtils.getDescendantRect(this.i, dc2.this.f, rect);
            int i = this.j;
            rect.inset(-i, -i);
            this.i.setTouchDelegate(new TouchDelegate(rect, dc2.this.f));
        }
    }

    public static class c {
        public CharSequence a;

        @StringRes
        public int b;

        public dc2 c() {
            return new dc2(this, null);
        }
    }

    public /* synthetic */ dc2(c cVar, a aVar) {
        this(cVar);
    }

    @Override // com.oplus.aiunit.vision.id2
    public void a() {
    }

    @Override // com.oplus.aiunit.vision.id2
    public void b(lx9 lx9Var, Context context, int i) {
        this.a = lx9Var;
        this.b = context;
        this.g = i;
    }

    @Override // com.oplus.aiunit.vision.id2
    public void c(ViewGroup viewGroup, int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        this.d.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams.leftMargin) - layoutParams.rightMargin);
    }

    @Override // com.oplus.aiunit.vision.id2
    public int d(int i, ViewGroup viewGroup) {
        return Math.min(viewGroup.getMeasuredWidth(), i);
    }

    @Override // com.oplus.aiunit.vision.id2
    public void e(CharSequence charSequence) {
        this.i = 0;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.h = charSequence;
        }
    }

    @Override // com.oplus.aiunit.vision.id2
    public int f() {
        return this.b.getResources().getDimensionPixelSize(com.support.tips.R$dimen.tool_tips_max_width);
    }

    @Override // com.oplus.aiunit.vision.id2
    public void g(ViewGroup viewGroup) {
        Context context = this.b;
        int[] iArr = com.support.tips.R$styleable.COUIToolTips;
        int[] iArr2 = this.c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, iArr2[0], iArr2[1]);
        int i = typedArrayObtainStyledAttributes.getInt(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContainerLayoutGravity, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginStart, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginTop, 0);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginEnd, 0);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginBottom, 0);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(com.support.tips.R$styleable.COUIToolTips_couiToolTipsContentTextColor);
        typedArrayObtainStyledAttributes.recycle();
        TextView textView = (TextView) viewGroup.findViewById(com.support.tips.R$id.contentTv);
        this.d = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ScrollView scrollView = (ScrollView) viewGroup.findViewById(com.support.tips.R$id.scrollView);
        this.e = scrollView;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollView.getLayoutParams();
        layoutParams.gravity = i;
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        layoutParams.setMarginStart(dimensionPixelSize);
        layoutParams.setMarginEnd(dimensionPixelSize3);
        this.e.setLayoutParams(layoutParams);
        this.d.setTextSize(0, (int) ua2.g(this.b.getResources().getDimensionPixelSize(this.g == 0 ? com.support.tips.R$dimen.tool_tips_content_text_size : com.support.tips.R$dimen.detail_floating_content_text_size), this.b.getResources().getConfiguration().fontScale, 4));
        if (colorStateList != null) {
            this.d.setTextColor(colorStateList);
        }
        int i2 = this.i;
        if (i2 != 0) {
            this.d.setText(this.b.getString(i2));
        } else if (!TextUtils.isEmpty(this.h)) {
            this.d.setText(this.h);
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(com.support.tips.R$id.dismissIv);
        this.f = imageView;
        if (this.g == 0) {
            imageView.setVisibility(0);
            this.f.setOnClickListener(new a());
        } else {
            imageView.setVisibility(8);
        }
        this.f.post(new b(viewGroup, this.b.getResources().getDimensionPixelOffset(com.support.tips.R$dimen.couiToolTipsCancelButtonInsects)));
    }

    @Override // com.oplus.aiunit.vision.id2
    public int getLayoutId() {
        return com.support.tips.R$layout.coui_tool_tips_layout;
    }

    @Override // com.oplus.aiunit.vision.id2
    public int[] h() {
        if (this.g == 0) {
            int[] iArr = this.c;
            iArr[0] = com.support.tips.R$attr.couiToolTipsStyle;
            iArr[1] = zb2.j(this.b) ? com.support.tips.R$style.COUIToolTips_Dark : com.support.tips.R$style.COUIToolTips;
        } else {
            int[] iArr2 = this.c;
            iArr2[0] = com.support.tips.R$attr.couiToolTipsDetailFloatingStyle;
            iArr2[1] = zb2.j(this.b) ? com.support.tips.R$style.COUIToolTips_DetailFloating_Dark : com.support.tips.R$style.COUIToolTips_DetailFloating;
        }
        return this.c;
    }

    public dc2(c cVar) {
        this.c = new int[2];
        this.h = cVar.a;
        this.i = cVar.b;
    }
}
