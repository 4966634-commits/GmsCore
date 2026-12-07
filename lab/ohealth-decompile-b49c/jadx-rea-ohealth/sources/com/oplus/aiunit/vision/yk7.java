package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class yk7 extends bl7 {
    public String c;
    public int d;
    public int e;
    public double f;
    public double g;
    public String h;
    public boolean i;
    public ArrayList<dl7> j;
    public ArrayList<dtl> k;
    public Profile$Type l;
    public boolean m;

    public yk7(yk7 yk7Var) {
        super(yk7Var);
        if (yk7Var != null) {
            this.c = yk7Var.c;
            this.d = yk7Var.d;
            this.e = yk7Var.e;
            this.l = yk7Var.l;
            this.f = yk7Var.f;
            this.g = yk7Var.g;
            this.h = yk7Var.h;
            this.i = yk7Var.i;
            this.j = yk7Var.j;
            this.k = yk7Var.k;
            this.m = yk7Var.m;
            return;
        }
        this.c = "unknown";
        this.d = 255;
        this.e = 0;
        this.l = Profile$Type.ENUM;
        this.f = 1.0d;
        this.g = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.h = "";
        this.i = false;
        this.a = new ArrayList<>();
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.m = false;
    }

    @Override // com.oplus.aiunit.vision.bl7
    public String c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.bl7
    public double i() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.bl7
    public double j() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.bl7
    public dtl m(int i) {
        if (i < 0 || i >= this.k.size()) {
            return null;
        }
        return this.k.get(i);
    }

    @Override // com.oplus.aiunit.vision.bl7
    public int n() {
        return this.e;
    }

    public int w() {
        return this.d;
    }

    public yk7(String str, int i, int i2, double d, double d2, String str2, boolean z, Profile$Type profile$Type) {
        this.c = str;
        this.d = i;
        this.e = i2;
        this.l = profile$Type;
        this.f = d;
        this.g = d2;
        this.h = str2;
        this.i = z;
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.m = false;
    }
}
