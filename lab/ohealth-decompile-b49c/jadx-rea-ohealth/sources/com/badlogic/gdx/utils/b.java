package com.badlogic.gdx.utils;

import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.u6n;
import com.oplus.aiunit.vision.ygl;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

/* loaded from: classes9.dex */
public class b {
    public static boolean e = false;
    public b a;
    public Locale b;
    public i<String, String> c;
    public u6n d;

    public static boolean a(rm7 rm7Var) throws IOException {
        try {
            rm7Var.m().close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static b b(rm7 rm7Var, Locale locale) {
        return d(rm7Var, locale, "UTF-8");
    }

    public static b c(rm7 rm7Var, Locale locale, String str) {
        return d(rm7Var, locale, str);
    }

    public static b d(rm7 rm7Var, Locale locale, String str) {
        b bVarJ;
        b bVar = null;
        if (rm7Var == null || locale == null || str == null) {
            throw null;
        }
        Locale localeF = locale;
        do {
            List<Locale> listE = e(localeF);
            bVarJ = j(rm7Var, str, listE, 0, bVar);
            if (bVarJ != null) {
                Locale localeG = bVarJ.g();
                if (!localeG.equals(Locale.ROOT) || localeG.equals(locale) || (listE.size() == 1 && localeG.equals(listE.get(0)))) {
                    break;
                }
                if (bVar == null) {
                    bVar = bVarJ;
                }
                localeF = f(localeF);
            } else {
                localeF = f(localeF);
            }
        } while (localeF != null);
        if (bVarJ != null) {
            return bVarJ;
        }
        if (bVar != null) {
            return bVar;
        }
        throw new MissingResourceException("Can't find bundle for base file handle " + rm7Var.j() + ", locale " + locale, rm7Var + "_" + locale, "");
    }

    public static List<Locale> e(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String variant = locale.getVariant();
        ArrayList arrayList = new ArrayList(4);
        if (!variant.isEmpty()) {
            arrayList.add(locale);
        }
        if (!country.isEmpty()) {
            arrayList.add(arrayList.isEmpty() ? locale : new Locale(language, country));
        }
        if (!language.isEmpty()) {
            if (!arrayList.isEmpty()) {
                locale = new Locale(language);
            }
            arrayList.add(locale);
        }
        arrayList.add(Locale.ROOT);
        return arrayList;
    }

    public static Locale f(Locale locale) {
        Locale locale2 = Locale.getDefault();
        if (locale.equals(locale2)) {
            return null;
        }
        return locale2;
    }

    public static b i(rm7 rm7Var, String str, Locale locale) {
        b bVar;
        Reader readerR = null;
        try {
            try {
                rm7 rm7VarL = l(rm7Var, locale);
                if (a(rm7VarL)) {
                    bVar = new b();
                    readerR = rm7VarL.r(str);
                    bVar.h(readerR);
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    bVar.k(locale);
                }
                return bVar;
            } catch (IOException e2) {
                throw new GdxRuntimeException(e2);
            }
        } finally {
            ygl.a(readerR);
        }
    }

    public static b j(rm7 rm7Var, String str, List<Locale> list, int i, b bVar) {
        b bVarJ;
        Locale locale = list.get(i);
        if (i != list.size() - 1) {
            bVarJ = j(rm7Var, str, list, i + 1, bVar);
        } else {
            if (bVar != null && locale.equals(Locale.ROOT)) {
                return bVar;
            }
            bVarJ = null;
        }
        b bVarI = i(rm7Var, str, locale);
        if (bVarI == null) {
            return bVarJ;
        }
        bVarI.a = bVarJ;
        return bVarI;
    }

    public static rm7 l(rm7 rm7Var, Locale locale) {
        StringBuilder sb = new StringBuilder(rm7Var.g());
        if (!locale.equals(Locale.ROOT)) {
            String language = locale.getLanguage();
            String country = locale.getCountry();
            String variant = locale.getVariant();
            if (!language.isEmpty() || !country.isEmpty() || !variant.isEmpty()) {
                sb.append('_');
                if (!variant.isEmpty()) {
                    sb.append(language);
                    sb.append('_');
                    sb.append(country);
                    sb.append('_');
                    sb.append(variant);
                } else if (country.isEmpty()) {
                    sb.append(language);
                } else {
                    sb.append(language);
                    sb.append('_');
                    sb.append(country);
                }
            }
        }
        sb.append(".properties");
        return rm7Var.s(sb.toString());
    }

    public Locale g() {
        return this.b;
    }

    public void h(Reader reader) throws IOException {
        i<String, String> iVar = new i<>();
        this.c = iVar;
        l.a(iVar, reader);
    }

    public final void k(Locale locale) {
        this.b = locale;
        this.d = new u6n(locale, !e);
    }
}
