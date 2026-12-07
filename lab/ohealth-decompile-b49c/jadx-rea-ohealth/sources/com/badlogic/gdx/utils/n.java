package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.JsonValue;
import com.oplus.aiunit.vision.fb1;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.ygl;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UShort;

/* loaded from: classes9.dex */
public class n implements fb1 {
    public boolean a = true;

    @Override // com.oplus.aiunit.vision.fb1
    public JsonValue a(rm7 rm7Var) {
        try {
            return d(rm7Var.l(8192));
        } catch (Exception e) {
            throw new SerializationException("Error parsing file: " + rm7Var, e);
        }
    }

    public JsonValue b(DataInputStream dataInputStream) throws IOException {
        try {
            return c(dataInputStream, dataInputStream.readByte());
        } finally {
            ygl.a(dataInputStream);
        }
    }

    public JsonValue c(DataInputStream dataInputStream, byte b) throws IOException {
        if (b == 91) {
            return e(dataInputStream);
        }
        if (b == 123) {
            return g(dataInputStream);
        }
        if (b == 90) {
            return new JsonValue(JsonValue.ValueType.nullValue);
        }
        if (b == 84) {
            return new JsonValue(true);
        }
        if (b == 70) {
            return new JsonValue(false);
        }
        if (b != 66 && b != 85) {
            if (b == 105) {
                return new JsonValue(this.a ? dataInputStream.readShort() : dataInputStream.readByte());
            }
            if (b == 73) {
                return new JsonValue(this.a ? dataInputStream.readInt() : dataInputStream.readShort());
            }
            if (b == 108) {
                return new JsonValue(dataInputStream.readInt());
            }
            if (b == 76) {
                return new JsonValue(dataInputStream.readLong());
            }
            if (b == 100) {
                return new JsonValue(dataInputStream.readFloat());
            }
            if (b == 68) {
                return new JsonValue(dataInputStream.readDouble());
            }
            if (b == 115 || b == 83) {
                return new JsonValue(j(dataInputStream, b));
            }
            if (b == 97 || b == 65) {
                return f(dataInputStream, b);
            }
            if (b == 67) {
                return new JsonValue(dataInputStream.readChar());
            }
            throw new GdxRuntimeException("Unrecognized data type");
        }
        return new JsonValue(m(dataInputStream));
    }

    public JsonValue d(InputStream inputStream) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            try {
                dataInputStream = new DataInputStream(inputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            JsonValue jsonValueB = b(dataInputStream);
            ygl.a(dataInputStream);
            return jsonValueB;
        } catch (IOException e2) {
            e = e2;
            throw new SerializationException(e);
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            ygl.a(dataInputStream2);
            throw th;
        }
    }

    public JsonValue e(DataInputStream dataInputStream) throws IOException {
        byte b;
        int i;
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        byte b2 = dataInputStream.readByte();
        int i2 = 0;
        if (b2 == 36) {
            b = dataInputStream.readByte();
            b2 = dataInputStream.readByte();
        } else {
            b = 0;
        }
        if (b2 == 35) {
            int i3 = (int) i(dataInputStream, false, -1L);
            if (i3 < 0) {
                throw new GdxRuntimeException("Unrecognized data type");
            }
            if (i3 == 0) {
                return jsonValue;
            }
            i = i3;
            b2 = b == 0 ? dataInputStream.readByte() : b;
        } else {
            i = -1;
        }
        JsonValue jsonValue2 = null;
        while (true) {
            if (dataInputStream.available() > 0 && b2 != 93) {
                JsonValue jsonValueC = c(dataInputStream, b2);
                jsonValueC.p = jsonValue;
                if (jsonValue2 != null) {
                    jsonValueC.r = jsonValue2;
                    jsonValue2.q = jsonValueC;
                } else {
                    jsonValue.n = jsonValueC;
                }
                i2++;
                if (i > 0 && i2 >= i) {
                    jsonValue2 = jsonValueC;
                    break;
                }
                jsonValue2 = jsonValueC;
                b2 = b == 0 ? dataInputStream.readByte() : b;
            } else {
                break;
            }
        }
        jsonValue.s = i2;
        jsonValue.o = jsonValue2;
        return jsonValue;
    }

    public JsonValue f(DataInputStream dataInputStream, byte b) throws IOException {
        byte b2 = dataInputStream.readByte();
        int iN = (int) (b == 65 ? n(dataInputStream) : m(dataInputStream));
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        JsonValue jsonValue2 = null;
        long j = 0;
        while (j < iN) {
            JsonValue jsonValueC = c(dataInputStream, b2);
            jsonValueC.p = jsonValue;
            if (jsonValue2 != null) {
                jsonValue2.q = jsonValueC;
            } else {
                jsonValue.n = jsonValueC;
            }
            j++;
            jsonValue2 = jsonValueC;
        }
        jsonValue.s = iN;
        jsonValue.o = jsonValue2;
        return jsonValue;
    }

    public JsonValue g(DataInputStream dataInputStream) throws IOException {
        byte b;
        int i;
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.object);
        byte b2 = dataInputStream.readByte();
        int i2 = 0;
        if (b2 == 36) {
            b = dataInputStream.readByte();
            b2 = dataInputStream.readByte();
        } else {
            b = 0;
        }
        if (b2 == 35) {
            int i3 = (int) i(dataInputStream, false, -1L);
            if (i3 < 0) {
                throw new GdxRuntimeException("Unrecognized data type");
            }
            if (i3 == 0) {
                return jsonValue;
            }
            i = i3;
            b2 = dataInputStream.readByte();
        } else {
            i = -1;
        }
        JsonValue jsonValue2 = null;
        while (true) {
            if (dataInputStream.available() > 0 && b2 != 125) {
                String strK = k(dataInputStream, true, b2);
                JsonValue jsonValueC = c(dataInputStream, b == 0 ? dataInputStream.readByte() : b);
                jsonValueC.R(strK);
                jsonValueC.p = jsonValue;
                if (jsonValue2 != null) {
                    jsonValueC.r = jsonValue2;
                    jsonValue2.q = jsonValueC;
                } else {
                    jsonValue.n = jsonValueC;
                }
                i2++;
                if (i > 0 && i2 >= i) {
                    jsonValue2 = jsonValueC;
                    break;
                }
                b2 = dataInputStream.readByte();
                jsonValue2 = jsonValueC;
            } else {
                break;
            }
        }
        jsonValue.s = i2;
        jsonValue.o = jsonValue2;
        return jsonValue;
    }

    public long h(DataInputStream dataInputStream, byte b, boolean z, long j) throws IOException {
        if (b == 105) {
            return m(dataInputStream);
        }
        if (b == 73) {
            return o(dataInputStream);
        }
        if (b == 108) {
            return n(dataInputStream);
        }
        if (b == 76) {
            return dataInputStream.readLong();
        }
        if (!z) {
            return j;
        }
        return (dataInputStream.readByte() & 255) | ((b & 255) << 24) | ((dataInputStream.readByte() & 255) << 16) | ((dataInputStream.readByte() & 255) << 8);
    }

    public long i(DataInputStream dataInputStream, boolean z, long j) throws IOException {
        return h(dataInputStream, dataInputStream.readByte(), z, j);
    }

    public String j(DataInputStream dataInputStream, byte b) throws IOException {
        return k(dataInputStream, false, b);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String k(DataInputStream dataInputStream, boolean z, byte b) throws IOException {
        n nVar;
        DataInputStream dataInputStream2;
        long jH = -1;
        if (b == 83) {
            jH = i(dataInputStream, true, -1L);
        } else {
            if (b != 115) {
                if (z) {
                    nVar = this;
                    dataInputStream2 = dataInputStream;
                    jH = nVar.h(dataInputStream2, b, false, -1L);
                }
                if (jH < 0) {
                    return jH > 0 ? nVar.l(dataInputStream2, jH) : "";
                }
                throw new GdxRuntimeException("Unrecognized data type, string expected");
            }
            jH = m(dataInputStream);
        }
        nVar = this;
        dataInputStream2 = dataInputStream;
        if (jH < 0) {
        }
    }

    public String l(DataInputStream dataInputStream, long j) throws IOException {
        byte[] bArr = new byte[(int) j];
        dataInputStream.readFully(bArr);
        return new String(bArr, "UTF-8");
    }

    public short m(DataInputStream dataInputStream) throws IOException {
        return (short) (dataInputStream.readByte() & 255);
    }

    public long n(DataInputStream dataInputStream) throws IOException {
        return dataInputStream.readInt();
    }

    public int o(DataInputStream dataInputStream) throws IOException {
        return dataInputStream.readShort() & UShort.MAX_VALUE;
    }
}
