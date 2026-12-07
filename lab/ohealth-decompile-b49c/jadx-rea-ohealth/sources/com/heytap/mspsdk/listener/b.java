package com.heytap.mspsdk.listener;

import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class b {
    public int a;
    public String b;
    public HashMap<String, String> c;

    public void a(int i) {
        this.a = i;
    }

    public void b(HashMap<String, String> map) {
        this.c = map;
    }

    public void c(String str) {
        this.b = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Result{code='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", message='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", item='");
        HashMap<String, String> map = this.c;
        sb.append(map != null ? map.toString() : null);
        sb.append('\'');
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
