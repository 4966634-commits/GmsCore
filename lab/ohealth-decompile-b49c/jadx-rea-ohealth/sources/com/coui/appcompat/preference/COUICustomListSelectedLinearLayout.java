package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.oplus.aiunit.vision.uxn;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUICustomListSelectedLinearLayout extends COUICardListSelectedItemLayout {
    public boolean R;
    public boolean W;
    public int d0;
    public int e0;

    public COUICustomListSelectedLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (r()) {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.R) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final int p(TextView textView, int i, int i2, float[] fArr) {
        if (i2 == 0 || textView == null || textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) {
            return i2;
        }
        int lineCount = textView.getLayout().getLineCount();
        if (i2 != 2) {
            if (i2 != 1) {
                return i2;
            }
            fArr[1] = i + r4.getLineBottom(0);
            return i2 - 1;
        }
        fArr[0] = r4.getLineTop(0) + i;
        int i3 = i2 - 1;
        if (lineCount < 2) {
            return i3;
        }
        fArr[1] = i + r4.getLineBottom(1);
        return i2 - 2;
    }

    public final void q(Context context, AttributeSet attributeSet) {
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomListSelectedLinearLayout);
        this.R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomListSelectedLinearLayout_couiPreferenceWithDividerItem, false);
        typedArrayObtainStyledAttributes.recycle();
        this.d0 = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_text_content_padding_top);
        this.e0 = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_margin_between_line);
    }

    public final boolean r() throws Resources.NotFoundException {
        AppCompatImageView appCompatImageView;
        int measuredHeight;
        int lineCount;
        int measuredHeight2;
        int lineCount2;
        int iP;
        View viewFindViewById = findViewById(R$id.img_layout);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || (appCompatImageView = (AppCompatImageView) findViewById(R.id.icon)) == null) {
            return false;
        }
        boolean z = findViewById(R$id.messageLayout) != null;
        TextView textView = (TextView) findViewById(R.id.title);
        TextView textView2 = (TextView) findViewById(R.id.summary);
        if (textView == null || textView.getVisibility() != 0) {
            measuredHeight = 0;
            lineCount = 0;
        } else {
            lineCount = textView.getLineCount();
            measuredHeight = textView.getMeasuredHeight() + this.e0;
        }
        if (textView2 == null || textView2.getVisibility() != 0) {
            measuredHeight2 = 0;
            lineCount2 = 0;
        } else {
            lineCount2 = textView2.getLineCount();
            measuredHeight2 = textView2.getMeasuredHeight() + this.e0;
        }
        TextView textView3 = (TextView) findViewById(R$id.assignment);
        int lineCount3 = (z || textView3 == null || textView3.getVisibility() != 0) ? 0 : textView3.getLineCount();
        if (this.W) {
            iP = uxn.p(getContext(), appCompatImageView.getMeasuredHeight());
        } else {
            iP = uxn.p(getContext(), appCompatImageView.getDrawable() != null ? appCompatImageView.getDrawable().getIntrinsicHeight() : 0);
        }
        int i = lineCount + lineCount2 + lineCount3;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (i > 2) {
            t(layoutParams, measuredHeight, measuredHeight2, viewFindViewById);
        } else {
            s(layoutParams, iP, i);
        }
        viewFindViewById.setLayoutParams(layoutParams);
        return true;
    }

    public final void s(LinearLayout.LayoutParams layoutParams, int i, int i2) throws Resources.NotFoundException {
        layoutParams.gravity = 16;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_icon_margin_top);
        if (i == 24) {
            dimensionPixelSize = i2 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_top_multiline);
        } else if (i == 32) {
            dimensionPixelSize = i2 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_top_multiline);
        } else if (i == 36) {
            dimensionPixelSize = i2 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_top_multiline);
        } else if (i == 50) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default);
        }
        if (layoutParams.topMargin == dimensionPixelSize && layoutParams.bottomMargin == dimensionPixelSize) {
            return;
        }
        layoutParams.topMargin = dimensionPixelSize;
        layoutParams.bottomMargin = dimensionPixelSize;
    }

    public void setIconMarginDependOnImageView(boolean z) {
        this.W = z;
    }

    public final void t(LinearLayout.LayoutParams layoutParams, int i, int i2, View view) {
        layoutParams.gravity = 48;
        float[] fArr = new float[2];
        int i3 = this.d0;
        int i4 = i3 + i;
        p((TextView) findViewById(R$id.assignment), i + i3 + i2, p((TextView) findViewById(R.id.summary), i4, p((TextView) findViewById(R.id.title), i3, 2, fArr), fArr), fArr);
        int iMax = Math.max((int) (((fArr[0] + fArr[1]) / 2.0f) - (view.getMeasuredHeight() / 2.0f)), getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default));
        if (layoutParams.topMargin != iMax) {
            layoutParams.topMargin = iMax;
        }
    }

    public COUICustomListSelectedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = false;
        q(context, attributeSet);
    }
}
