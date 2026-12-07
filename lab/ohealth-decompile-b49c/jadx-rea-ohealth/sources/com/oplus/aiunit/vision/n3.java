package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATLanguage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class n3 extends p2 {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;

    public n3(byte[] bArr) {
        super(bArr);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.e = j(byteBufferOrder.get());
            this.f = k(byteBufferOrder.getShort());
            this.g = k(byteBufferOrder.getShort());
            this.h = j(byteBufferOrder.get());
            this.i = j(byteBufferOrder.get());
            this.j = byteBufferOrder.getInt();
            l(byteBufferOrder.getInt());
        } catch (Exception unused) {
        }
    }

    public final void l(int i) {
        this.k = new ArrayList();
        if (o5q.i(i, 0)) {
            this.k.add(ATLanguage.English);
        }
        if (o5q.i(i, 1)) {
            this.k.add(ATLanguage.ChineseCN);
        }
        if (o5q.i(i, 2)) {
            this.k.add(ATLanguage.ChineseTW);
        }
        if (o5q.i(i, 3)) {
            this.k.add(ATLanguage.Japanese);
        }
        if (o5q.i(i, 4)) {
            this.k.add(ATLanguage.Korean);
        }
    }

    public String toString() {
        return "ATImageInfo{flag=" + this.e + ", horizontalPx=" + this.f + ", verticalPx=" + this.g + ", color=" + this.h + ", algorithm=" + this.i + ", imageSize=" + this.j + ", languages=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }
}
