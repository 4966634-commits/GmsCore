package com.oplus.aiunit.vision;

import android.net.Uri;

/* loaded from: classes12.dex */
public class h75 {
    public static h75 d;
    public final Uri a;
    public final Uri b;
    public final Uri c;

    public h75(String str) {
        this.a = Uri.parse("content://" + str + ".EventContentProvider/activity_started_count");
        this.b = Uri.parse("content://" + str + ".EventContentProvider/record_count");
        this.c = Uri.parse("content://" + str + ".EventContentProvider/reset_record_count_with_type");
    }

    public static h75 b(String str) {
        if (d == null) {
            d = new h75(str);
        }
        return d;
    }

    public Uri a() {
        return this.a;
    }

    public Uri c() {
        return this.b;
    }

    public Uri d() {
        return this.c;
    }
}
