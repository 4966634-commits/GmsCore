package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import androidx.core.view.ViewCompat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class j9e {
    public String a;
    public int b;
    public int c;
    public Typeface d;
    public int e;
    public Context f;

    public static class a {
        public int a;
        public int b;
        public String c;
        public Typeface d;
        public int e = 0;
        public Context f;

        public a(Context context, String str) {
            this.c = str;
            this.f = context;
        }

        public j9e g() {
            return new j9e(this);
        }

        public a h(int i) {
            this.a = i;
            return this;
        }

        public a i(int i) {
            this.e = i;
            return this;
        }

        public a j(int i) {
            this.b = i;
            return this;
        }
    }

    public Spannable a() {
        int iStart;
        int iEnd;
        int i = this.e;
        Matcher matcher = (i == 1 ? Pattern.compile("\\*?(\\d+.\\d+).*") : i == 2 ? Pattern.compile("([0-9]+).*") : i == 3 ? Pattern.compile("([0-9]+\\-[0-9]+).*") : Pattern.compile("\\D+(\\d+).*")).matcher(this.a);
        if (!matcher.find() || matcher.groupCount() < 1) {
            iStart = 0;
            iEnd = 0;
        } else {
            iStart = matcher.start(1);
            iEnd = matcher.end(1);
        }
        SpannableString spannableString = new SpannableString(this.a);
        c(spannableString, iStart, iEnd);
        d(spannableString, iStart, iEnd);
        b(spannableString, iStart, iEnd);
        return spannableString;
    }

    public final void b(Spannable spannable, int i, int i2) {
        spannable.setSpan(new ForegroundColorSpan(this.b), i, i2, 33);
    }

    public final void c(Spannable spannable, int i, int i2) {
        if (this.c != -1) {
            spannable.setSpan(new AbsoluteSizeSpan(this.c), i, i2, 33);
        }
    }

    public final void d(Spannable spannable, int i, int i2) {
        if (this.d != null) {
            spannable.setSpan(new TextAppearanceSpan(this.f, com.heytap.health.step.R$style.step_card_ex_font), i, i2, 33);
        }
    }

    public j9e(a aVar) {
        this.b = ViewCompat.MEASURED_STATE_MASK;
        this.c = -1;
        this.e = 0;
        this.a = aVar.c;
        this.b = aVar.a;
        this.c = aVar.b;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }
}
