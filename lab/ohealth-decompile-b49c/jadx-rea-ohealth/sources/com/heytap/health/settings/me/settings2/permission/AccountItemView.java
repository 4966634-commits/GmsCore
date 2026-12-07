package com.heytap.health.settings.me.settings2.permission;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$styleable;
import java.util.List;

/* loaded from: classes11.dex */
public class AccountItemView extends ConstraintLayout {
    public TextView i;
    public TextView j;
    public boolean k;
    public String l;
    public String m;
    public List<String> n;

    public AccountItemView(@NonNull Context context) {
        super(context);
        b(context, null);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AccountItemView, 0, 0);
        try {
            this.l = typedArrayObtainStyledAttributes.getString(R$styleable.AccountItemView_mainMsg);
            this.m = typedArrayObtainStyledAttributes.getString(R$styleable.AccountItemView_subMsg);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AccountItemView_showArrow, true);
            typedArrayObtainStyledAttributes.recycle();
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.settings_view_account_item, this);
            TextView textView = (TextView) viewInflate.findViewById(R$id.account_item_main_msg);
            this.i = textView;
            textView.setText(!TextUtils.isEmpty(this.l) ? this.l : "");
            this.j = (TextView) viewInflate.findViewById(R$id.account_item_sub_msg);
            if (TextUtils.isEmpty(this.m)) {
                this.j.setVisibility(8);
            } else {
                this.j.setVisibility(0);
                this.j.setText(this.m);
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public AccountItemView c(List<String> list) {
        this.n = list;
        return this;
    }

    public AccountItemView d(String str) {
        this.l = str;
        TextView textView = this.i;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        textView.setText(str);
        return this;
    }

    public AccountItemView e(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
        return this;
    }

    public AccountItemView f(String str) {
        this.m = str;
        if (TextUtils.isEmpty(str)) {
            this.j.setVisibility(8);
            return this;
        }
        this.j.setVisibility(0);
        this.j.setText(str);
        return this;
    }

    public AccountItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public AccountItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context, attributeSet);
    }
}
