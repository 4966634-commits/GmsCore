package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class t8c implements g4l {
    public final int a;
    public final g4l[] b;
    public final u8c c;

    public t8c(int i, g4l... g4lVarArr) {
        this.a = i;
        this.b = g4lVarArr;
        this.c = new u8c(i);
    }

    @Override // com.oplus.aiunit.vision.g4l
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (g4l g4lVar : this.b) {
            if (stackTraceElementArrA.length <= this.a) {
                break;
            }
            stackTraceElementArrA = g4lVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.a ? this.c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
