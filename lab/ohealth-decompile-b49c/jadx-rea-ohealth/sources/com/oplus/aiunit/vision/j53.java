package com.oplus.aiunit.vision;

import java.util.Collection;

/* loaded from: classes10.dex */
public class j53 {
    public static boolean a(Collection... collectionArr) {
        for (Collection collection : collectionArr) {
            if (collection == null || collection.size() <= 0) {
                return false;
            }
        }
        return true;
    }
}
