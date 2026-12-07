package com.badlogic.gdx.graphics;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.ygl;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.InflaterInputStream;

/* loaded from: classes9.dex */
public class b {

    public static class a {
        public static final byte[] a = new byte[32000];
        public static final byte[] b = new byte[32000];

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0059: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:16:0x0059 */
        public static Pixmap a(rm7 rm7Var) throws Throwable {
            Exception e;
            Closeable closeable;
            Closeable closeable2 = null;
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new InflaterInputStream(new BufferedInputStream(rm7Var.m())));
                    try {
                        Pixmap pixmap = new Pixmap(dataInputStream.readInt(), dataInputStream.readInt(), Pixmap.Format.fromGdx2DPixmapFormat(dataInputStream.readInt()));
                        ByteBuffer byteBufferS = pixmap.s();
                        byteBufferS.position(0);
                        byteBufferS.limit(byteBufferS.capacity());
                        synchronized (b) {
                            while (true) {
                                try {
                                    byte[] bArr = b;
                                    int i = dataInputStream.read(bArr);
                                    if (i > 0) {
                                        byteBufferS.put(bArr, 0, i);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        byteBufferS.position(0);
                        byteBufferS.limit(byteBufferS.capacity());
                        ygl.a(dataInputStream);
                        return pixmap;
                    } catch (Exception e2) {
                        e = e2;
                        throw new GdxRuntimeException("Couldn't read Pixmap from file '" + rm7Var + "'", e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = closeable;
                    ygl.a(closeable2);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                ygl.a(closeable2);
                throw th;
            }
        }
    }

    public static Pixmap a(rm7 rm7Var) {
        return a.a(rm7Var);
    }
}
