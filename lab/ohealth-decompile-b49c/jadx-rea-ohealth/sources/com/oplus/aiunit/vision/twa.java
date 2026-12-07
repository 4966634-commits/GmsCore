package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class twa<L> {
    public final Executor a;

    @Nullable
    public volatile a b;

    public static final class a<L> {
        public final Object a;
        public final String b;

        public a(L l, String str) {
            this.a = l;
            this.b = str;
        }

        @NonNull
        public String a() {
            int iIdentityHashCode = System.identityHashCode(this.a);
            String str = this.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
            sb.append(str);
            sb.append("@");
            sb.append(iIdentityHashCode);
            return sb.toString();
        }

        public final /* synthetic */ Object b() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b.equals(aVar.b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 31) + this.b.hashCode();
        }
    }

    public interface b<L> {
        void notifyListener(@NonNull L l);

        void onNotifyListenerFailed();
    }

    public twa(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.a = new po8(looper);
        this.b = new a(ise.m(l, "Listener must not be null"), ise.f(str));
    }

    public void a() {
        this.b = null;
    }

    @Nullable
    public a<L> b() {
        return this.b;
    }

    public void c(@NonNull final b<? super L> bVar) {
        ise.m(bVar, "Notifier must not be null");
        this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ddq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.i.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void d(b bVar) {
        a aVar = this.b;
        if (aVar == null) {
            bVar.onNotifyListenerFailed();
            return;
        }
        try {
            bVar.notifyListener(aVar.b());
        } catch (RuntimeException e) {
            bVar.onNotifyListenerFailed();
            throw e;
        }
    }

    public twa(@NonNull Executor executor, @NonNull L l, @NonNull String str) {
        this.a = (Executor) ise.m(executor, "Executor must not be null");
        this.b = new a(ise.m(l, "Listener must not be null"), ise.f(str));
    }
}
