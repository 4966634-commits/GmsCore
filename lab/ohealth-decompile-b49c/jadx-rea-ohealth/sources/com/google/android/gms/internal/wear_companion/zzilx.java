package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzilx {
    public final String zza(List systemLicenses) {
        Intrinsics.checkNotNullParameter(systemLicenses, "systemLicenses");
        List<zzilz> list = systemLicenses;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (zzilz zzilzVar : list) {
            List listZzb = zzilzVar.zzb();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzb, 10));
            Iterator it = listZzb.iterator();
            while (it.hasNext()) {
                arrayList2.add(new zzilv((String) it.next(), zzilzVar));
            }
            arrayList.add(arrayList2);
        }
        List<zzilv> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.flatten(arrayList), new zzilw());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(new Pair((zzilz) obj, Integer.valueOf(i)));
            i = i2;
        }
        Map map = MapsKt.toMap(arrayList3);
        StringBuilder sb = new StringBuilder();
        sb.append("<html>\n  <head>\n    <style type=\"text/css\">\n      body { padding: 0; font-family: sans-serif; }\n      .same-license { background-color: #eeeeee;\n                      border-top: 20px solid white;\n                      padding: 10px; }\n      .label { font-weight: bold; }\n      .file-list { margin-left: 1em; color: blue; }\n    </style>\n  </head>\n  <body topmargin=\"0\" leftmargin=\"0\" rightmargin=\"0\" bottommargin=\"0\">\n    <div class=\"toc\">\n      <ul>\n");
        for (zzilv zzilvVar : listSortedWith) {
            Object obj2 = map.get(zzilvVar.zzb());
            String strZza = zzilvVar.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(obj2).length() + 29 + String.valueOf(strZza).length() + 29);
            sb2.append("\n          <li><a href=\"#id");
            sb2.append(obj2);
            sb2.append("\">");
            sb2.append(strZza);
            sb2.append("</a></li>\n          \n        ");
            sb.append(StringsKt.trimIndent(sb2.toString()));
        }
        sb.append("   </ul>\n</div>\n<!-- table of contents -->\n<table cellpadding=\"0\" cellspacing=\"0\" border=\"0\">\"\n");
        for (zzilz zzilzVar2 : list) {
            Object obj3 = map.get(zzilzVar2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(obj3).length() + 168);
            sb3.append("\n            <tr id=\"id");
            sb3.append(obj3);
            sb3.append("\"><td class=\"same-license\">\n            <div class=\"label\">Notices for file(s):</div>\n            <div class=\"file-list\">\n            \n          ");
            sb.append(StringsKt.trimIndent(sb3.toString()));
            Iterator it2 = zzilzVar2.zzb().iterator();
            while (it2.hasNext()) {
                sb.append(String.valueOf((String) it2.next()).concat(" <br/>\n"));
            }
            sb.append("</div><!-- file-list -->\n<pre class=\"license-text\">\n");
            sb.append(zzilzVar2.zza());
            sb.append("\n</pre><!-- license-text -->\n</td></tr><!-- same-license -->\n");
        }
        sb.append("    </table>\n  </body>\n</html>");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
