package com.google.firebase.sessions;

import com.google.firebase.sessions.InstallationId;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.oplus.aiunit.vision.SessionDetails;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.x4i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", i = {2}, l = {63, 64, 70}, m = "invokeSuspend", n = {"installationId"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class SessionFirelogPublisherImpl$logSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SessionDetails $sessionDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ SessionFirelogPublisherImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionFirelogPublisherImpl$logSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, SessionDetails sessionDetails, Continuation<? super SessionFirelogPublisherImpl$logSession$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionFirelogPublisherImpl;
        this.$sessionDetails = sessionDetails;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SessionFirelogPublisherImpl$logSession$1(this.this$0, this.$sessionDetails, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        SessionFirelogPublisherImpl sessionFirelogPublisherImpl;
        nr7 nr7Var;
        Object objC;
        InstallationId installationId;
        x4i x4iVar;
        SessionDetails sessionDetails;
        SessionsSettings sessionsSettings;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SessionFirelogPublisherImpl sessionFirelogPublisherImpl2 = this.this$0;
            this.label = 1;
            obj = sessionFirelogPublisherImpl2.i(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SessionsSettings sessionsSettings2 = (SessionsSettings) this.L$5;
                SessionDetails sessionDetails2 = (SessionDetails) this.L$4;
                nr7 nr7Var2 = (nr7) this.L$3;
                x4i x4iVar2 = (x4i) this.L$2;
                sessionFirelogPublisherImpl = (SessionFirelogPublisherImpl) this.L$1;
                installationId = (InstallationId) this.L$0;
                ResultKt.throwOnFailure(obj);
                sessionsSettings = sessionsSettings2;
                x4iVar = x4iVar2;
                sessionDetails = sessionDetails2;
                nr7Var = nr7Var2;
                sessionFirelogPublisherImpl.g(x4iVar.a(nr7Var, sessionDetails, sessionsSettings, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            InstallationId installationId2 = (InstallationId) obj;
            sessionFirelogPublisherImpl = this.this$0;
            x4i x4iVar3 = x4i.a;
            nr7Var = sessionFirelogPublisherImpl.firebaseApp;
            SessionDetails sessionDetails3 = this.$sessionDetails;
            SessionsSettings sessionsSettings3 = this.this$0.sessionSettings;
            FirebaseSessionsDependencies firebaseSessionsDependencies = FirebaseSessionsDependencies.a;
            this.L$0 = installationId2;
            this.L$1 = sessionFirelogPublisherImpl;
            this.L$2 = x4iVar3;
            this.L$3 = nr7Var;
            this.L$4 = sessionDetails3;
            this.L$5 = sessionsSettings3;
            this.label = 3;
            objC = firebaseSessionsDependencies.c(this);
            if (objC != coroutine_suspended) {
                obj = objC;
                installationId = installationId2;
                x4iVar = x4iVar3;
                sessionDetails = sessionDetails3;
                sessionsSettings = sessionsSettings3;
                sessionFirelogPublisherImpl.g(x4iVar.a(nr7Var, sessionDetails, sessionsSettings, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            InstallationId.Companion companion = InstallationId.INSTANCE;
            ds7 ds7Var = this.this$0.firebaseInstallations;
            this.label = 2;
            obj = companion.a(ds7Var, this);
            if (obj != coroutine_suspended) {
                InstallationId installationId22 = (InstallationId) obj;
                sessionFirelogPublisherImpl = this.this$0;
                x4i x4iVar32 = x4i.a;
                nr7Var = sessionFirelogPublisherImpl.firebaseApp;
                SessionDetails sessionDetails32 = this.$sessionDetails;
                SessionsSettings sessionsSettings32 = this.this$0.sessionSettings;
                FirebaseSessionsDependencies firebaseSessionsDependencies2 = FirebaseSessionsDependencies.a;
                this.L$0 = installationId22;
                this.L$1 = sessionFirelogPublisherImpl;
                this.L$2 = x4iVar32;
                this.L$3 = nr7Var;
                this.L$4 = sessionDetails32;
                this.L$5 = sessionsSettings32;
                this.label = 3;
                objC = firebaseSessionsDependencies2.c(this);
                if (objC != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SessionFirelogPublisherImpl$logSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
