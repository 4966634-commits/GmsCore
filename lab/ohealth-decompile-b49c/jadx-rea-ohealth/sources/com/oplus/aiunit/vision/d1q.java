package com.oplus.aiunit.vision;

import android.util.Xml;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public class d1q {
    public static xop a(File file) {
        int next;
        xop xopVar = new xop();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
            do {
                next = xmlPullParserNewPullParser.next();
                if (next == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("file".equals(name)) {
                        xopVar.b(xmlPullParserNewPullParser.nextText());
                    } else if ("version".equals(name)) {
                        xopVar.d(xmlPullParserNewPullParser.nextText());
                    } else if ("wf_unique".equals(name)) {
                        xopVar.e(xmlPullParserNewPullParser.nextText());
                    } else if (DBThirdSportImportRecord.FILE_TYPE.equals(name)) {
                        xopVar.c(Integer.valueOf(xmlPullParserNewPullParser.nextText()).intValue());
                    }
                }
            } while (next != 1);
            return xopVar;
        } catch (IOException e) {
            hnp.g("XmlUtil", "[getXmlWfFileName] IOException " + e.toString());
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            hnp.g("XmlUtil", "[getXmlWfFileName] ArrayIndexOutOfBoundsException " + e2.toString());
            return null;
        } catch (NullPointerException e3) {
            hnp.g("XmlUtil", "[getXmlWfFileName] NullPointerException " + e3.toString());
            return null;
        } catch (NumberFormatException e4) {
            hnp.g("XmlUtil", "[getXmlWfFileName] NumberFormatException " + e4.toString());
            return null;
        } catch (XmlPullParserException e5) {
            hnp.g("XmlUtil", "[getXmlWfFileName] XmlPullParserException " + e5.toString());
            return null;
        }
    }
}
