package com.google.android.gms.internal.wear_companion;

import android.util.Xml;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class zzfgc {
    public static final int zza = 0;
    public static final int zzb = 1;
    public static final int zzc = 2;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r2.getName().equalsIgnoreCase("characteristic") != false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[PHI: r5
  0x002a: PHI (r5v2 ??) = (r5v1 ??), (r5v1 ??), (r5v4 ??), (r5v4 ??), (r5v1 ??), (r5v1 ??) binds: [B:8:0x0020, B:27:0x006a, B:34:0x00a0, B:36:0x00ac, B:12:0x0028, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EapAkaResult zza(String str) {
        EapAkaResult eapAkaResult = new EapAkaResult();
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            int eventType = xmlPullParserNewPullParser.getEventType();
            boolean z = false;
            ?? r5 = 0;
            while (eventType != 1 && !z) {
                if (eventType == 0) {
                    z = false;
                } else if (eventType != 2) {
                    if (eventType == 3) {
                    }
                    z = false;
                } else {
                    String name = xmlPullParserNewPullParser.getName();
                    if (name.equalsIgnoreCase("characteristic")) {
                        if (xmlPullParserNewPullParser.getAttributeValue(null, "type").equals("TOKEN")) {
                            z = false;
                            r5 = 2;
                        } else {
                            if (xmlPullParserNewPullParser.getAttributeValue(null, "type").equals("EAP-AKA")) {
                                z = false;
                                r5 = 1;
                            }
                            z = false;
                            r5 = z;
                        }
                    } else if (name.equalsIgnoreCase("parm")) {
                        r5 = r5;
                        if (r5 == 1) {
                            if (xmlPullParserNewPullParser.getAttributeValue(null, "name").equals(zzfjs.zzag)) {
                                eapAkaResult.setAkaChallenge(xmlPullParserNewPullParser.getAttributeValue(null, "value"));
                                OdsaLog.d("TS43EapAkaResponseXmlParser - aka challenge : " + eapAkaResult.getAkaChallenge());
                                z = true;
                                r5 = z;
                            } else {
                                r5 = 1;
                            }
                        }
                        if (r5 == 2 && xmlPullParserNewPullParser.getAttributeValue(null, "name").equals(zzfjs.zzad)) {
                            eapAkaResult.setAccessToken(xmlPullParserNewPullParser.getAttributeValue(null, "value"));
                            OdsaLog.d("TS43EapAkaResponseXmlParser - token : " + eapAkaResult.getAccessToken());
                            z = true;
                        }
                    }
                }
                eventType = xmlPullParserNewPullParser.next();
                r5 = r5;
            }
            return eapAkaResult;
        } catch (IOException unused) {
            OdsaLog.d("IOException");
            return null;
        } catch (XmlPullParserException unused2) {
            OdsaLog.d("XmlPullParserException");
            return null;
        }
    }
}
