package io.protostuff;

import com.oplus.aiunit.vision.jy0;
import com.oplus.aiunit.vision.spl;
import com.oplus.aiunit.vision.tva;
import com.oplus.aiunit.vision.wzp;
import com.oplus.aiunit.vision.zgl;
import java.io.IOException;

/* loaded from: classes12.dex */
public enum WriteSink {
    BUFFERED { // from class: io.protostuff.WriteSink.1
        @Override // io.protostuff.WriteSink
        public tva drain(wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByte(byte b, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByteArray(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
            if (i2 == 0) {
                return tvaVar;
            }
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByteArrayB64(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
            return jy0.a(bArr, i, i2, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt16(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt16LE(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt32(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt32LE(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt64(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt64LE(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrAscii(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.e(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromDouble(double d, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.f(d, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromFloat(float f, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.g(f, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromInt(int i, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.h(i, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromLong(long j, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.i(j, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.l(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.m(charSequence, z, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8VarDelimited(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return spl.p(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeVarInt32(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeVarInt64(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }
    },
    STREAMED { // from class: io.protostuff.WriteSink.2
        @Override // io.protostuff.WriteSink
        public tva drain(wzp wzpVar, tva tvaVar) throws IOException {
            byte[] bArr = tvaVar.a;
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByte(byte b, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByteArray(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
            if (i2 == 0) {
                return tvaVar;
            }
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeByteArrayB64(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
            return jy0.b(bArr, i, i2, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt16(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt16LE(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt32(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt32LE(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt64(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeInt64LE(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrAscii(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.a(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromDouble(double d, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.b(d, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromFloat(float f, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.c(f, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromInt(int i, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.d(i, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrFromLong(long j, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.e(j, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.f(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.g(charSequence, z, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeStrUTF8VarDelimited(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
            return zgl.j(charSequence, wzpVar, tvaVar);
        }

        @Override // io.protostuff.WriteSink
        public tva writeVarInt32(int i, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public tva writeVarInt64(long j, wzp wzpVar, tva tvaVar) throws IOException {
            throw null;
        }
    };

    public abstract tva drain(wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeByte(byte b, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeByteArray(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException;

    public final tva writeByteArray(byte[] bArr, wzp wzpVar, tva tvaVar) throws IOException {
        return writeByteArray(bArr, 0, bArr.length, wzpVar, tvaVar);
    }

    public abstract tva writeByteArrayB64(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException;

    public final tva writeByteArrayB64(byte[] bArr, wzp wzpVar, tva tvaVar) throws IOException {
        return writeByteArrayB64(bArr, 0, bArr.length, wzpVar, tvaVar);
    }

    public final tva writeDouble(double d, wzp wzpVar, tva tvaVar) throws IOException {
        return writeInt64(Double.doubleToRawLongBits(d), wzpVar, tvaVar);
    }

    public final tva writeDoubleLE(double d, wzp wzpVar, tva tvaVar) throws IOException {
        return writeInt64LE(Double.doubleToRawLongBits(d), wzpVar, tvaVar);
    }

    public final tva writeFloat(float f, wzp wzpVar, tva tvaVar) throws IOException {
        return writeInt32(Float.floatToRawIntBits(f), wzpVar, tvaVar);
    }

    public final tva writeFloatLE(float f, wzp wzpVar, tva tvaVar) throws IOException {
        return writeInt32LE(Float.floatToRawIntBits(f), wzpVar, tvaVar);
    }

    public abstract tva writeInt16(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeInt16LE(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeInt32(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeInt32LE(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeInt64(long j, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeInt64LE(long j, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrAscii(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrFromDouble(double d, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrFromFloat(float f, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrFromInt(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrFromLong(long j, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrUTF8(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeStrUTF8VarDelimited(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeVarInt32(int i, wzp wzpVar, tva tvaVar) throws IOException;

    public abstract tva writeVarInt64(long j, wzp wzpVar, tva tvaVar) throws IOException;
}
