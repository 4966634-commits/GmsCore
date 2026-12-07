package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.coui.appcompat.reddot.COUIHintRedDot;

/* loaded from: classes9.dex */
public class hd2 {
    public int a;
    public int b;
    public String c;

    public void a(@NonNull COUIHintRedDot cOUIHintRedDot) {
        cOUIHintRedDot.setPointMode(this.a);
        cOUIHintRedDot.setPointNumber(this.b);
        cOUIHintRedDot.setPointText(this.c);
    }

    public void b(int i) {
        this.a = i;
    }

    public void c(int i) {
        this.b = i;
    }

    public void d(String str) {
        this.c = str;
    }
}
