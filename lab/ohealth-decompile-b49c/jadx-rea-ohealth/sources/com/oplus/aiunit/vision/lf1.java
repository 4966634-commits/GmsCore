package com.oplus.aiunit.vision;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public abstract class lf1 {
    public AppCompatActivity a;
    public String b;
    public String c;
    public a d;

    public interface a {
        void a();

        default void b() {
        }

        default void c() {
        }
    }

    public lf1(AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
    }

    public void a(a aVar) {
        this.d = aVar;
    }
}
