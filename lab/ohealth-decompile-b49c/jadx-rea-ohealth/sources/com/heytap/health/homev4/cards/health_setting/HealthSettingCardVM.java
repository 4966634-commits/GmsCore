package com.heytap.health.homev4.cards.health_setting;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.e0d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ft8;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.iwe;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pm0;
import com.oplus.aiunit.vision.rfe;
import com.oplus.aiunit.vision.s2d;
import com.oplus.aiunit.vision.vz8;
import com.oplus.aiunit.vision.xx9;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "Lcom/oplus/aiunit/vision/xx9;", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "Lcom/oplus/aiunit/vision/vz8;", "g", "(Landroidx/appcompat/app/AppCompatActivity;)Ljava/util/List;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/pm0;", "archivesSettingBean", "", "f", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/pm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isAdd", "bean", "", "e", "(ZLcom/oplus/aiunit/vision/vz8;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "j", "()Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroidx/lifecycle/MutableLiveData;", "dataLivedata", "Ljava/util/concurrent/CopyOnWriteArrayList;", "c", "Ljava/util/concurrent/CopyOnWriteArrayList;", "cardData", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthSettingCardVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthSettingCardVM.kt\ncom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n351#2,11:186\n1869#3,2:197\n*S KotlinDebug\n*F\n+ 1 HealthSettingCardVM.kt\ncom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM\n*L\n88#1:186,11\n105#1:197,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HealthSettingCardVM implements xx9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "HealthSettingCardVM";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<vz8>> dataLivedata = new MutableLiveData<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<vz8> cardData = new CopyOnWriteArrayList<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Boolean, Unit> {
        public final /* synthetic */ pm0 j;
        public final /* synthetic */ CancellableContinuation<Integer> k;
        public final /* synthetic */ LiveData<Boolean> l;
        public final /* synthetic */ Context m;

        /* JADX WARN: Multi-variable type inference failed */
        public a(pm0 pm0Var, CancellableContinuation<? super Integer> cancellableContinuation, LiveData<Boolean> liveData, Context context) {
            this.j = pm0Var;
            this.k = cancellableContinuation;
            this.l = liveData;
            this.m = context;
        }

        public final void a(Boolean bool) {
            f2b.o(HealthSettingCardVM.this.getTAG(), "check archives status = " + bool);
            HealthSettingCardVM.this.e(bool.booleanValue() ^ true, this.j);
            CancellableContinuation<Integer> cancellableContinuation = this.k;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(0));
            LiveData<Boolean> liveData = this.l;
            Object obj = this.m;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveData.removeObservers((LifecycleOwner) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final int h(vz8 vz8Var, vz8 vz8Var2) {
        return vz8Var.g() - vz8Var2.g();
    }

    public final void e(boolean isAdd, vz8 bean) {
        Iterator<T> it = this.cardData.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((vz8) it.next()).d() == bean.d()) {
                z = true;
            }
        }
        if (isAdd && !z) {
            this.cardData.add(bean);
        } else if (!isAdd && z) {
            this.cardData.remove(bean);
        }
        f2b.o(this.TAG, "Type = " + bean.d() + " ,isAdd = " + isAdd + " ,hasData = " + z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object f(Context context, pm0 pm0Var, Continuation<? super Integer> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (pm0Var.l()) {
            f2b.o(getTAG(), "check has close");
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxInt(0)));
        } else {
            LiveData<Boolean> liveDataA = pm0.INSTANCE.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveDataA.observe((LifecycleOwner) context, new b(new a(pm0Var, cancellableContinuationImpl, liveDataA, context)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public final List<vz8> g(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zA = bwa.a(lo4.managerApi.getBoundDeviceInfos());
        ft8 ft8Var = new ft8();
        pm0 pm0Var = new pm0();
        this.cardData.clear();
        if (zA) {
            this.cardData.add(ft8Var);
            this.cardData.add(new e0d());
            this.cardData.add(pm0Var);
        } else {
            this.cardData.add(new iwe());
            this.cardData.add(ft8Var);
            this.cardData.add(new s2d());
            this.cardData.add(new rfe());
            this.cardData.add(new e0d());
            this.cardData.add(pm0Var);
        }
        Comparator comparator = new Comparator() { // from class: com.oplus.aiunit.vision.b09
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return HealthSettingCardVM.h((vz8) obj, (vz8) obj2);
            }
        };
        Collections.sort(this.cardData, comparator);
        Iterator<vz8> it = this.cardData.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            vz8 next = it.next();
            if (!next.m() || next.l()) {
                this.cardData.remove(next);
            }
        }
        if (iln.d()) {
            this.dataLivedata.postValue(this.cardData);
            f2b.o(this.TAG, "getAllSettingCardData() in tourist mode");
            return this.cardData;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new HealthSettingCardVM$getAllSettingCardData$1(this, comparator, activity, pm0Var, null), 3, null);
        f2b.o(this.TAG, "getAllSettingCardData() return data");
        return this.cardData;
    }

    @NotNull
    public final MutableLiveData<List<vz8>> i() {
        return this.dataLivedata;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }
}
