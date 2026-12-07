package com.heytap.log.core;

import com.oplus.aiunit.vision.tzp;

/* loaded from: classes2.dex */
public class LoganModel {
    public Action a;
    public a b;
    public tzp c;
    public boolean d = false;

    public enum Action {
        WRITE,
        SEND,
        FLUSH
    }

    public interface a {
        void onComplete();
    }

    public boolean a() {
        tzp tzpVar;
        Action action = this.a;
        if (action == null) {
            return false;
        }
        Action action2 = Action.WRITE;
        return (action == Action.WRITE && (tzpVar = this.c) != null && tzpVar.a()) || this.a == Action.FLUSH;
    }
}
