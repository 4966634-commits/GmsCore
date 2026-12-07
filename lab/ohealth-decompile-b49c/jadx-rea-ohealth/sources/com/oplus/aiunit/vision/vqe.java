package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import java.io.BufferedReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class vqe extends aim<uqe, a> {
    public a b;
    public jp6 c;

    public static class a extends ro0<uqe> {
        public String b = "i ";
        public int c = 1024;
        public String[] d = {"png", "PNG", "jpeg", "JPEG", "jpg", "JPG", "cim", "CIM", "etc1", "ETC1", "ktx", "KTX", "zktx", "ZKTX"};
    }

    public vqe(um7 um7Var) {
        super(um7Var);
        this.b = new a();
        this.c = new jp6();
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) throws IOException {
        String strG;
        String[] strArr;
        if (aVar == null) {
            aVar = this.b;
        }
        try {
            BufferedReader bufferedReaderQ = rm7Var.q(aVar.c);
            while (true) {
                String line = bufferedReaderQ.readLine();
                if (line == null) {
                    strG = null;
                    break;
                }
                if (line.startsWith(aVar.b)) {
                    strG = line.substring(aVar.b.length());
                    break;
                }
            }
            bufferedReaderQ.close();
            if (strG == null && (strArr = aVar.d) != null) {
                for (String str2 : strArr) {
                    rm7 rm7VarS = rm7Var.s(rm7Var.h().concat("." + str2));
                    if (rm7VarS.c()) {
                        strG = rm7VarS.g();
                    }
                }
            }
            if (strG == null) {
                return null;
            }
            bn0<oo0> bn0Var = new bn0<>(1);
            bn0Var.a(new oo0(rm7Var.s(strG), Texture.class));
            return bn0Var;
        } catch (IOException e) {
            throw new GdxRuntimeException("Error reading " + str, e);
        }
    }

    @Override // com.oplus.aiunit.vision.aim
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public uqe c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        return f(new e9n((Texture) to0Var.o(to0Var.t(str).first())), rm7Var);
    }

    public uqe f(e9n e9nVar, rm7 rm7Var) {
        String line;
        BufferedReader bufferedReaderQ = rm7Var.q(256);
        do {
            try {
                try {
                    line = bufferedReaderQ.readLine();
                    if (line == null) {
                        ygl.a(bufferedReaderQ);
                        throw new GdxRuntimeException("Polygon shape not found: " + rm7Var);
                    }
                } catch (IOException e) {
                    throw new GdxRuntimeException("Error reading polygon shape file: " + rm7Var, e);
                }
            } catch (Throwable th) {
                ygl.a(bufferedReaderQ);
                throw th;
            }
        } while (!line.startsWith(CmcdData.STREAMING_FORMAT_SS));
        String[] strArrSplit = line.substring(1).trim().split(Consistents.CONTACT_DOS);
        int length = strArrSplit.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = Float.parseFloat(strArrSplit[i]);
        }
        uqe uqeVar = new uqe(e9nVar, fArr, this.c.c(fArr).f());
        ygl.a(bufferedReaderQ);
        return uqeVar;
    }
}
