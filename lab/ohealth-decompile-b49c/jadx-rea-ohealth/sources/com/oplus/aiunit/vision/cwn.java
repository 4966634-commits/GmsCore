package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Stack;

/* loaded from: classes4.dex */
public class cwn {
    public final String a;
    public final String b;
    public final StackTraceElement[] c;

    @Nullable
    public final cwn d;

    public cwn(String str, String str2, StackTraceElement[] stackTraceElementArr, @Nullable cwn cwnVar) {
        this.a = str;
        this.b = str2;
        this.c = stackTraceElementArr;
        this.d = cwnVar;
    }

    public static cwn a(Throwable th, g4l g4lVar) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        cwn cwnVar = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            cwnVar = new cwn(th2.getLocalizedMessage(), th2.getClass().getName(), g4lVar.a(th2.getStackTrace()), cwnVar);
        }
        return cwnVar;
    }
}
