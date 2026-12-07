package com.oplus.aiunit.vision;

import java.util.Enumeration;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes6.dex */
public class b7b extends XmlPullParserFactory {
    public static boolean a = true;

    @Override // org.xmlpull.v1.XmlPullParserFactory
    public XmlPullParser newPullParser() throws XmlPullParserException {
        kf0.a bVar;
        if (a) {
            try {
                bVar = new kf0.b();
            } catch (Exception unused) {
                a = false;
            }
        } else {
            bVar = null;
        }
        if (bVar == null) {
            bVar = new kf0.a();
        }
        Enumeration enumerationKeys = this.features.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            Boolean bool = (Boolean) this.features.get(str);
            if (bool != null && bool.booleanValue()) {
                bVar.setFeature(str, true);
            }
        }
        return bVar;
    }

    @Override // org.xmlpull.v1.XmlPullParserFactory
    public e1q newSerializer() throws XmlPullParserException {
        return new lf0.a();
    }
}
