package com.heytap.health.settings.watch.aboutwatch.opensource;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseIndex;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import com.oplus.aiunit.vision.OpenSourceBean;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceAppListViewModel$getGoogleApplist$1", f = "OpenSourceLicesesListViewModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class OpenSourceAppListViewModel$getGoogleApplist$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Watch $watch;
    int label;
    final /* synthetic */ OpenSourceAppListViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOpenSourceLicesesListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenSourceLicesesListViewModel.kt\ncom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceAppListViewModel$getGoogleApplist$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1869#2,2:118\n*S KotlinDebug\n*F\n+ 1 OpenSourceLicesesListViewModel.kt\ncom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceAppListViewModel$getGoogleApplist$1$1\n*L\n52#1:118,2\n*E\n"})
    /* renamed from: com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceAppListViewModel$getGoogleApplist$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ OpenSourceAppListViewModel i;
        public final /* synthetic */ Watch j;

        public AnonymousClass1(OpenSourceAppListViewModel openSourceAppListViewModel, Watch watch) {
            this.i = openSourceAppListViewModel;
            this.j = watch;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            OpenSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1 openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1;
            List<LicenseKey> licenseKeys;
            OpenSourceAppListViewModel openSourceAppListViewModel;
            List<LicenseKey> licenseKeys2;
            if (continuation instanceof OpenSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1) {
                openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1 = (OpenSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1) continuation;
                int i = openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.label = i - Integer.MIN_VALUE;
                } else {
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1 = new OpenSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1(this, continuation);
                }
            }
            Object objFirst = openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFirst);
                String str = this.i.TAG;
                boolean z = obj instanceof zza;
                LicenseIndex licenseIndex = (LicenseIndex) (z ? null : obj);
                f2b.o(str, " licenseKeys size = " + ((licenseIndex == null || (licenseKeys2 = licenseIndex.getLicenseKeys()) == null) ? null : Boxing.boxInt(licenseKeys2.size())));
                LicenseIndex licenseIndex2 = (LicenseIndex) (z ? null : obj);
                if (licenseIndex2 != null && (licenseKeys = licenseIndex2.getLicenseKeys()) != null) {
                    OpenSourceAppListViewModel openSourceAppListViewModel2 = this.i;
                    Watch watch = this.j;
                    openSourceAppListViewModel2.appOpenSourceBeanList.clear();
                    openSourceAppListViewModel2.A();
                    Iterator<T> it = licenseKeys.iterator();
                    while (it.hasNext()) {
                        openSourceAppListViewModel2.appOpenSourceBeanList.add(new OpenSourceBean(null, null, null, (LicenseKey) it.next(), null, 23, null));
                    }
                    Flow<Boolean> flow = watch.getLicensesModel().isLicenseSupported().toFlow();
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.L$1 = licenseKeys;
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.L$2 = openSourceAppListViewModel2;
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.L$3 = SpillingKt.nullOutSpilledVariable(licenseKeys);
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.I$0 = 0;
                    openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.label = 1;
                    objFirst = FlowKt.first(flow, openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    openSourceAppListViewModel = openSourceAppListViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            openSourceAppListViewModel = (OpenSourceAppListViewModel) openSourceAppListViewModel$getGoogleApplist$1$1$emitwJsIjiU$1.L$2;
            ResultKt.throwOnFailure(objFirst);
            openSourceAppListViewModel.w(((Boolean) objFirst).booleanValue());
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Result) obj).getZza(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSourceAppListViewModel$getGoogleApplist$1(Watch watch, OpenSourceAppListViewModel openSourceAppListViewModel, Continuation<? super OpenSourceAppListViewModel$getGoogleApplist$1> continuation) {
        super(2, continuation);
        this.$watch = watch;
        this.this$0 = openSourceAppListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenSourceAppListViewModel$getGoogleApplist$1(this.$watch, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<Result<LicenseIndex, Unit>> flow = this.$watch.getLicensesModel().getIndex().toFlow();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$watch);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OpenSourceAppListViewModel$getGoogleApplist$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
