package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.international.R;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class f8o {
    public static String a(Context context, String str) throws Throwable {
        f2b.c("UserSetRegionItemHelper", "UserSetRegionItemHelper queryData start code=" + str + " context=" + context);
        if (context == null) {
            return str;
        }
        if (RegionUtils.a(str) == RegionUtils.AccountRegion.IN) {
            return context.getString(R.string.app_region_India);
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                XmlResourceParser xml = context.getResources().getXml(R.xml.app_regions);
                while (true) {
                    try {
                        int next = xml.next();
                        if (next == 1) {
                            f2b.o("UserSetRegionItemHelper", "UserSetRegionItemHelper queryData end");
                            xml.close();
                            break;
                        }
                        if (next == 2 && "region".equals(xml.getName())) {
                            String attributeValue = xml.getAttributeValue(null, "id");
                            String attributeValue2 = xml.getAttributeValue(null, "name");
                            if (attributeValue2.startsWith("@")) {
                                attributeValue2 = attributeValue2.replaceFirst("@", "");
                            }
                            int identifier = context.getResources().getIdentifier(attributeValue2, TypedValues.Custom.S_STRING, context.getPackageName());
                            if (identifier != 0) {
                                attributeValue2 = context.getResources().getString(identifier);
                            }
                            if (RegionUtils.b(attributeValue, str)) {
                                f2b.c("UserSetRegionItemHelper", "getCountryNameByCode name=" + attributeValue2 + " id=" + attributeValue + " code=" + str);
                                xml.close();
                                return attributeValue2;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        xmlResourceParser = xml;
                        f2b.v("UserSetRegionItemHelper", e.getMessage());
                        if (xmlResourceParser != null) {
                            xmlResourceParser.close();
                        }
                        return context.getString(R.string.app_other);
                    } catch (Throwable th) {
                        th = th;
                        xmlResourceParser = xml;
                        if (xmlResourceParser != null) {
                            xmlResourceParser.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static List<e8o> b(Context context) throws Throwable {
        XmlResourceParser xml;
        f2b.o("UserSetRegionItemHelper", "UserSetRegionItemHelper queryData start");
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                xml = context.getResources().getXml(R.xml.app_regions);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ArrayList arrayList = new ArrayList(80);
            while (true) {
                int next = xml.next();
                if (next == 1) {
                    f2b.o("UserSetRegionItemHelper", "UserSetRegionItemHelper queryData end");
                    xml.close();
                    return arrayList;
                }
                if (next == 2 && "region".equals(xml.getName())) {
                    String attributeValue = xml.getAttributeValue(null, "id");
                    String attributeValue2 = xml.getAttributeValue(null, "name");
                    String attributeValue3 = xml.getAttributeValue(null, "code");
                    String str = "";
                    if (attributeValue2.startsWith("@")) {
                        attributeValue2 = attributeValue2.replaceFirst("@", "");
                    }
                    int identifier = context.getResources().getIdentifier(attributeValue2, TypedValues.Custom.S_STRING, context.getPackageName());
                    if (identifier != 0) {
                        attributeValue2 = context.getResources().getString(identifier);
                    }
                    if (!AbstractJsonLexerKt.NULL.equalsIgnoreCase(attributeValue3) && !TextUtils.isEmpty(attributeValue3)) {
                        str = "+" + attributeValue3.replace(".0", "");
                    }
                    arrayList.add(new e8o(attributeValue2, attributeValue, str));
                    f2b.c("UserSetRegionItemHelper", "UserSetRegionItemHelper code " + str);
                }
            }
        } catch (Exception e2) {
            e = e2;
            xmlResourceParser = xml;
            f2b.v("UserSetRegionItemHelper", e.getMessage());
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            return new ArrayList();
        } catch (Throwable th2) {
            th = th2;
            xmlResourceParser = xml;
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
