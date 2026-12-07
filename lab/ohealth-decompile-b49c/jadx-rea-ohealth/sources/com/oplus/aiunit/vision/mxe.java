package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Log;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class mxe {
    public static final String a = "mxe";

    public class a implements Comparator<zpi> {
        public final /* synthetic */ zpi i;

        public a(zpi zpiVar) {
            this.i = zpiVar;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(zpi zpiVar, zpi zpiVar2) {
            return Float.compare(mxe.this.c(zpiVar2, this.i), mxe.this.c(zpiVar, this.i));
        }
    }

    public List<zpi> a(List<zpi> list, zpi zpiVar) {
        if (zpiVar == null) {
            return list;
        }
        Collections.sort(list, new a(zpiVar));
        return list;
    }

    public zpi b(List<zpi> list, zpi zpiVar) {
        List<zpi> listA = a(list, zpiVar);
        String str = a;
        Log.i(str, "Viewfinder size: " + zpiVar);
        Log.i(str, "Preview in order of preference: " + listA);
        return listA.get(0);
    }

    public abstract float c(zpi zpiVar, zpi zpiVar2);

    public abstract Rect d(zpi zpiVar, zpi zpiVar2);
}
