package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.hnp;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", "owner", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate$Priority;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate$Priority;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeoutMs", "", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "sessionMutex", "Priority", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewGlGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewGlGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,53:1\n116#2,11:54\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewGlGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate\n*L\n31#1:54,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewGlGate {

    @NotNull
    public static final TemplatePreviewGlGate a = new TemplatePreviewGlGate();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Mutex sessionMutex = MutexKt.Mutex$default(false, 1, null);
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewGlGate$Priority;", "", "<init>", "(Ljava/lang/String;I)V", "VP_VISIBLE", "VP_OFFSCREEN", "EDIT_TAB", "HEADLESS_PERSIST", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Priority {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Priority[] $VALUES;
        public static final Priority VP_VISIBLE = new Priority("VP_VISIBLE", 0);
        public static final Priority VP_OFFSCREEN = new Priority("VP_OFFSCREEN", 1);
        public static final Priority EDIT_TAB = new Priority("EDIT_TAB", 2);
        public static final Priority HEADLESS_PERSIST = new Priority("HEADLESS_PERSIST", 3);

        private static final /* synthetic */ Priority[] $values() {
            return new Priority[]{VP_VISIBLE, VP_OFFSCREEN, EDIT_TAB, HEADLESS_PERSIST};
        }

        static {
            Priority[] priorityArr$values = $values();
            $VALUES = priorityArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(priorityArr$values);
        }

        private Priority(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Priority> getEntries() {
            return $ENTRIES;
        }

        public static Priority valueOf(String str) {
            return (Priority) Enum.valueOf(Priority.class, str);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    public static /* synthetic */ Object c(TemplatePreviewGlGate templatePreviewGlGate, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT;
        }
        return templatePreviewGlGate.b(j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, @NotNull Continuation<? super Unit> continuation) {
        TemplatePreviewGlGate$awaitIdle$1 templatePreviewGlGate$awaitIdle$1;
        if (continuation instanceof TemplatePreviewGlGate$awaitIdle$1) {
            templatePreviewGlGate$awaitIdle$1 = (TemplatePreviewGlGate$awaitIdle$1) continuation;
            int i = templatePreviewGlGate$awaitIdle$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templatePreviewGlGate$awaitIdle$1.label = i - Integer.MIN_VALUE;
            } else {
                templatePreviewGlGate$awaitIdle$1 = new TemplatePreviewGlGate$awaitIdle$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = templatePreviewGlGate$awaitIdle$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templatePreviewGlGate$awaitIdle$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            TemplatePreviewGlGate$awaitIdle$2 templatePreviewGlGate$awaitIdle$2 = new TemplatePreviewGlGate$awaitIdle$2(null);
            templatePreviewGlGate$awaitIdle$1.J$0 = j;
            templatePreviewGlGate$awaitIdle$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, templatePreviewGlGate$awaitIdle$2, templatePreviewGlGate$awaitIdle$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = templatePreviewGlGate$awaitIdle$1.J$0;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        if (((Unit) objWithTimeoutOrNull) == null) {
            hnp.g("TemplatePreviewGlGate", "awaitIdle timeoutMs=" + j);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object d(@NotNull String str, @NotNull Priority priority, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
        TemplatePreviewGlGate$withSession$1 templatePreviewGlGate$withSession$1;
        Mutex mutex;
        Priority priority2;
        int i;
        String str2;
        String str3;
        Throwable th;
        Priority priority3;
        Mutex mutex2;
        if (continuation instanceof TemplatePreviewGlGate$withSession$1) {
            templatePreviewGlGate$withSession$1 = (TemplatePreviewGlGate$withSession$1) continuation;
            int i2 = templatePreviewGlGate$withSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePreviewGlGate$withSession$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePreviewGlGate$withSession$1 = new TemplatePreviewGlGate$withSession$1(this, continuation);
            }
        }
        Object obj = templatePreviewGlGate$withSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePreviewGlGate$withSession$1.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = sessionMutex;
                        templatePreviewGlGate$withSession$1.L$0 = str;
                        templatePreviewGlGate$withSession$1.L$1 = priority;
                        templatePreviewGlGate$withSession$1.L$2 = function1;
                        templatePreviewGlGate$withSession$1.L$3 = mutex;
                        templatePreviewGlGate$withSession$1.I$0 = 0;
                        templatePreviewGlGate$withSession$1.label = 1;
                        if (mutex.lock(null, templatePreviewGlGate$withSession$1) != coroutine_suspended) {
                            priority2 = priority;
                            i = 0;
                            str2 = str;
                        }
                        return coroutine_suspended;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) templatePreviewGlGate$withSession$1.L$3;
                        priority3 = (Priority) templatePreviewGlGate$withSession$1.L$1;
                        str3 = (String) templatePreviewGlGate$withSession$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            hnp.a("TemplatePreviewGlGate", "release owner=" + str3 + " priority=" + priority3);
                            mutex2.unlock(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            hnp.a("TemplatePreviewGlGate", "release owner=" + str3 + " priority=" + priority3);
                            throw th;
                        }
                    }
                    int i4 = templatePreviewGlGate$withSession$1.I$0;
                    Mutex mutex3 = (Mutex) templatePreviewGlGate$withSession$1.L$3;
                    function1 = (Function1) templatePreviewGlGate$withSession$1.L$2;
                    priority2 = (Priority) templatePreviewGlGate$withSession$1.L$1;
                    String str4 = (String) templatePreviewGlGate$withSession$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    i = i4;
                    str2 = str4;
                    templatePreviewGlGate$withSession$1.L$0 = str2;
                    templatePreviewGlGate$withSession$1.L$1 = priority2;
                    templatePreviewGlGate$withSession$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                    templatePreviewGlGate$withSession$1.L$3 = mutex;
                    templatePreviewGlGate$withSession$1.I$0 = i;
                    templatePreviewGlGate$withSession$1.I$1 = 0;
                    templatePreviewGlGate$withSession$1.label = 2;
                    Object objInvoke = function1.invoke(templatePreviewGlGate$withSession$1);
                    if (objInvoke != coroutine_suspended) {
                        str3 = str2;
                        mutex2 = mutex;
                        obj = objInvoke;
                        priority3 = priority2;
                        hnp.a("TemplatePreviewGlGate", "release owner=" + str3 + " priority=" + priority3);
                        mutex2.unlock(null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    str3 = str2;
                    th = th3;
                    priority3 = priority2;
                    hnp.a("TemplatePreviewGlGate", "release owner=" + str3 + " priority=" + priority3);
                    throw th;
                }
                hnp.a("TemplatePreviewGlGate", "acquire owner=" + str2 + " priority=" + priority2);
            } catch (Throwable th4) {
                str = mutex;
                th = th4;
                str.unlock(null);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
