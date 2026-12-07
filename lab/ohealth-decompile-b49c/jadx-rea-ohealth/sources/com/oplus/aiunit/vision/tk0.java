package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Objects;

/* loaded from: classes10.dex */
public class tk0 {
    public final vk0 a;

    public class a implements ft9<Object> {
        public final /* synthetic */ i7 a;

        public a(i7 i7Var) {
            this.a = i7Var;
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            ft9 response = this.a.getResponse();
            if (response != null) {
                response.onFail(i);
            }
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onSuccess(Object obj) {
            cro.a("AppStoreMsgHelper", "[requestMsg] request on success and add map to wait return. ");
            tk0.this.a.b(this.a.getActionAnchor(), this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements ft9<T> {
        public final /* synthetic */ add a;

        public b(add addVar) {
            this.a = addVar;
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            this.a.onError(new Throwable(String.valueOf(i)));
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onSuccess(T t) {
            this.a.onNext(t);
            this.a.onComplete();
        }
    }

    public static class c {
        public static final tk0 a = new tk0();
    }

    public static tk0 d() {
        return c.a;
    }

    public final i7 c(Class<? extends i7> cls, ft9 ft9Var) {
        try {
            return cls.getConstructor(ft9.class).newInstance(ft9Var);
        } catch (Exception e) {
            cro.b("AppStoreMsgHelper", "[createSendMsgReceiver] exception info :" + e + ",Please check clazz children need the constructor of one param(IMsgSendResponse).");
            return null;
        }
    }

    public final /* synthetic */ void e(Class cls, add addVar) throws Throwable {
        i7 i7VarC = c(cls, new b(addVar));
        Objects.requireNonNull(i7VarC);
        h(i7VarC);
    }

    public <T extends e7> void f(@NonNull T t) {
        cro.a("AppStoreMsgHelper", "[registerMsgListener] register message :" + t);
        this.a.a(t);
    }

    public <T> ocd<T> g(final Class<? extends i7<T>> cls) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.sk0
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.e(cls, addVar);
            }
        });
    }

    public <T extends i7> void h(@NonNull T t) {
        cro.a("AppStoreMsgHelper", "[requestMsg] request message :" + t);
        this.a.f().c(t, new a(t));
    }

    public tk0() {
        this.a = vk0.e();
    }
}
