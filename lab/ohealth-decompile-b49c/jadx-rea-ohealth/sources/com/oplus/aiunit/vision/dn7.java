package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.srb;

/* loaded from: classes8.dex */
public class dn7 extends srb {
    public int r;
    public int s;
    public String t;

    public static class a extends srb.a<a, dn7> {
        public int r;
        public String s;

        @RequiresApi(api = 29)
        @SuppressLint({"ObsoleteSdkInt"})
        public a() {
            super(MediaStore.Files.getContentUri("external"));
        }

        public dn7 v() {
            return new dn7(this);
        }
    }

    public dn7(a aVar) {
        super(aVar);
        this.r = aVar.r;
        this.s = aVar.r;
        this.t = aVar.s;
    }
}
