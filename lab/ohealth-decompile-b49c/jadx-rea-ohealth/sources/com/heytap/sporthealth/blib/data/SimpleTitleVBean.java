package com.heytap.sporthealth.blib.data;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class SimpleTitleVBean extends JViewBean {
    private int mHeight;
    private int mReColor;
    private int mReSize;
    private int mTextAppearance;
    private int mTextGravity = -1;
    private String mTitle;
    private Typeface mTypeface;

    public SimpleTitleVBean(String str) {
        this.mTitle = str;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.lib_base_simple_item_title;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(JViewHolder jViewHolder, int i, @Nullable List<Object> list, @Nullable OnViewClickListener onViewClickListener) {
        if (!TextUtils.isEmpty(this.mTitle)) {
            jViewHolder.setText(R$id.lib_base_simple_title, this.mTitle);
        }
        TextView textView = (TextView) jViewHolder.getView(R$id.lib_base_simple_title);
        int i2 = this.mReSize;
        if (i2 > 0) {
            textView.setTextSize(i2);
        }
        int i3 = this.mReColor;
        if (i3 != 0) {
            textView.setTextColor(i3);
        }
        Typeface typeface = this.mTypeface;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        int i4 = this.mTextGravity;
        if (i4 != -1) {
            textView.setGravity(i4);
        }
        int i5 = this.mHeight;
        if (i5 != 0) {
            textView.setHeight(i5);
        }
        int i6 = this.mTextAppearance;
        if (i6 != 0) {
            textView.setTextAppearance(i6);
        }
    }

    public SimpleTitleVBean reColor(@ColorInt int i) {
        this.mReColor = i;
        return this;
    }

    public SimpleTitleVBean reSize(int i) {
        this.mReSize = i;
        return this;
    }

    public SimpleTitleVBean reTypeface(Typeface typeface) {
        this.mTypeface = typeface;
        return this;
    }

    public SimpleTitleVBean setHeight(int i) {
        this.mHeight = i;
        return this;
    }

    public SimpleTitleVBean setTextAppearance(int i) {
        this.mTextAppearance = i;
        return this;
    }

    public SimpleTitleVBean setTextGravity(int i) {
        this.mTextGravity = i;
        return this;
    }

    public SimpleTitleVBean() {
    }
}
