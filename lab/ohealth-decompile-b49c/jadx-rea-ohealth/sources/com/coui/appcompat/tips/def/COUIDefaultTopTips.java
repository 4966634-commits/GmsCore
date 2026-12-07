package com.coui.appcompat.tips.def;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.tips.COUICustomTopTips;
import com.oplus.aiunit.vision.br9;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.wfd;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;

/* loaded from: classes9.dex */
public class COUIDefaultTopTips extends COUICustomTopTips implements br9 {
    public br9 w;

    public class a implements wfd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wfd
        public void a(int i) {
        }
    }

    public COUIDefaultTopTips(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.tips.COUICustomTopTips
    public void c() {
        cc2.c(this, false);
        this.w = d();
        if (d6h.f()) {
            setRadius(zb2.c(getContext(), R$attr.couiRoundCornerMRadius));
            setWeight(zb2.e(getContext(), R$attr.couiRoundCornerMWeight));
        } else {
            setRadius(zb2.c(getContext(), R$attr.couiRoundCornerM));
        }
        setCardBackgroundColor(ColorStateList.valueOf(zb2.a(getContext(), R$attr.couiColorContainer4)));
    }

    public br9 d() {
        COUIDefaultTopTipsView cOUIDefaultTopTipsView = new COUIDefaultTopTipsView(getContext());
        cOUIDefaultTopTipsView.setOnLinesChangedListener(new a());
        cOUIDefaultTopTipsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        setContentView(cOUIDefaultTopTipsView);
        return cOUIDefaultTopTipsView;
    }

    @Override // com.coui.appcompat.tips.COUICustomTopTips
    public int getContentViewId() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
        this.w.setCloseBtnListener(onClickListener);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setCloseDrawable(Drawable drawable) {
        this.w.setCloseDrawable(drawable);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setNegativeButton(CharSequence charSequence) {
        this.w.setNegativeButton(charSequence);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setNegativeButtonColor(int i) {
        this.w.setNegativeButtonColor(i);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setNegativeButtonListener(View.OnClickListener onClickListener) {
        this.w.setNegativeButtonListener(onClickListener);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setPositiveButton(CharSequence charSequence) {
        this.w.setPositiveButton(charSequence);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setPositiveButtonColor(int i) {
        this.w.setPositiveButtonColor(i);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setPositiveButtonListener(View.OnClickListener onClickListener) {
        this.w.setPositiveButtonListener(onClickListener);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setStartIcon(Drawable drawable) {
        this.w.setStartIcon(drawable);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setTipsText(CharSequence charSequence) {
        this.w.setTipsText(charSequence);
    }

    @Override // com.oplus.aiunit.vision.br9
    public void setTipsTextColor(int i) {
        this.w.setTipsTextColor(i);
    }

    public COUIDefaultTopTips(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIDefaultTopTips(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
