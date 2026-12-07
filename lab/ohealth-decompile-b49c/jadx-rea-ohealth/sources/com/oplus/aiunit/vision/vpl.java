package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes9.dex */
public class vpl {
    public static <E> String a(List<E> list) {
        return b(list, Consistents.CONTACT_DOS);
    }

    public static <E> String b(List<E> list, String str) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i) != null ? list.get(i).toString() : "");
            if (i < list.size() - 1) {
                sb.append(str);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
