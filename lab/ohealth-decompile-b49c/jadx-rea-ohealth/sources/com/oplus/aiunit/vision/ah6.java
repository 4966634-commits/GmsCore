package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class ah6 implements dbo<DocumentData> {
    public static final ah6 a = new ah6();
    public static final JsonReader.a b = JsonReader.a.a("t", "f", CmcdData.STREAMING_FORMAT_SS, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // com.oplus.aiunit.vision.dbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData a(JsonReader jsonReader, float f) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.B();
        DocumentData.Justification justification2 = justification;
        String strL0 = null;
        String strL02 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        float fY4 = 0.0f;
        int iF0 = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zW = true;
        while (jsonReader.T()) {
            switch (jsonReader.p0(b)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    strL02 = jsonReader.l0();
                    break;
                case 2:
                    fY = (float) jsonReader.Y();
                    break;
                case 3:
                    int iF02 = jsonReader.f0();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iF02 <= justification2.ordinal() && iF02 >= 0) {
                        justification2 = DocumentData.Justification.values()[iF02];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iF0 = jsonReader.f0();
                    break;
                case 5:
                    fY2 = (float) jsonReader.Y();
                    break;
                case 6:
                    fY3 = (float) jsonReader.Y();
                    break;
                case 7:
                    iD = xia.d(jsonReader);
                    break;
                case 8:
                    iD2 = xia.d(jsonReader);
                    break;
                case 9:
                    fY4 = (float) jsonReader.Y();
                    break;
                case 10:
                    zW = jsonReader.W();
                    break;
                case 11:
                    jsonReader.v();
                    PointF pointF3 = new PointF(((float) jsonReader.Y()) * f, ((float) jsonReader.Y()) * f);
                    jsonReader.C();
                    pointF = pointF3;
                    break;
                case 12:
                    jsonReader.v();
                    PointF pointF4 = new PointF(((float) jsonReader.Y()) * f, ((float) jsonReader.Y()) * f);
                    jsonReader.C();
                    pointF2 = pointF4;
                    break;
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        jsonReader.S();
        return new DocumentData(strL0, strL02, fY, justification2, iF0, fY2, fY3, iD, iD2, fY4, zW, pointF, pointF2);
    }
}
