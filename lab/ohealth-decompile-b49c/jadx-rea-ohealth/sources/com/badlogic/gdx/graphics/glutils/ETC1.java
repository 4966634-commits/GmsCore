package com.badlogic.gdx.graphics.glutils;

import androidx.work.Data;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.mib;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.ygl;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.GZIPInputStream;

/* loaded from: classes9.dex */
public class ETC1 {
    public static int a = 16;
    public static int b = 36196;

    public static Pixmap a(a aVar, Pixmap.Format format) {
        int widthPKM;
        int i;
        int heightPKM;
        if (aVar.h()) {
            widthPKM = getWidthPKM(aVar.k, 0);
            heightPKM = getHeightPKM(aVar.k, 0);
            i = 16;
        } else {
            widthPKM = aVar.i;
            i = 0;
            heightPKM = aVar.j;
        }
        int i2 = widthPKM;
        int iB = b(format);
        Pixmap pixmap = new Pixmap(i2, heightPKM, format);
        decodeImage(aVar.k, i, pixmap.s(), 0, i2, heightPKM, iB);
        return pixmap;
    }

    public static int b(Pixmap.Format format) {
        if (format == Pixmap.Format.RGB565) {
            return 2;
        }
        if (format == Pixmap.Format.RGB888) {
            return 3;
        }
        throw new GdxRuntimeException("Can only handle RGB565 or RGB888 images");
    }

    private static native void decodeImage(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, int i4, int i5);

    public static native int getHeightPKM(ByteBuffer byteBuffer, int i);

    public static native int getWidthPKM(ByteBuffer byteBuffer, int i);

    public static native boolean isValidPKM(ByteBuffer byteBuffer, int i);

    public static final class a implements dc6 {
        public final int i;
        public final int j;
        public final ByteBuffer k;
        public final int l;

        public a(int i, int i2, ByteBuffer byteBuffer, int i3) {
            this.i = i;
            this.j = i2;
            this.k = byteBuffer;
            this.l = i3;
            b();
        }

        public final void b() {
            if (mib.i(this.i) && mib.i(this.j)) {
                return;
            }
            System.out.println("ETC1Data warning: non-power-of-two ETC1 textures may crash the driver of PowerVR GPUs");
        }

        @Override // com.oplus.aiunit.vision.dc6
        public void dispose() {
            BufferUtils.b(this.k);
        }

        public boolean h() {
            return this.l == 16;
        }

        public String toString() {
            if (!h()) {
                return "raw [" + this.i + "x" + this.j + "], compressed: " + (this.k.capacity() - ETC1.a);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ETC1.isValidPKM(this.k, 0) ? "valid" : "invalid");
            sb.append(" pkm [");
            sb.append(ETC1.getWidthPKM(this.k, 0));
            sb.append("x");
            sb.append(ETC1.getHeightPKM(this.k, 0));
            sb.append("], compressed: ");
            sb.append(this.k.capacity() - ETC1.a);
            return sb.toString();
        }

        public a(rm7 rm7Var) throws Throwable {
            DataInputStream dataInputStream;
            byte[] bArr = new byte[Data.MAX_DATA_BYTES];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(rm7Var.m())));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.k = BufferUtils.g(dataInputStream.readInt());
                while (true) {
                    int i = dataInputStream.read(bArr);
                    if (i != -1) {
                        this.k.put(bArr, 0, i);
                    } else {
                        this.k.position(0);
                        ByteBuffer byteBuffer = this.k;
                        byteBuffer.limit(byteBuffer.capacity());
                        ygl.a(dataInputStream);
                        this.i = ETC1.getWidthPKM(this.k, 0);
                        this.j = ETC1.getHeightPKM(this.k, 0);
                        int i2 = ETC1.a;
                        this.l = i2;
                        this.k.position(i2);
                        b();
                        return;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                dataInputStream2 = dataInputStream;
                throw new GdxRuntimeException("Couldn't load pkm file '" + rm7Var + "'", e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                ygl.a(dataInputStream2);
                throw th;
            }
        }
    }
}
