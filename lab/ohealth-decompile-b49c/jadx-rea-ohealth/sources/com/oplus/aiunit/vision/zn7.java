package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class zn7 {
    public String a;
    public int b;
    public String c;

    public zn7(String str, String str2, int i) {
        this.a = str;
        this.c = str2;
        this.b = i;
    }

    public String a() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "FileTaskProcess{taskId='" + this.a + "', process=" + this.b + ", fileName='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
