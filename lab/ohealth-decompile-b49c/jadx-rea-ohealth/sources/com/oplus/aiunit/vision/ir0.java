package com.oplus.aiunit.vision;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class ir0 {
    public String a;
    public String b;
    public long g;
    public int h;
    public long i;
    public long j;
    public long k;
    public String n;
    public List<f68> o;
    public float c = 1.0f;
    public int d = 2;
    public int e = 44100;
    public int f = 16;
    public int l = 0;
    public boolean m = false;

    public static synchronized ir0 a(File file) throws Exception {
        ir0 ir0Var;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(file.getPath());
        } catch (Exception e) {
            f2b.g("Audio", "createAudioFromFile " + e.getMessage());
            mediaExtractor.setDataSource(new FileInputStream(file).getFD());
        }
        int trackCount = mediaExtractor.getTrackCount();
        MediaFormat trackFormat = null;
        int i = 0;
        while (true) {
            if (i >= trackCount) {
                break;
            }
            trackFormat = mediaExtractor.getTrackFormat(i);
            if (trackFormat.getString("mime").startsWith("audio/")) {
                mediaExtractor.selectTrack(i);
                break;
            }
            i++;
        }
        if (i == trackCount) {
            throw new Exception("No audio track found in " + file);
        }
        ir0Var = new ir0();
        ir0Var.b = file.getName();
        ir0Var.a = file.getAbsolutePath();
        ir0Var.i = file.lastModified() / 1000;
        if (trackFormat != null) {
            ir0Var.e = trackFormat.containsKey("sample-rate") ? trackFormat.getInteger("sample-rate") : 8000;
            ir0Var.d = trackFormat.containsKey("channel-count") ? trackFormat.getInteger("channel-count") : 1;
            ir0Var.g = trackFormat.getLong("durationUs") / 1000;
            int integer = trackFormat.containsKey("pcm-encoding") ? trackFormat.getInteger("pcm-encoding") : 2;
            if (integer == 3) {
                ir0Var.f = 8;
            } else if (integer != 4) {
                ir0Var.f = 16;
            } else {
                ir0Var.f = 32;
            }
        }
        ir0Var.h = (int) cp7.h(ir0Var.a);
        mediaExtractor.release();
        return ir0Var;
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.n;
    }

    public int e() {
        return this.h;
    }

    public long f() {
        return this.k;
    }

    public List<f68> g() {
        return this.o;
    }

    public long h() {
        return this.i;
    }

    public String i() {
        return this.b;
    }

    public String j() {
        return this.a;
    }

    public int k() {
        return this.l;
    }

    public int l() {
        return this.e;
    }

    public long m() {
        return this.j;
    }

    public boolean n() {
        return this.m;
    }

    public void o(String str) {
        this.n = str;
    }

    public void p(long j) {
        this.k = j;
    }

    public void q(List<f68> list) {
        this.o = list;
    }

    public void r(boolean z) {
        this.m = z;
    }

    public void s(int i) {
        this.l = i;
    }

    public void t(long j) {
        this.j = j;
    }

    public String toString() {
        return "Audio{path='" + this.a + "', name='" + this.b + "', volume=" + this.c + ", channel=" + this.d + ", sampleRate=" + this.e + ", bitNum=" + this.f + ", timeMillis=" + this.g + ", duration=" + this.h + ", start=" + this.j + ", end=" + this.k + ", progress=" + this.l + AbstractJsonLexerKt.END_OBJ;
    }
}
