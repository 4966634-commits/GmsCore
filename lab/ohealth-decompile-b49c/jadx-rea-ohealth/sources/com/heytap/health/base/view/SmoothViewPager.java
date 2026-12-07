package com.heytap.health.base.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import com.duolingo.open.rtlviewpager.RtlViewPager;

@Keep
/* loaded from: classes8.dex */
public class SmoothViewPager extends RtlViewPager {
    public SmoothViewPager(Context context) {
        super(context);
    }

    @Override // com.duolingo.open.rtlviewpager.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, true);
    }

    public SmoothViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
