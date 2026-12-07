package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.util.Xml;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public final class zzilt implements zzima {
    private final void zzb(byte[] bArr, Map map, Map map2) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(bArr)), Charsets.UTF_8), 8192);
        try {
            xmlPullParserNewPullParser.setInput(bufferedReader);
            xmlPullParserNewPullParser.nextTag();
            xmlPullParserNewPullParser.require(2, "", "licenses");
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    if (Intrinsics.areEqual("file-name", xmlPullParserNewPullParser.getName())) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue("", "contentId");
                        Intrinsics.checkNotNullExpressionValue(attributeValue, "getAttributeValue(...)");
                        if (attributeValue.length() > 0) {
                            Intrinsics.checkNotNull(xmlPullParserNewPullParser);
                            String string = StringsKt.trim((CharSequence) zzc(xmlPullParserNewPullParser)).toString();
                            if (string.length() > 0) {
                                map3.put(string, attributeValue);
                            }
                        }
                    } else if (Intrinsics.areEqual("file-content", xmlPullParserNewPullParser.getName())) {
                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue("", "contentId");
                        Intrinsics.checkNotNullExpressionValue(attributeValue2, "getAttributeValue(...)");
                        if (attributeValue2.length() > 0 && !map2.containsKey(attributeValue2) && !map4.containsKey(attributeValue2)) {
                            Intrinsics.checkNotNull(xmlPullParserNewPullParser);
                            String strZzc = zzc(xmlPullParserNewPullParser);
                            if (strZzc.length() > 0) {
                                map4.put(attributeValue2, strZzc);
                            }
                        }
                    }
                }
            }
            map.putAll(map3);
            map2.putAll(map4);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, null);
        } finally {
        }
    }

    private final String zzc(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        StringBuilder sb = new StringBuilder();
        int next = xmlPullParser.next();
        while (next == 4) {
            sb.append(xmlPullParser.getText());
            next = xmlPullParser.next();
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final List zzd(Map map, Map map2) {
        List<Pair> list = MapsKt.toList(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : list) {
            String str = (String) pair.component2();
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add((String) pair.component1());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) map2.get(entry.getKey());
            zzilz zzilzVar = str2 != null ? new zzilz(str2, CollectionsKt.sorted((Iterable) entry.getValue())) : null;
            if (zzilzVar != null) {
                arrayList2.add(zzilzVar);
            }
        }
        return arrayList2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzima
    public final List zza(List rawLicenses) {
        Intrinsics.checkNotNullParameter(rawLicenses, "rawLicenses");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = rawLicenses.iterator();
        while (it.hasNext()) {
            zzb((byte[]) it.next(), map, map2);
        }
        String str = zzilu.zza;
        if (Log.isLoggable(str, 4)) {
            int size = map.size();
            int size2 = map2.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 25 + String.valueOf(size2).length() + 9);
            sb.append("Fetched ");
            sb.append(size);
            sb.append(" files mapped to ");
            sb.append(size2);
            sb.append(" licenses");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        return zzd(map, map2);
    }
}
