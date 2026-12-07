package com.heytap.mspsdk.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* loaded from: classes9.dex */
public class f {
    public SharedPreferences a;
    public SharedPreferences.Editor b = null;

    public f(Context context, String str, int i) {
        this.a = context.getApplicationContext().getSharedPreferences(str, i);
    }

    public void a() {
        SharedPreferences.Editor editor = this.b;
        if (editor != null) {
            editor.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T b(String str, T t) {
        T t2 = t instanceof Boolean ? (T) Boolean.valueOf(this.a.getBoolean(str, ((Boolean) t).booleanValue())) : t instanceof Float ? (T) Float.valueOf(this.a.getFloat(str, ((Float) t).floatValue())) : t instanceof Integer ? (T) Integer.valueOf(this.a.getInt(str, ((Integer) t).intValue())) : t instanceof Long ? (T) Long.valueOf(this.a.getLong(str, ((Long) t).longValue())) : t instanceof Set ? (T) this.a.getStringSet(str, (Set) t) : (T) this.a.getString(str, (String) t);
        return t2 == null ? t : t2;
    }

    @SuppressLint({"CommitPrefEdits"})
    public f c(String str, Object obj) {
        if (this.b == null) {
            this.b = this.a.edit();
        }
        if (obj instanceof Boolean) {
            this.b.putBoolean(str, ((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof Float) {
            this.b.putFloat(str, ((Float) obj).floatValue());
            return this;
        }
        if (obj instanceof Integer) {
            this.b.putInt(str, ((Integer) obj).intValue());
            return this;
        }
        if (obj instanceof Long) {
            this.b.putLong(str, ((Long) obj).longValue());
            return this;
        }
        if (obj instanceof Set) {
            this.b.putStringSet(str, (Set) obj);
            return this;
        }
        this.b.putString(str, (String) obj);
        return this;
    }

    @SuppressLint({"CommitPrefEdits"})
    public f d(String str) {
        if (this.b == null) {
            this.b = this.a.edit();
        }
        this.b.remove(str);
        return this;
    }
}
