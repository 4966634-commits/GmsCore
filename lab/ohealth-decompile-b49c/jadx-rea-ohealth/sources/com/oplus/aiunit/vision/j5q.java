package com.oplus.aiunit.vision;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class j5q {
    public Queue a;
    public int b;
    public boolean c;

    public j5q(List list, int i) {
        this.c = false;
        this.a = new LinkedList(list);
        this.b = i;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public byte[] b() {
        return (byte[]) this.a.poll();
    }

    public boolean c() {
        return this.a.isEmpty();
    }

    public String toString() {
        return "A5OtaFileBlock{frames=" + this.a + ", dataLenght=" + this.b + ", fileEnd=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public j5q(boolean z) {
        this.c = false;
        this.a = new LinkedList();
        this.c = z;
    }
}
