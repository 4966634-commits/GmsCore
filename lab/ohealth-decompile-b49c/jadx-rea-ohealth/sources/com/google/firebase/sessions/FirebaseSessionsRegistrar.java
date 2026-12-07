package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.oplus.aiunit.vision.a5i;
import com.oplus.aiunit.vision.b5i;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.f07;
import com.oplus.aiunit.vision.fun;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.rz0;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.vo1;
import com.oplus.aiunit.vision.w2f;
import com.oplus.aiunit.vision.wro;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/tl3;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final a Companion = new a(null);

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final c5f<CoroutineDispatcher> backgroundDispatcher;

    @NotNull
    private static final c5f<CoroutineDispatcher> blockingDispatcher;

    @NotNull
    private static final c5f<nr7> firebaseApp;

    @NotNull
    private static final c5f<ds7> firebaseInstallationsApi;

    @NotNull
    private static final c5f<a5i> sessionLifecycleServiceBinder;

    @NotNull
    private static final c5f<SessionsSettings> sessionsSettings;

    @NotNull
    private static final c5f<fun> transportFactory;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\r0\r0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000f0\u000f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u00110\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00130\u00130\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00150\u00150\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/c5f;", "Lkotlinx/coroutines/CoroutineDispatcher;", "kotlin.jvm.PlatformType", "backgroundDispatcher", "Lcom/oplus/aiunit/vision/c5f;", "blockingDispatcher", "Lcom/oplus/aiunit/vision/nr7;", "firebaseApp", "Lcom/oplus/aiunit/vision/ds7;", "firebaseInstallationsApi", "Lcom/oplus/aiunit/vision/a5i;", "sessionLifecycleServiceBinder", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "sessionsSettings", "Lcom/oplus/aiunit/vision/fun;", "transportFactory", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        c5f<nr7> c5fVarB = c5f.b(nr7.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarB, "unqualified(FirebaseApp::class.java)");
        firebaseApp = c5fVarB;
        c5f<ds7> c5fVarB2 = c5f.b(ds7.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarB2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = c5fVarB2;
        c5f<CoroutineDispatcher> c5fVarA = c5f.a(rz0.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarA, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = c5fVarA;
        c5f<CoroutineDispatcher> c5fVarA2 = c5f.a(vo1.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarA2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = c5fVarA2;
        c5f<fun> c5fVarB3 = c5f.b(fun.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarB3, "unqualified(TransportFactory::class.java)");
        transportFactory = c5fVarB3;
        c5f<SessionsSettings> c5fVarB4 = c5f.b(SessionsSettings.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarB4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = c5fVarB4;
        c5f<a5i> c5fVarB5 = c5f.b(a5i.class);
        Intrinsics.checkNotNullExpressionValue(c5fVarB5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = c5fVarB5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(cm3 cm3Var) {
        Object objG = cm3Var.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        Object objG2 = cm3Var.g(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[sessionsSettings]");
        Object objG3 = cm3Var.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[backgroundDispatcher]");
        Object objG4 = cm3Var.g(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[sessionLifecycleServiceBinder]");
        return new FirebaseSessions((nr7) objG, (SessionsSettings) objG2, (CoroutineContext) objG3, (a5i) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionGenerator getComponents$lambda$1(cm3 cm3Var) {
        return new SessionGenerator(wro.a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b getComponents$lambda$2(cm3 cm3Var) {
        Object objG = cm3Var.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        Object objG2 = cm3Var.g(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[firebaseInstallationsApi]");
        Object objG3 = cm3Var.g(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[sessionsSettings]");
        w2f w2fVarC = cm3Var.c(transportFactory);
        Intrinsics.checkNotNullExpressionValue(w2fVarC, "container.getProvider(transportFactory)");
        f07 f07Var = new f07(w2fVarC);
        Object objG4 = cm3Var.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[backgroundDispatcher]");
        return new SessionFirelogPublisherImpl((nr7) objG, (ds7) objG2, (SessionsSettings) objG3, f07Var, (CoroutineContext) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionsSettings getComponents$lambda$3(cm3 cm3Var) {
        Object objG = cm3Var.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        Object objG2 = cm3Var.g(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[blockingDispatcher]");
        Object objG3 = cm3Var.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[backgroundDispatcher]");
        Object objG4 = cm3Var.g(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[firebaseInstallationsApi]");
        return new SessionsSettings((nr7) objG, (CoroutineContext) objG2, (CoroutineContext) objG3, (ds7) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.firebase.sessions.a getComponents$lambda$4(cm3 cm3Var) {
        Context contextK = ((nr7) cm3Var.g(firebaseApp)).k();
        Intrinsics.checkNotNullExpressionValue(contextK, "container[firebaseApp].applicationContext");
        Object objG = cm3Var.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG, "container[backgroundDispatcher]");
        return new SessionDatastoreImpl(contextK, (CoroutineContext) objG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a5i getComponents$lambda$5(cm3 cm3Var) {
        Object objG = cm3Var.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        return new b5i((nr7) objG);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<tl3<? extends Object>> getComponents() {
        tl3.b bVarH = tl3.e(FirebaseSessions.class).h(LIBRARY_NAME);
        c5f<nr7> c5fVar = firebaseApp;
        tl3.b bVarB = bVarH.b(nj5.k(c5fVar));
        c5f<SessionsSettings> c5fVar2 = sessionsSettings;
        tl3.b bVarB2 = bVarB.b(nj5.k(c5fVar2));
        c5f<CoroutineDispatcher> c5fVar3 = backgroundDispatcher;
        tl3 tl3VarD = bVarB2.b(nj5.k(c5fVar3)).b(nj5.k(sessionLifecycleServiceBinder)).f(new hm3() { // from class: com.oplus.aiunit.vision.mt7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(cm3Var);
            }
        }).e().d();
        tl3 tl3VarD2 = tl3.e(SessionGenerator.class).h("session-generator").f(new hm3() { // from class: com.oplus.aiunit.vision.nt7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(cm3Var);
            }
        }).d();
        tl3.b bVarB3 = tl3.e(b.class).h("session-publisher").b(nj5.k(c5fVar));
        c5f<ds7> c5fVar4 = firebaseInstallationsApi;
        return CollectionsKt.listOf((Object[]) new tl3[]{tl3VarD, tl3VarD2, bVarB3.b(nj5.k(c5fVar4)).b(nj5.k(c5fVar2)).b(nj5.m(transportFactory)).b(nj5.k(c5fVar3)).f(new hm3() { // from class: com.oplus.aiunit.vision.ot7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$2(cm3Var);
            }
        }).d(), tl3.e(SessionsSettings.class).h("sessions-settings").b(nj5.k(c5fVar)).b(nj5.k(blockingDispatcher)).b(nj5.k(c5fVar3)).b(nj5.k(c5fVar4)).f(new hm3() { // from class: com.oplus.aiunit.vision.pt7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$3(cm3Var);
            }
        }).d(), tl3.e(com.google.firebase.sessions.a.class).h("sessions-datastore").b(nj5.k(c5fVar)).b(nj5.k(c5fVar3)).f(new hm3() { // from class: com.oplus.aiunit.vision.qt7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$4(cm3Var);
            }
        }).d(), tl3.e(a5i.class).h("sessions-service-binder").b(nj5.k(c5fVar)).f(new hm3() { // from class: com.oplus.aiunit.vision.rt7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$5(cm3Var);
            }
        }).d(), kta.b(LIBRARY_NAME, "2.0.1")});
    }
}
