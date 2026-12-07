package com.badlogic.gdx.graphics.glutils;

import androidx.work.Data;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.glutils.ETC1;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.vc4;
import com.oplus.aiunit.vision.ygl;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.zip.GZIPInputStream;

/* loaded from: classes9.dex */
public class b implements TextureData, vc4 {
    public rm7 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j;
    public int k;
    public int l;
    public int m;
    public ByteBuffer n;
    public boolean o;

    public b(rm7 rm7Var, boolean z) {
        this.a = rm7Var;
        this.o = z;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean a() {
        return this.n != null;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void c(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if (this.n == null) {
            throw new GdxRuntimeException("Call prepare() before calling consumeCompressedData()");
        }
        IntBuffer intBufferF = BufferUtils.f(16);
        int i13 = this.b;
        int i14 = 1;
        if (i13 != 0 && this.d != 0) {
            z = false;
        } else {
            if (i13 + this.d != 0) {
                throw new GdxRuntimeException("either both or none of glType, glFormat must be zero");
            }
            z = true;
        }
        if (this.h > 0) {
            i3 = 3553;
            i2 = 2;
        } else {
            i2 = 1;
            i3 = 4660;
        }
        if (this.i > 0) {
            i2 = 3;
            i3 = 4660;
        }
        int i15 = this.k;
        if (i15 == 6) {
            if (i2 != 2) {
                throw new GdxRuntimeException("cube map needs 2D faces");
            }
            i3 = 34067;
        } else if (i15 != 1) {
            throw new GdxRuntimeException("numberOfFaces must be either 1 or 6");
        }
        if (this.j > 0) {
            if (i3 != 4660 && i3 != 3553) {
                throw new GdxRuntimeException("No API for 3D and cube arrays yet");
            }
            i2++;
            i3 = 4660;
        }
        if (i3 == 4660) {
            throw new GdxRuntimeException("Unsupported texture format (only 2D texture are supported in LibGdx for the time being)");
        }
        int i16 = 34069;
        if (i15 != 6 || i == 34067) {
            if (i15 != 6 || i != 34067) {
                if (i != i3 && (34069 > i || i > 34074 || i != 3553)) {
                    throw new GdxRuntimeException("Invalid target requested : 0x" + Integer.toHexString(i) + ", expecting : 0x" + Integer.toHexString(i3));
                }
                i16 = i;
            }
            i4 = -1;
        } else {
            if (34069 > i || i > 34074) {
                throw new GdxRuntimeException("You must specify either GL_TEXTURE_CUBE_MAP to bind all 6 faces of the cube or the requested face GL_TEXTURE_CUBE_MAP_POSITIVE_X and followings.");
            }
            i4 = i - 34069;
        }
        ec8.g.H(3317, intBufferF);
        int i17 = intBufferF.get(0);
        int i18 = 4;
        if (i17 != 4) {
            ec8.g.h(3317, 4);
        }
        int i19 = this.e;
        int i20 = this.d;
        int i21 = this.m;
        int i22 = 0;
        while (i22 < this.l) {
            int iMax = Math.max(i14, this.g >> i22);
            int i23 = i18;
            int iMax2 = Math.max(i14, this.h >> i22);
            Math.max(i14, this.i >> i22);
            this.n.position(i21);
            int i24 = this.n.getInt();
            int i25 = (i24 + 3) & (-4);
            i21 += 4;
            int i26 = 0;
            while (i26 < this.k) {
                this.n.position(i21);
                i21 += i25;
                if (i4 == -1 || i4 == i26) {
                    ByteBuffer byteBufferSlice = this.n.slice();
                    byteBufferSlice.limit(i25);
                    i5 = i4;
                    if (i2 != 1 && i2 == 2) {
                        int i27 = this.j;
                        if (i27 > 0) {
                            iMax2 = i27;
                        }
                        if (z) {
                            if (i19 == ETC1.b) {
                                z2 = z;
                                if (ec8.b.a("GL_OES_compressed_ETC1_RGB8_texture")) {
                                    i10 = i22;
                                    i12 = i24;
                                    i7 = iMax2;
                                    i8 = iMax;
                                    i9 = i19;
                                    ec8.g.i(i16 + i26, i10, i9, i8, i7, 0, i12, byteBufferSlice);
                                } else {
                                    Pixmap pixmapA = ETC1.a(new ETC1.a(iMax, iMax2, byteBufferSlice, 0), Pixmap.Format.RGB888);
                                    i10 = i22;
                                    ec8.g.t(i16 + i26, i10, pixmapA.p(), pixmapA.t(), pixmapA.r(), 0, pixmapA.o(), pixmapA.q(), pixmapA.s());
                                    pixmapA.dispose();
                                    i6 = i24;
                                    i7 = iMax2;
                                    i8 = iMax;
                                    i9 = i19;
                                    i11 = i20;
                                }
                            } else {
                                z2 = z;
                                i12 = i24;
                                i7 = iMax2;
                                i8 = iMax;
                                i9 = i19;
                                i10 = i22;
                                ec8.g.i(i16 + i26, i10, i9, i8, i7, 0, i12, byteBufferSlice);
                            }
                            i6 = i12;
                            i11 = i20;
                        } else {
                            z2 = z;
                            i6 = i24;
                            i7 = iMax2;
                            i8 = iMax;
                            i9 = i19;
                            i10 = i22;
                            i11 = i20;
                            ec8.g.t(i16 + i26, i10, i9, i8, i7, 0, i11, this.b, byteBufferSlice);
                        }
                        iMax2 = i7;
                    }
                    i26++;
                    i24 = i6;
                    i22 = i10;
                    i19 = i9;
                    iMax = i8;
                    i20 = i11;
                    i4 = i5;
                    z = z2;
                } else {
                    i5 = i4;
                }
                z2 = z;
                i6 = i24;
                i8 = iMax;
                i9 = i19;
                i11 = i20;
                i10 = i22;
                i26++;
                i24 = i6;
                i22 = i10;
                i19 = i9;
                iMax = i8;
                i20 = i11;
                i4 = i5;
                z = z2;
            }
            i22++;
            i18 = i23;
            z = z;
            i14 = 1;
        }
        if (i17 != i18) {
            ec8.g.h(3317, i17);
        }
        if (f()) {
            ec8.g.L(i16);
        }
        h();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.oplus.aiunit.vision.vc4
    public void e() {
        c(34067);
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.o;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        throw new GdxRuntimeException("This TextureData implementation directly handles texture formats.");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.h;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.g;
    }

    public void h() {
        ByteBuffer byteBuffer = this.n;
        if (byteBuffer != null) {
            BufferUtils.b(byteBuffer);
        }
        this.n = null;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void prepare() throws Throwable {
        DataInputStream dataInputStream;
        if (this.n != null) {
            throw new GdxRuntimeException("Already prepared");
        }
        rm7 rm7Var = this.a;
        if (rm7Var == null) {
            throw new GdxRuntimeException("Need a file to load from");
        }
        if (rm7Var.g().endsWith(".zktx")) {
            byte[] bArr = new byte[Data.MAX_DATA_BYTES];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(this.a.m())));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.n = BufferUtils.g(dataInputStream.readInt());
                while (true) {
                    int i = dataInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        this.n.put(bArr, 0, i);
                    }
                }
                this.n.position(0);
                ByteBuffer byteBuffer = this.n;
                byteBuffer.limit(byteBuffer.capacity());
                ygl.a(dataInputStream);
            } catch (Exception e2) {
                e = e2;
                dataInputStream2 = dataInputStream;
                throw new GdxRuntimeException("Couldn't load zktx file '" + this.a + "'", e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                ygl.a(dataInputStream2);
                throw th;
            }
        } else {
            this.n = ByteBuffer.wrap(this.a.n());
        }
        if (this.n.get() != -85) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 75) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 84) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 88) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 32) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 49) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 49) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != -69) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 13) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 10) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 26) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.n.get() != 10) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        int i2 = this.n.getInt();
        if (i2 != 67305985 && i2 != 16909060) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (i2 != 67305985) {
            ByteBuffer byteBuffer2 = this.n;
            ByteOrder byteOrderOrder = byteBuffer2.order();
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            if (byteOrderOrder == byteOrder) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer2.order(byteOrder);
        }
        this.b = this.n.getInt();
        this.c = this.n.getInt();
        this.d = this.n.getInt();
        this.e = this.n.getInt();
        this.f = this.n.getInt();
        this.g = this.n.getInt();
        this.h = this.n.getInt();
        this.i = this.n.getInt();
        this.j = this.n.getInt();
        this.k = this.n.getInt();
        int i3 = this.n.getInt();
        this.l = i3;
        if (i3 == 0) {
            this.l = 1;
            this.o = true;
        }
        this.m = this.n.position() + this.n.getInt();
        if (this.n.isDirect()) {
            return;
        }
        int i4 = this.m;
        for (int i5 = 0; i5 < this.l; i5++) {
            i4 += (((this.n.getInt(i4) + 3) & (-4)) * this.k) + 4;
        }
        this.n.limit(i4);
        this.n.position(0);
        ByteBuffer byteBufferG = BufferUtils.g(i4);
        byteBufferG.order(this.n.order());
        byteBufferG.put(this.n);
        this.n = byteBufferG;
    }
}
