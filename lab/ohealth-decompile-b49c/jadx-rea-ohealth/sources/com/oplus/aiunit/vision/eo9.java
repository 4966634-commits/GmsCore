package com.oplus.aiunit.vision;

import java.util.Locale;

/* loaded from: classes9.dex */
public class eo9 extends vp0<com.badlogic.gdx.utils.b, a> {
    public com.badlogic.gdx.utils.b b;

    public static class a extends ro0<com.badlogic.gdx.utils.b> {
        public final Locale b;
        public final String c;

        public a() {
            this(null, null);
        }

        public a(Locale locale, String str) {
            this.b = locale;
            this.c = str;
        }
    }

    public eo9(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        Locale locale;
        String str2 = null;
        this.b = null;
        if (aVar == null) {
            locale = Locale.getDefault();
        } else {
            Locale locale2 = aVar.b;
            if (locale2 == null) {
                locale2 = Locale.getDefault();
            }
            locale = locale2;
            str2 = aVar.c;
        }
        if (str2 == null) {
            this.b = com.badlogic.gdx.utils.b.b(rm7Var, locale);
        } else {
            this.b = com.badlogic.gdx.utils.b.c(rm7Var, locale, str2);
        }
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public com.badlogic.gdx.utils.b d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        com.badlogic.gdx.utils.b bVar = this.b;
        this.b = null;
        return bVar;
    }
}
