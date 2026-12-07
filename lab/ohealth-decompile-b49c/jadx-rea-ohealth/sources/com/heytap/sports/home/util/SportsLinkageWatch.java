package com.heytap.sports.home.util;

import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.sport.services.SportCastReverseStartService;
import com.heytap.sports.R$string;
import com.heytap.sports.home.util.SportsLinkageWatch;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.l2k;
import com.oplus.aiunit.vision.u1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002#!B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/sports/home/util/SportsLinkageWatch;", "", "Landroid/content/Context;", "context", "Lcom/heytap/sports/home/util/SportsLinkageWatch$b;", "listener", "<init>", "(Landroid/content/Context;Lcom/heytap/sports/home/util/SportsLinkageWatch$b;)V", "", "isNeedCheckMcuSupport", "forceStartInWatch", "", "sportMode", "", "f", "(ZZI)V", "goalType", "goalValue", "Ljava/lang/Runnable;", "onStarted", "n", "(IIILjava/lang/Runnable;)V", "sportType", CmcdData.STREAMING_FORMAT_HLS, "(III)V", "code", "j", "(I)Z", "k", "()V", "Lcom/heytap/health/sport/services/SportCastReverseStartService;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/sport/services/SportCastReverseStartService;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/heytap/sports/home/util/SportsLinkageWatch$b;", "value", "c", "Z", "isReverseStartMode", "()Z", "d", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportsLinkageWatch {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @NotNull
    public static final Set<Integer> f = SetsKt.setOf((Object[]) new Integer[]{2, 10, 1, 3, 9});

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public b listener;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isReverseStartMode;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/home/util/SportsLinkageWatch$a;", "", "<init>", "()V", "", "sportMode", "b", "(I)I", "", "TAG", "Ljava/lang/String;", "COMMAND_SUCCESS", "I", "", "SUPPORTED_START_MODES", "Ljava/util/Set;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.util.SportsLinkageWatch$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int b(int sportMode) {
            if (sportMode == 2) {
                return 13;
            }
            if (sportMode != 10) {
                return sportMode;
            }
            return 14;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/home/util/SportsLinkageWatch$b;", "", "Lcom/heytap/sports/home/util/SportsLinkageWatch;", "ins", "", "d0", "(Lcom/heytap/sports/home/util/SportsLinkageWatch;)V", "r", "", "code", "K", "(ILcom/heytap/sports/home/util/SportsLinkageWatch;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void K(int code, @Nullable SportsLinkageWatch ins);

        void d0(@Nullable SportsLinkageWatch ins);

        void r(@Nullable SportsLinkageWatch ins);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/sports/home/util/SportsLinkageWatch$c", "Lcom/oplus/aiunit/vision/l2k;", "", "onWaiting", "()V", "onStarted", "", "kind", "", DBWristTemperatureStat.ACTIONS, "onFailed", "(I[I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements l2k {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ SportsLinkageWatch b;

        public c(Runnable runnable, SportsLinkageWatch sportsLinkageWatch) {
            this.a = runnable;
            this.b = sportsLinkageWatch;
        }

        @Override // com.oplus.aiunit.vision.l2k
        public void onFailed(int kind, int[] actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            f2b.v("SportsLinkageWatch", "reverse start failed: kind=" + kind + " actions=" + ArraysKt.joinToString$default(actions, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            this.b.isReverseStartMode = false;
            if (kind == 1) {
                this.b.k();
                return;
            }
            if (ArraysKt.contains(actions, 2) || actions.length == 0) {
                b bVar = this.b.listener;
                if (bVar != null) {
                    bVar.d0(this.b);
                    return;
                }
                return;
            }
            b bVar2 = this.b.listener;
            if (bVar2 != null) {
                bVar2.K(-1, this.b);
            }
        }

        @Override // com.oplus.aiunit.vision.l2k
        public void onStarted() {
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.oplus.aiunit.vision.l2k
        public void onWaiting() {
        }
    }

    public SportsLinkageWatch(@NotNull Context context, @Nullable b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.listener = bVar;
    }

    public static /* synthetic */ void g(SportsLinkageWatch sportsLinkageWatch, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        sportsLinkageWatch.f(z, z2, i);
    }

    public static /* synthetic */ void i(SportsLinkageWatch sportsLinkageWatch, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = -1;
        }
        if ((i4 & 4) != 0) {
            i3 = -1;
        }
        sportsLinkageWatch.h(i, i2, i3);
    }

    public static final void l(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static /* synthetic */ void o(SportsLinkageWatch sportsLinkageWatch, int i, int i2, int i3, Runnable runnable, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        if ((i4 & 8) != 0) {
            runnable = null;
        }
        sportsLinkageWatch.n(i, i2, i3, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @JvmOverloads
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(boolean isNeedCheckMcuSupport, boolean forceStartInWatch, int sportMode) {
        boolean z;
        SportCastReverseStartService sportCastReverseStartServiceM = m();
        if (!f.contains(Integer.valueOf(sportMode)) || sportCastReverseStartServiceM == null) {
            z = false;
        } else {
            z = true;
            if (!sportCastReverseStartServiceM.J()) {
            }
        }
        this.isReverseStartMode = z;
        if (z) {
            b bVar = this.listener;
            if (bVar != null) {
                bVar.r(this);
                return;
            }
            return;
        }
        if (forceStartInWatch) {
            b bVar2 = this.listener;
            if (bVar2 != null) {
                bVar2.K(-1, this);
                return;
            }
            return;
        }
        b bVar3 = this.listener;
        if (bVar3 != null) {
            bVar3.d0(this);
        }
    }

    public final void h(int sportType, int goalType, int goalValue) {
        if (this.isReverseStartMode) {
            o(this, sportType, goalType, goalValue, null, 8, null);
            return;
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.d0(this);
        }
    }

    public final boolean j(int code) {
        return code == 100000;
    }

    public final void k() {
        LifecycleCoroutineScope lifecycleScope;
        Object obj = this.context;
        LifecycleOwner lifecycleOwner = obj instanceof LifecycleOwner ? (LifecycleOwner) obj : null;
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null || BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SportsLinkageWatch$showWatchAlreadyRecordingDialog$1(this, null), 3, null) == null) {
            new HealthAlertDialogBuilder(this.context).setPositiveButton(R$string.sports_health_record_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.q1l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SportsLinkageWatch.l(dialogInterface, i);
                }
            }).setCancelable(false).setTitle(R$string.sports_watch_already_recording).setMessage((CharSequence) null).show();
        }
    }

    public final SportCastReverseStartService m() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objNavigation = u1.c().a("/sport_cast/SportCastReverseStartService").navigation();
            objM4889constructorimpl = Result.m4889constructorimpl(objNavigation instanceof SportCastReverseStartService ? (SportCastReverseStartService) objNavigation : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("SportsLinkageWatch", "resolve sport cast service failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
        }
        return (SportCastReverseStartService) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @JvmOverloads
    public final void n(int sportMode, int goalType, int goalValue, @Nullable Runnable onStarted) {
        SportCastReverseStartService sportCastReverseStartServiceM = m();
        if (this.isReverseStartMode && sportCastReverseStartServiceM != null) {
            sportCastReverseStartServiceM.j1(this.context, 1, INSTANCE.b(sportMode), RangesKt.coerceAtLeast(goalType, 0), RangesKt.coerceAtLeast(goalValue, 0), null, new c(onStarted, this));
            return;
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.d0(this);
        }
    }
}
