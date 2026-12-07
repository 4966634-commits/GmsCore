package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;

/* loaded from: classes10.dex */
public class xt7 {
    public static Boolean b;

    @SuppressLint({"StaticFieldLeak"})
    public static final Context a = jf8.a();
    public static final Handler c = new a(Looper.getMainLooper());

    public class a extends Handler {
        public Toast a;

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (xt7.a == null) {
                return;
            }
            CharSequence charSequence = (CharSequence) message.obj;
            Toast toast = this.a;
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(xt7.a, charSequence, 0);
            this.a = toastMakeText;
            toastMakeText.setText(charSequence);
            this.a.show();
        }
    }

    public static int b(int i) {
        Context contextJ = j();
        if (contextJ == null) {
            contextJ = a;
        }
        return ContextCompat.getColor(contextJ, i);
    }

    public static float c(int i) {
        return a.getResources().getDimension(i);
    }

    public static Drawable d(@DrawableRes int i) {
        return ContextCompat.getDrawable(a, i);
    }

    public static String e(int i, int i2, Object... objArr) {
        return a.getResources().getQuantityString(i, i2, objArr);
    }

    public static String f(int i) {
        try {
            return a.getString(i);
        } catch (Exception e) {
            iha.i(e);
            return "error:" + i;
        }
    }

    public static String g(int i, Object... objArr) {
        try {
            return a.getString(i, objArr);
        } catch (Exception e) {
            iha.i(e);
            return "error:" + i;
        }
    }

    public static Activity h(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static Context i() {
        return a;
    }

    public static Activity j() {
        return bt.j().l();
    }

    public static boolean k() {
        Boolean boolValueOf = b;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(ml0.j());
            b = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static void l(@StringRes int i) {
        String strF = f(i);
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = strF;
        c.sendMessage(messageObtain);
    }

    public static void m(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = charSequence;
        c.sendMessage(messageObtain);
    }
}
