package com.heytap.health.wallet.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ua2;
import com.oppo.lib.common.R;
import com.support.statement.R$dimen;
import com.support.toolbar.R$drawable;

/* loaded from: classes10.dex */
public class CustomFullPageStatement extends LinearLayout {
    public TextView i;
    public COUIButton j;
    public TextView k;
    public TextView l;
    public Context m;
    public c n;
    public BounceNestedScrollView o;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CustomFullPageStatement.this.n != null) {
                CustomFullPageStatement.this.n.b();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CustomFullPageStatement.this.n != null) {
                CustomFullPageStatement.this.n.a();
            }
        }
    }

    public interface c {
        void a();

        void b();
    }

    public CustomFullPageStatement(Context context) {
        this(context, null);
    }

    public final void b() {
        View viewInflate = LayoutInflater.from(this.m).inflate(R.layout.view_custom_full_page_statement, this);
        this.i = (TextView) viewInflate.findViewById(R.id.txt_statement);
        this.j = (COUIButton) viewInflate.findViewById(R.id.btn_confirm);
        this.o = (BounceNestedScrollView) viewInflate.findViewById(R.id.scroll_text);
        this.k = (TextView) viewInflate.findViewById(R.id.txt_exit);
        this.l = (TextView) viewInflate.findViewById(R.id.txt_title);
        this.k.setBackground(AppCompatResources.getDrawable(this.m, R$drawable.coui_toolbar_text_menu_bg));
        this.j.setSingleLine(false);
        this.j.setMaxLines(2);
        this.j.setEllipsize(TextUtils.TruncateAt.END);
        this.j.setGravity(17);
        this.j.setTextAlignment(4);
        this.o.setMaxHeight(oth.a(viewInflate.getContext(), 226.0f));
        ua2.c(this.i, 2);
        ua2.c(this.k, 4);
        this.j.setOnClickListener(new a());
        this.k.setOnClickListener(new b());
    }

    public void c(Context context, AttributeSet attributeSet, int i) {
        this.m = context;
        b();
        TypedArray typedArrayObtainStyledAttributes = this.m.obtainStyledAttributes(attributeSet, R.styleable.CustomFullPageStatement, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.CustomFullPageStatement_exitButtonText);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.CustomFullPageStatement_bottomButtonText);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.CustomFullPageStatement_fullPageStatementTitleText);
        this.i.setText(typedArrayObtainStyledAttributes.getString(R.styleable.CustomFullPageStatement_appStatement));
        this.k.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CustomFullPageStatement_fullPageStatementTextButtonColor, 0));
        this.i.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CustomFullPageStatement_fullPageStatementTextColor, 0));
        if (string2 != null) {
            this.j.setText(string2);
        }
        if (string != null) {
            this.k.setText(string);
        }
        if (string3 != null) {
            this.l.setText(string3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public TextView getAppStatementView() {
        return this.i;
    }

    public BounceNestedScrollView getScrollTextView() {
        return this.o;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.j.getLayoutParams().width = getContext().createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_full_page_statement_button_width);
        super.onConfigurationChanged(configuration);
    }

    public void setAppStatement(String str) {
        this.i.setText(str);
    }

    public void setAppStatementTextColor(int i) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setButtonListener(c cVar) {
        this.n = cVar;
    }

    public void setButtonText(String str) {
        this.j.setText(str);
    }

    public void setExitButtonText(String str) {
        this.k.setText(str);
    }

    public void setExitButtonVisibility(int i) {
        this.k.setVisibility(i);
    }

    public void setExitTextColor(int i) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTitleText(CharSequence charSequence) {
        this.l.setText(charSequence);
    }

    public CustomFullPageStatement(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setAppStatement(SpannableString spannableString) {
        this.i.setText(spannableString);
    }

    public void setButtonText(CharSequence charSequence) {
        this.j.setText(charSequence);
    }

    public void setExitButtonText(CharSequence charSequence) {
        this.k.setText(charSequence);
    }

    public CustomFullPageStatement(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context, attributeSet, i);
    }

    public void setAppStatement(CharSequence charSequence) {
        this.i.setText(charSequence);
    }
}
