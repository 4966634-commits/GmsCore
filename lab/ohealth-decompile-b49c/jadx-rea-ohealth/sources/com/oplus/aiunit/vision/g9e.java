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

/* loaded from: classes8.dex */
public class g9e {
    public String a;
    public int b;
    public int c;
    public int d;
    public Typeface e;
    public int f;
    public Context g;

    public static class a {
        public int a;
        public String d;
        public Typeface e;
        public Context g;
        public int b = -1;
        public int c = -1;
        public int f = 0;
        public int h = -1;
        public int i = -1;

        public a(Context context, String str) {
            this.d = str;
            this.g = context;
        }

        public g9e h() {
            return new g9e(this);
        }

        public a i(int i) {
            this.a = i;
            return this;
        }

        public a j(int i) {
            this.f = i;
            return this;
        }

        public a k(int i) {
            this.c = i;
            return this;
        }

        public a l(int i) {
            this.b = i;
            return this;
        }

        public a m(Typeface typeface) {
            this.e = typeface;
            return this;
        }
    }

    public Spannable a() {
        int iStart;
        int iEnd;
        int i = this.f;
        Matcher matcher = (i == 1 ? Pattern.compile("([0-9\\u0660-\\u0669]+[.\\u066B][0-9\\u0660-\\u0669]+).*") : i == 2 ? Pattern.compile("([0-9\\u0660-\\u0669]+).*") : i == 3 ? Pattern.compile("([0-9\\u0660-\\u0669]+[.\\u066B][0-9\\u0660-\\u0669]+).*") : Pattern.compile("\\D+([0-9\\u0660-\\u0669]+).*")).matcher(this.a);
        if (!matcher.find() || matcher.groupCount() < 1) {
            iStart = 0;
            iEnd = 0;
        } else {
            iStart = matcher.start(1);
            iEnd = matcher.end(1);
        }
        SpannableString spannableString = new SpannableString(this.a);
        d(spannableString, iStart, iEnd);
        b(spannableString, this.a, iStart, iEnd);
        e(spannableString, iStart, iEnd);
        c(spannableString, iStart, iEnd);
        return spannableString;
    }

    public final void b(Spannable spannable, String str, int i, int i2) {
        if (this.d != -1) {
            spannable.setSpan(new AbsoluteSizeSpan(this.d), 0, i, 33);
            spannable.setSpan(new AbsoluteSizeSpan(this.d), i2, str.length(), 33);
        }
    }

    public final void c(Spannable spannable, int i, int i2) {
        spannable.setSpan(new ForegroundColorSpan(this.b), i, i2, 33);
    }

    public final void d(Spannable spannable, int i, int i2) {
        if (this.c != -1) {
            spannable.setSpan(new AbsoluteSizeSpan(this.c), i, i2, 33);
        }
    }

    public final void e(Spannable spannable, int i, int i2) {
        if (this.e != null) {
            spannable.setSpan(new TextAppearanceSpan(this.g, com.heytap.health.base.R$style.lib_base_big_number_ex_font), i, i2, 33);
        }
    }

    public g9e(a aVar) {
        this.b = ViewCompat.MEASURED_STATE_MASK;
        this.c = -1;
        this.d = -1;
        this.f = 0;
        this.a = aVar.d;
        this.b = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
    }
}
