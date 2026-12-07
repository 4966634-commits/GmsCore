package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.dc6;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class Gdx2DPixmap implements dc6 {
    public long i;
    public int j;
    public int k;
    public int l;
    public ByteBuffer m;
    public long[] n;

    public Gdx2DPixmap(byte[] bArr, int i, int i2, int i3) throws IOException {
        long[] jArr = new long[4];
        this.n = jArr;
        ByteBuffer byteBufferLoad = load(jArr, bArr, i, i2);
        this.m = byteBufferLoad;
        if (byteBufferLoad == null) {
            throw new IOException("Error loading pixmap: " + getFailureReason());
        }
        long[] jArr2 = this.n;
        this.i = jArr2[0];
        this.j = (int) jArr2[1];
        this.k = (int) jArr2[2];
        int i4 = (int) jArr2[3];
        this.l = i4;
        if (i3 == 0 || i3 == i4) {
            return;
        }
        h(i3);
    }

    private static native void clear(long j, int i);

    private static native void drawPixmap(long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    private static native void free(long j);

    public static native String getFailureReason();

    private static native ByteBuffer load(long[] jArr, byte[] bArr, int i, int i2);

    private static native ByteBuffer newPixmap(long[] jArr, int i, int i2, int i3);

    public static String p(int i) {
        switch (i) {
            case 1:
                return "alpha";
            case 2:
                return "luminance alpha";
            case 3:
                return "rgb888";
            case 4:
                return "rgba8888";
            case 5:
                return "rgb565";
            case 6:
                return "rgba4444";
            default:
                return "unknown";
        }
    }

    private static native void setBlend(long j, int i);

    public static int x(int i) {
        switch (i) {
            case 1:
                return 6406;
            case 2:
                return 6410;
            case 3:
            case 5:
                return 6407;
            case 4:
            case 6:
                return 6408;
            default:
                throw new GdxRuntimeException("unknown format: " + i);
        }
    }

    public static int y(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 5121;
            case 5:
                return 33635;
            case 6:
                return 32819;
            default:
                throw new GdxRuntimeException("unknown format: " + i);
        }
    }

    public void b(int i) {
        clear(this.i, i);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        free(this.i);
    }

    public final void h(int i) {
        Gdx2DPixmap gdx2DPixmap = new Gdx2DPixmap(this.j, this.k, i);
        gdx2DPixmap.w(0);
        gdx2DPixmap.m(this, 0, 0, 0, 0, this.j, this.k);
        dispose();
        this.i = gdx2DPixmap.i;
        this.l = gdx2DPixmap.l;
        this.k = gdx2DPixmap.k;
        this.n = gdx2DPixmap.n;
        this.m = gdx2DPixmap.m;
        this.j = gdx2DPixmap.j;
    }

    public void m(Gdx2DPixmap gdx2DPixmap, int i, int i2, int i3, int i4, int i5, int i6) {
        drawPixmap(gdx2DPixmap.i, this.i, i, i2, i5, i6, i3, i4, i5, i6);
    }

    public void n(Gdx2DPixmap gdx2DPixmap, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        drawPixmap(gdx2DPixmap.i, this.i, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public int o() {
        return this.l;
    }

    public int q() {
        return r();
    }

    public int r() {
        return x(this.l);
    }

    public int s() {
        return y(this.l);
    }

    public int t() {
        return this.k;
    }

    public ByteBuffer u() {
        return this.m;
    }

    public int v() {
        return this.j;
    }

    public void w(int i) {
        setBlend(this.i, i);
    }

    public Gdx2DPixmap(int i, int i2, int i3) throws GdxRuntimeException {
        long[] jArr = new long[4];
        this.n = jArr;
        ByteBuffer byteBufferNewPixmap = newPixmap(jArr, i, i2, i3);
        this.m = byteBufferNewPixmap;
        if (byteBufferNewPixmap != null) {
            long[] jArr2 = this.n;
            this.i = jArr2[0];
            this.j = (int) jArr2[1];
            this.k = (int) jArr2[2];
            this.l = (int) jArr2[3];
            return;
        }
        throw new GdxRuntimeException("Unable to allocate memory for pixmap: " + i + "x" + i2 + Consistents.SPLIT_DOS + p(i3));
    }
}
