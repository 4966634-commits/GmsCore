package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.heytap.health.watch.watchface.R$array;

/* loaded from: classes2.dex */
public class bo8 {
    public String[] a;
    public String[] b;
    public int[] c;
    public int[] d;
    public int[] e;
    public int[] f;

    public static final class a {
        public static final bo8 a = new bo8();
    }

    public static bo8 j() {
        return a.a;
    }

    public String[] a() {
        return new String[]{this.a[1], this.b[1]};
    }

    public do8 b() {
        do8 do8Var = new do8();
        do8Var.d(this.d[0] == 1);
        do8Var.f(this.e[0]);
        do8Var.e(this.f[0]);
        return do8Var;
    }

    public String[] c() {
        return this.b;
    }

    public String[] d() {
        return this.a;
    }

    public int[] e() {
        return this.d;
    }

    public int[] f() {
        return this.f;
    }

    public int[] g() {
        return this.e;
    }

    public int[] h() {
        return this.c;
    }

    public int[] i(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(i);
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
        }
        typedArrayObtainTypedArray.recycle();
        return iArr;
    }

    public void k(Context context) {
        this.a = context.getResources().getStringArray(R$array.watch_face_text_editor_colors_start);
        this.b = context.getResources().getStringArray(R$array.watch_face_text_editor_colors_end);
        this.c = i(context, R$array.watch_face_hand_paint_shape_style);
        this.d = context.getResources().getIntArray(R$array.watch_face_hand_paint_shape_mirror);
        this.e = context.getResources().getIntArray(R$array.watch_face_hand_paint_shape_spiral);
        this.f = context.getResources().getIntArray(R$array.watch_face_hand_paint_shape_rotations);
    }

    public bo8() {
        k(jf8.a());
    }
}
