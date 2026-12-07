package com.opos.process.bridge.provider;

import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class StringUtil {
    public static <E> String arrayToString(E[] eArr) {
        return arrayToString(eArr, Consistents.CONTACT_DOS);
    }

    public static <E> String listToString(List<E> list) {
        return listToString(list, Consistents.CONTACT_DOS);
    }

    public static <K, V> String mapToString(Map<K, V> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (K k : map.keySet()) {
            sb.append(k);
            sb.append(":");
            sb.append(map.get(k));
            sb.append(Consistents.CONTACT_DOS);
        }
        sb.deleteCharAt(sb.lastIndexOf(Consistents.CONTACT_DOS));
        sb.append("}");
        return sb.toString();
    }

    public static <E> String arrayToString(E[] eArr, String str) {
        if (eArr == null || eArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < eArr.length; i++) {
            sb.append(eArr[i].toString());
            if (i < eArr.length - 1) {
                sb.append(str);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static <E> String listToString(List<E> list, String str) {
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
