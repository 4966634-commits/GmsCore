package com.oplus.aiunit.vision;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class m93 {
    public final Account a;
    public final Set b;
    public final Set c;
    public final Map d;
    public final int e;
    public final View f;
    public final String g;
    public final String h;
    public final egi i;
    public Integer j;

    public static final class a {
        public Account a;
        public ArraySet b;
        public String c;
        public String d;
        public final egi e = egi.r;

        @NonNull
        public m93 a() {
            return new m93(this.a, this.b, null, 0, null, this.c, this.d, this.e, false);
        }

        @NonNull
        public a b(@NonNull String str) {
            this.c = str;
            return this;
        }

        @NonNull
        public final a c(Account account) {
            this.a = account;
            return this;
        }

        @NonNull
        public final a d(@NonNull Collection collection) {
            if (this.b == null) {
                this.b = new ArraySet();
            }
            this.b.addAll(collection);
            return this;
        }

        @NonNull
        public final a e(@NonNull String str) {
            this.d = str;
            return this;
        }
    }

    public m93(Account account, @NonNull Set set, @NonNull Map map, int i, View view, @NonNull String str, @NonNull String str2, egi egiVar, boolean z) {
        this.a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.d = map;
        this.f = view;
        this.e = i;
        this.g = str;
        this.h = str2;
        this.i = egiVar == null ? egi.r : egiVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((fcq) it.next()).a);
        }
        this.c = Collections.unmodifiableSet(hashSet);
    }

    @Nullable
    public Account a() {
        return this.a;
    }

    @Nullable
    @Deprecated
    public String b() {
        Account account = this.a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @NonNull
    public Account c() {
        Account account = this.a;
        return account != null ? account : new Account(com.google.android.gms.common.internal.a.DEFAULT_ACCOUNT, "com.google");
    }

    @NonNull
    public Set<Scope> d() {
        return this.c;
    }

    @NonNull
    public Set<Scope> e(@NonNull com.google.android.gms.common.api.a<?> aVar) {
        fcq fcqVar = (fcq) this.d.get(aVar);
        if (fcqVar != null) {
            Set set = fcqVar.a;
            if (!set.isEmpty()) {
                HashSet hashSet = new HashSet(this.b);
                hashSet.addAll(set);
                return hashSet;
            }
        }
        return this.b;
    }

    @NonNull
    public String f() {
        return this.g;
    }

    @NonNull
    public Set<Scope> g() {
        return this.b;
    }

    @Nullable
    public final String h() {
        return this.h;
    }

    @NonNull
    public final egi i() {
        return this.i;
    }

    @Nullable
    public final Integer j() {
        return this.j;
    }

    public final void k(@NonNull Integer num) {
        this.j = num;
    }
}
