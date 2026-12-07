package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class f0i {
    public String a;
    public String b;
    public String c;
    public bed<ao7> d;

    public bed<ao7> a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public void c(bed<ao7> bedVar) {
        this.d = bedVar;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.c = str;
    }

    public void f(String str) {
        this.a = str;
    }

    @NonNull
    public String toString() {
        return "SendInfoRecord{uri='" + this.a + "', sendFilePath='" + this.b + "', taskId='" + this.c + "', observer=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
