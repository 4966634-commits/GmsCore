package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.Toast;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes10.dex */
public class jin {
    public static wpi<jin, Context> f = new b();
    public Context a;
    public Handler b;
    public Toast c;
    public Toast d;
    public byte[] e;

    public class a implements Runnable {
        public final /* synthetic */ String i;
        public final /* synthetic */ int j;

        public a(String str, int i) {
            this.i = str;
            this.j = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (jin.this.e) {
                jin.this.h(jf8.a());
                jin.this.c.setText(this.i);
                jin.this.c.setDuration(this.j);
                jin jinVar = jin.this;
                jinVar.e(jinVar.c);
            }
            jin.this.c.show();
        }
    }

    public class b extends wpi<jin, Context> {
        @Override // com.oplus.aiunit.vision.wpi
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public jin a(Context context) {
            return new jin(context);
        }
    }

    public static jin f(Context context) {
        return f.b(context);
    }

    public static WindowManager.LayoutParams g(Toast toast) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = toast.getClass().getDeclaredMethod("getWindowParams", null);
            declaredMethod.setAccessible(true);
            return (WindowManager.LayoutParams) declaredMethod.invoke(toast, null);
        } catch (IllegalAccessException e) {
            y1b.c("ToastUtil", Thread.currentThread().getStackTrace()[1].getMethodName() + e.getMessage());
            return null;
        } catch (NoSuchMethodException e2) {
            y1b.c("ToastUtil", Thread.currentThread().getStackTrace()[1].getMethodName() + e2.getMessage());
            return null;
        } catch (InvocationTargetException e3) {
            y1b.c("ToastUtil", Thread.currentThread().getStackTrace()[1].getMethodName() + e3.getMessage());
            return null;
        }
    }

    public final void e(Toast toast) {
        WindowManager.LayoutParams layoutParamsG;
        if (!i(jf8.a()) || (layoutParamsG = g(toast)) == null) {
            return;
        }
        layoutParamsG.flags = 6946832;
    }

    public final void h(Context context) {
        if (this.c == null) {
            this.c = Toast.makeText(context, "", 0);
        }
        if (this.d == null) {
            this.d = new Toast(context);
        }
    }

    public final boolean i(Context context) {
        return ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked();
    }

    public void j(String str, int i) {
        this.b.post(new a(str, i));
    }

    public void k(Context context, String str, int i) {
        j(str, i);
    }

    public void l(String str) {
        m(str, 0);
    }

    public void m(String str, int i) {
        k(this.a, str, i);
    }

    public void n(Context context, int i) {
        o(context, context.getString(i));
    }

    public void o(Context context, String str) {
        f(context).l(str);
    }

    @SuppressLint({"ShowToast"})
    public jin(Context context) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = new byte[0];
        if (context == null) {
            this.a = jf8.a();
        } else {
            this.a = context.getApplicationContext();
        }
        this.b = new Handler(Looper.getMainLooper());
    }
}
